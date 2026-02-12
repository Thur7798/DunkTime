package principal;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import bean.conta;
import dao.contaDAO;

import java.awt.Color;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.List;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JPasswordField;

public class cadastro extends JFrame {

	private JPanel contentPane;
	private JTextField txtNome;
	private JTextField txtUsuario;
	private JLabel lblTipo;
	private JComboBox comboBox;
	private JButton btnNewButton_1;
	private JLabel lblSenhaDeAdm;
	private JTextField txtADM;
	private JPanel panel;
	private JPasswordField txtSenha;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					cadastro frame = new cadastro();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public cadastro() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 692, 314);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(200, 196, 219));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Nome:");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel.setBounds(0, 11, 81, 53);
		contentPane.add(lblNewLabel);
		
		txtNome = new JTextField();
		txtNome.setBounds(91, 21, 146, 30);
		contentPane.add(txtNome);
		txtNome.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Usuario:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(0, 61, 98, 30);
		contentPane.add(lblNewLabel_1);
		
		txtUsuario = new JTextField();
		txtUsuario.setBounds(91, 62, 146, 30);
		contentPane.add(txtUsuario);
		txtUsuario.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Senha:\r\n");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2.setBounds(0, 102, 81, 30);
		contentPane.add(lblNewLabel_2);
		
		lblTipo = new JLabel("Tipo:");
		lblTipo.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblTipo.setBounds(279, 11, 81, 53);
		contentPane.add(lblTipo);
		
		comboBox = new JComboBox();
		comboBox.setFont(new Font("Tahoma", Font.PLAIN, 20));
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"Usuario", "Administrador"}));
		comboBox.setBounds(347, 22, 152, 30);
		contentPane.add(comboBox);
		
		panel = new JPanel();
		panel.setBackground(new Color(200, 196, 219));
		panel.setBounds(279, 50, 341, 53);
		contentPane.add(panel);
		panel.setLayout(null);
		
		btnNewButton_1 = new JButton("Definir");
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int opc=comboBox.getSelectedIndex();
				if(opc==1) {
					panel.removeAll();
					lblSenhaDeAdm = new JLabel("Senha de ADM:");
					lblSenhaDeAdm.setBounds(0, 0, 152, 53);
					panel.add(lblSenhaDeAdm);
					lblSenhaDeAdm.setFont(new Font("Tahoma", Font.PLAIN, 20));
					
					txtADM = new JTextField();
					txtADM.setBounds(162, 15, 152, 30);
					panel.add(txtADM);
					txtADM.setColumns(10);
					repaint();
					JButton btnNewButton = new JButton("Cadastrar");
					btnNewButton.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent e) {
							contaDAO cdao=new contaDAO();
							List<conta> contas=cdao.listarTodos();
							boolean flag=false;
							for(conta c:contas) {
								if(txtUsuario.getText().equals(c.getUsuario())) {
									flag=true;
								}
							}
							if(flag) {
								JOptionPane.showMessageDialog(contentPane, "Usuario ja registrado!");
							}else {
								if(txtADM.getText().equals("C0rinthian$")) {

									if(txtNome.getText().equals("")) {
										JOptionPane.showMessageDialog(contentPane, "Digite um nome para o usuario");
									}else {
										if(txtUsuario.getText().equals("")) {
											JOptionPane.showMessageDialog(comboBox, "Digite um usuario");
										}else {
											char[] senhaChar=txtSenha.getPassword();
											String senha=new String(senhaChar);
											if(senha.equals("")) {
												JOptionPane.showMessageDialog(contentPane, "Digite uma senha");
											}else {
												if(txtNome.getText().length()>50) {
													JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 50");
												}else {
													if(txtUsuario.getText().length()>50) {
														JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 50");
													}else {
														if(senha.length()>50) {
															JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 50");
														}else {
															String tipo=comboBox.getSelectedItem().toString();
															String usuario=txtUsuario.getText();
															String nome=txtNome.getText();
															conta conta=new conta(usuario, senha , nome, tipo);
															if(cdao.cadastro(conta)==0) {
																JOptionPane.showMessageDialog(contentPane, "Cadastro realizado com sucesso!");
																txtNome.setText("");
																txtUsuario.setText("");
																txtSenha.setText("");
																txtADM.setText("");
															}else {
																JOptionPane.showMessageDialog(contentPane, "Erro ao realizar cadastro!");
															}
														}
													}
												}
											}
										}
									}
								
									
								}else {
									JOptionPane.showMessageDialog(contentPane, "Senha de administrador errada!");
								}
							}
						}
					});
					btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 20));
					btnNewButton.setBounds(195, 234, 119, 30);
					contentPane.add(btnNewButton);
					repaint();
				}else {
					panel.removeAll();
					JButton btnNewButton = new JButton("Cadastrar");
					btnNewButton.addActionListener(new ActionListener() {
						public void actionPerformed(ActionEvent e) {
							contaDAO cdao=new contaDAO();
							List<conta> contas=cdao.listarTodos();
							boolean flag=false;
							for(conta c:contas) {
								if(txtUsuario.getText().equals(c.getUsuario())) {
									flag=true;
								}
							}
							if(flag) {
								JOptionPane.showMessageDialog(contentPane, "Usuario ja registrado!");
								txtNome.setText("");
								txtUsuario.setText("");
								txtSenha.setText("");
							}else {
									if(txtNome.getText().equals("")) {
										JOptionPane.showMessageDialog(contentPane, "Digite um nome para o usuario");
									}else {
										if(txtUsuario.getText().equals("")) {
											JOptionPane.showMessageDialog(comboBox, "Digite um usuario");
										}else {
											char[] senhaChar=txtSenha.getPassword();
											String senha=new String(senhaChar);
											if(senha.equals("")) {
												JOptionPane.showMessageDialog(contentPane, "Digite uma senha");
											}else {
												if(txtNome.getText().length()>50) {
													JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 50");
												}else {
													if(txtUsuario.getText().length()>50) {
														JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 50");
													}else {
														if(senha.length()>50) {
															JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 50");
														}else {
															String tipo=comboBox.getSelectedItem().toString();
															
															conta conta=new conta(txtUsuario.getText(),senha , txtNome.getText() ,tipo);
															if(cdao.cadastro(conta)==0) {
																JOptionPane.showMessageDialog(contentPane, "Cadastro realizado com sucesso!");
																txtNome.setText("");
																txtUsuario.setText("");
																txtSenha.setText("");
															}else {
																JOptionPane.showMessageDialog(contentPane, "Erro ao realizar cadastro!");
															}
														}
													}
												}
											}
										}
									}
									
								
							}
						}
					});
					btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 20));
					btnNewButton.setBounds(195, 234, 119, 30);
					contentPane.add(btnNewButton);
					repaint();
				}
			}
		});
		btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnNewButton_1.setBounds(509, 22, 111, 29);
		contentPane.add(btnNewButton_1);
		
		txtSenha = new JPasswordField();
		txtSenha.setBounds(91, 102, 146, 29);
		contentPane.add(txtSenha);
		
		
		
		
	}
}
