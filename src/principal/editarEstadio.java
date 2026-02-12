package principal;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import bean.estadio;
import dao.estadioDAO;

import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;

public class editarEstadio extends JFrame {
	private JPanel contentPane;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
	
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				
			}
		});
	}

	/**
	 * Create the frame.
	 */
	private String Codigo;
	private String Capacidade;
	private String Num;
	private String Logradouro;
	private String Bairro;
	private String Cidade;
	private String Estado;
	private String Pais;
	private String nome;
	private String tipo;
	public editarEstadio(String codigo, String capacidade, String num, String log, String bairro, String cidade, String estado, String pais, String nome, String tipo) {
		this.Codigo=codigo;
		this.Capacidade=capacidade;
		this.Num=num;
		this.Logradouro=log;
		this.Bairro=bairro;
		this.Cidade=cidade;
		this.Estado=estado;
		this.nome=nome;
		this.tipo=tipo;
		this.Pais=pais;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 953, 676);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setBackground(new Color(255, 255, 125));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnNewMenu_7 = new JMenu("Inicio");
		mnNewMenu_7.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				menuP menu=new menuP(nome, tipo);
				menu.setVisible(true);
				dispose();
			}
		});
		menuBar.add(mnNewMenu_7);
		
		
		
		JMenu mnNewMenu = new JMenu("Estadio");
		menuBar.add(mnNewMenu);
		
		JMenuItem mntmNewMenuItem_1 = new JMenuItem("Ver Estadio");
		mntmNewMenuItem_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ListarEstadio estadio=new ListarEstadio(tipo, nome);
				estadio.setVisible(true);
				dispose();
			}
		});
		
		JMenuItem mntmNewMenuItem_11 = new JMenuItem("Registrar");
		mntmNewMenuItem_11.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cadastrarEstadio cadastrar=new cadastrarEstadio(tipo, nome);
				cadastrar.setVisible(true);
				dispose();
			}
		});
		mnNewMenu.add(mntmNewMenuItem_11);
		mnNewMenu.add(mntmNewMenuItem_1);
		
		JMenuItem mntmNewMenuItem_2 = new JMenuItem("Ver todos estadios");
		mntmNewMenuItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listarTodosEstadios estadio=new listarTodosEstadios(tipo, nome);
				estadio.setVisible(true);
				dispose();
			}
		});
		mnNewMenu.add(mntmNewMenuItem_2);
		
		JMenu mnNewMenu_1 = new JMenu("Time");
		menuBar.add(mnNewMenu_1);
		
		JMenuItem mntmNewMenuItem_3 = new JMenuItem("Ver time\r\n");
		mntmNewMenuItem_3.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listarTime time=new listarTime(tipo, nome);
				time.setVisible(true);
				dispose();
			}
		});
		
		JMenuItem mntmNewMenuItem_12 = new JMenuItem("Registrar");
		mntmNewMenuItem_12.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cadastrarTime cadastro=new cadastrarTime(tipo, nome);
				cadastro.setVisible(true);
				dispose();
			}
		});
		mnNewMenu_1.add(mntmNewMenuItem_12);
		mnNewMenu_1.add(mntmNewMenuItem_3);
		
		JMenuItem mntmNewMenuItem_4 = new JMenuItem("Ver todos times");
		mntmNewMenuItem_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listarTodosTimes time=new listarTodosTimes(tipo, nome);
				time.setVisible(true);
				dispose();
			}
		});
		mnNewMenu_1.add(mntmNewMenuItem_4);
		
		JMenu mnNewMenu_2 = new JMenu("Jogo");
		menuBar.add(mnNewMenu_2);
		
		JMenuItem mntmNewMenuItem_5 = new JMenuItem("Ver jogo");
		mntmNewMenuItem_5.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listarJogo jogo=new listarJogo(tipo, nome);
				jogo.setVisible(true);
				dispose();
			}
		});
		
		JMenuItem mntmNewMenuItem_13 = new JMenuItem("Registrar");
		mntmNewMenuItem_13.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cadastrarJogo cadastro=new cadastrarJogo(tipo, nome);
				cadastro.setVisible(true);
				dispose();
			}
		});
		mnNewMenu_2.add(mntmNewMenuItem_13);
		mnNewMenu_2.add(mntmNewMenuItem_5);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("Ver todos jogos");
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listarTodosJogos jogo=new listarTodosJogos(tipo, nome);
				jogo.setVisible(true);
				dispose();
			}
		});
		mnNewMenu_2.add(mntmNewMenuItem);
		
		JMenu mnNewMenu_3 = new JMenu("Sócio");
		menuBar.add(mnNewMenu_3);
		
		JMenuItem mntmNewMenuItem_14 = new JMenuItem("Registrar");
		mntmNewMenuItem_14.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cadastrarSocio cadastro=new cadastrarSocio(tipo, nome);
				cadastro.setVisible(true);
				dispose();
			}
		});
		mnNewMenu_3.add(mntmNewMenuItem_14);
		
		JMenu mnNewMenu_4 = new JMenu("Jogador");
		mnNewMenu_3.add(mnNewMenu_4);
		
		JMenuItem mntmNewMenuItem_6 = new JMenuItem("Ver jogadores de um time");
		mntmNewMenuItem_6.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listarTodosJogadores jogador=new listarTodosJogadores(tipo, nome);
				jogador.setVisible(true);
				dispose();
			}
		});
		mnNewMenu_4.add(mntmNewMenuItem_6);
		
		JMenu mnNewMenu_5 = new JMenu("Tecnico");
		mnNewMenu_3.add(mnNewMenu_5);
		
		JMenuItem mntmNewMenuItem_7 = new JMenuItem("Ver tecnico de um time");
		mntmNewMenuItem_7.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listarTecnico tecnico=new listarTecnico(tipo, nome);
				tecnico.setVisible(true);
				dispose();
			}
		});
		mnNewMenu_5.add(mntmNewMenuItem_7);
		
		JMenuItem mntmNewMenuItem_8 = new JMenuItem("Ver todos tecnicos");
		mntmNewMenuItem_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listarTodosTecnicos tecnico=new listarTodosTecnicos(tipo, nome);
				tecnico.setVisible(true);
				dispose();
			}
		});
		mnNewMenu_5.add(mntmNewMenuItem_8);
		
		JMenu mnNewMenu_6 = new JMenu("Telefone");
		mnNewMenu_3.add(mnNewMenu_6);
		
		JMenuItem mntmNewMenuItem_9 = new JMenuItem("Ver telefone de sócio");
		mntmNewMenuItem_9.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listarTelefone telefone=new listarTelefone(tipo, nome);
				telefone.setVisible(true);
				dispose();
			}
		});
		
		JMenuItem mntmNewMenuItem_16 = new JMenuItem("Registrar");
		mntmNewMenuItem_16.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				regitrarTelefone registro=new regitrarTelefone(tipo, nome);
				registro.setVisible(true);
				dispose();
			}
		});
		mnNewMenu_6.add(mntmNewMenuItem_16);
		mnNewMenu_6.add(mntmNewMenuItem_9);
		
		JMenuItem mntmNewMenuItem_10 = new JMenuItem("Ver todos telefones");
		mntmNewMenuItem_10.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listarTodosTelefones telefone=new listarTodosTelefones(tipo, nome);
				telefone.setVisible(true);
				dispose();
				
			}
		});
		mnNewMenu_6.add(mntmNewMenuItem_10);
		
		JMenu mnNewMenu_71 = new JMenu("Relatorio");
		mnNewMenu_71.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				relatorio relatorio=new relatorio(tipo, nome);
				relatorio.setVisible(true);
				dispose();
			}
		});
		menuBar.add(mnNewMenu_71);
		
		JLabel lblNewLabel = new JLabel("Editar Estadio\r\n");
		lblNewLabel.setFont(new Font("Snap ITC", Font.PLAIN, 25));
		lblNewLabel.setBounds(312, 0, 321, 33);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Codigo:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(0, 55, 98, 33);
		contentPane.add(lblNewLabel_1);
		
		JTextField txtCodigo = new JTextField();
		txtCodigo.setEditable(false);
		txtCodigo.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtCodigo.setBounds(108, 55, 161, 33);
		contentPane.add(txtCodigo);
		txtCodigo.setColumns(10);
		
		JLabel lblNewLabel_2 = new JLabel("Capacidade:\r\n\r\n");
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2.setBounds(0, 111, 141, 25);
		contentPane.add(lblNewLabel_2);
		
		JTextField txtCapacidade = new JTextField();
		txtCapacidade.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtCapacidade.setColumns(10);
		txtCapacidade.setBounds(151, 107, 161, 33);
		contentPane.add(txtCapacidade);
		
		JLabel lblNewLabel_2_1 = new JLabel("Número:\r\n");
		lblNewLabel_2_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2_1.setBounds(0, 166, 109, 25);
		contentPane.add(lblNewLabel_2_1);
		
		JTextField txtNumero = new JTextField();
		txtNumero.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtNumero.setColumns(10);
		txtNumero.setBounds(108, 158, 161, 33);
		contentPane.add(txtNumero);
		
		JLabel lblNewLabel_2_1_1 = new JLabel("Logradouro:\r\n");
		lblNewLabel_2_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2_1_1.setBounds(0, 223, 109, 25);
		contentPane.add(lblNewLabel_2_1_1);
		
		JTextField txtLogradouro = new JTextField();
		txtLogradouro.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtLogradouro.setColumns(10);
		txtLogradouro.setBounds(151, 219, 161, 33);
		contentPane.add(txtLogradouro);
		
		JLabel lblNewLabel_2_1_2 = new JLabel("Bairro:\r\n");
		lblNewLabel_2_1_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2_1_2.setBounds(0, 284, 109, 25);
		contentPane.add(lblNewLabel_2_1_2);
		
		JTextField txtBairro = new JTextField();
		txtBairro.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtBairro.setColumns(10);
		txtBairro.setBounds(108, 280, 161, 33);
		contentPane.add(txtBairro);
		
		JLabel lblNewLabel_2_1_3 = new JLabel("Cidade:\r\n");
		lblNewLabel_2_1_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2_1_3.setBounds(0, 343, 109, 25);
		contentPane.add(lblNewLabel_2_1_3);
		
		JTextField txtCidade = new JTextField();
		txtCidade.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtCidade.setColumns(10);
		txtCidade.setBounds(108, 335, 161, 33);
		contentPane.add(txtCidade);
		
		JLabel lblNewLabel_2_1_4 = new JLabel("Estado:\r\n");
		lblNewLabel_2_1_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2_1_4.setBounds(0, 401, 109, 25);
		contentPane.add(lblNewLabel_2_1_4);
		
		JTextField txtEstado = new JTextField();
		txtEstado.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtEstado.setColumns(10);
		txtEstado.setBounds(108, 393, 161, 33);
		contentPane.add(txtEstado);
		
		JLabel lblNewLabel_2_2 = new JLabel("Pais:\r\n");
		lblNewLabel_2_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_2_2.setBounds(0, 455, 109, 25);
		contentPane.add(lblNewLabel_2_2);
		
		JTextField txtPais = new JTextField();
		txtPais.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtPais.setColumns(10);
		txtPais.setBounds(108, 447, 161, 33);
		contentPane.add(txtPais);
		
		txtCodigo.setText(Codigo);
		txtCapacidade.setText(Capacidade);
		txtNumero.setText(Num);
		txtLogradouro.setText(Logradouro);
		txtBairro.setText(Bairro);
		txtCidade.setText(Cidade);
		txtEstado.setText(Estado);
		txtPais.setText(Pais);
		
		JButton btnEditar = new JButton("Editar\r\n");
		btnEditar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				if(txtCodigo.getText().equals("")) {
					JOptionPane.showMessageDialog(contentPane, "Digite um código para estadio!");
				}else {
					
					if(txtCapacidade.getText().equals("")) {
							JOptionPane.showMessageDialog(contentPane, "Digite a capacidade do estadio");
						}else {
							if(txtNumero.getText().equals("")) {
								JOptionPane.showMessageDialog(contentPane, "Digite um numero de endereço");
							}else {
								if(txtLogradouro.getText().equals("")) {
									JOptionPane.showMessageDialog(contentPane, "Digite um logradouro do estadio");
								}else {
									if(txtBairro.getText().equals("")) {
										JOptionPane.showMessageDialog(contentPane, "Digite um bairro para o estadio");
									}else {
										if(txtCidade.getText().equals("")) {
											JOptionPane.showMessageDialog(contentPane, "Digite a cidade do estadio");
										}else {
											if(txtEstado.getText().equals("")) {
												JOptionPane.showMessageDialog(contentPane, "Digite o estado do estadio");
											}else {
												if(txtPais.getText().equals("")) {
													JOptionPane.showMessageDialog(contentPane, "Digite o pais do estadio");
												}else {
													if(txtCodigo.getText().length()>11) {
														JOptionPane.showMessageDialog(contentPane, "Valor excede o limite de caracteres! Max de 11");
													}else {
														if(txtCapacidade.getText().length()>11) {
															JOptionPane.showMessageDialog(contentPane, "Valor excede o limite de caracteres! Max de 11");
														}else {
															if(txtNumero.getText().length()>11) {
																JOptionPane.showMessageDialog(contentPane, "Valor excede o limite de caracteres! Max de 11");
															}else {
																if(txtLogradouro.getText().length()>80) {
																	JOptionPane.showMessageDialog(contentPane, "Valor excede o limite de caracteres! Max de 80");
																}else {
																	if(txtBairro.getText().length()>50) {
																		JOptionPane.showMessageDialog(contentPane, "Valor excede o limite de caracteres! Max de 50");
																	}else {
																		if(txtCidade.getText().length()>60) {
																			JOptionPane.showMessageDialog(contentPane, "Valor excede o limite de caracteres! Max de 60");
																		}else {
																			if(txtEstado.getText().length()>50) {
																				JOptionPane.showMessageDialog(contentPane, "Valor excede o limite de caracteres! Max de 50");
																			}else {
																				if(txtPais.getText().length()>50) {
																					JOptionPane.showMessageDialog(contentPane, "Valor excede o limite de caracteres! Max de 50");
																				}else {
																					try {
																						int codigo=Integer.parseInt(txtCodigo.getText());
																						estadioDAO edao=new estadioDAO();
																						int cap=Integer.parseInt(txtCapacidade.getText());
																						int num=Integer.parseInt(txtNumero.getText());
																						estadio estadio=new estadio(codigo, cap, num,  txtLogradouro.getText(), txtBairro.getText(), txtCidade.getText(), txtEstado.getText(), txtPais.getText());
																						estadioDAO estadioDAO=new estadioDAO();
																						estadioDAO.editar(estadio);
																						JOptionPane.showMessageDialog(contentPane, "Estadio atualizado com sucesso!");
																						txtCodigo.setText("");
																						txtCapacidade.setText("");
																						txtNumero.setText("");
																						txtLogradouro.setText("");
																						txtBairro.setText("");
																						txtCidade.setText("");
																						txtEstado.setText("");
																						txtPais.setText("");
																					}catch(Exception erro) {
																						JOptionPane.showMessageDialog(contentPane, "Erro! Verifique os dados digitados");
																					}
																				}
																			}
																		}
																	}
																}
															}
														}
													}
												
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
		btnEditar.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnEditar.setBounds(420, 572, 141, 33);
		contentPane.add(btnEditar);
		
		ImageIcon t_1=new ImageIcon("C:\\\\Users\\\\arcom\\\\Downloads\\\\graffiti-imagem-com-bolas-de-basquete-400-6013309.jpg");
		Image t1=t_1.getImage().getScaledInstance(937, 615, DO_NOTHING_ON_CLOSE);
		ImageIcon img=new ImageIcon(t1);
		
		JLabel lblNewLabel_3 = new JLabel(img);
		lblNewLabel_3.setBounds(0, 0, 937, 615);
		contentPane.add(lblNewLabel_3);
	}

	

}
