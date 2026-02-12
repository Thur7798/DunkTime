package principal;

import java.awt.Color;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.text.MaskFormatter;

import bean.socio;
import bean.tecnico;
import bean.time;
import dao.socioDAO;

import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;

import java.awt.Font;
import java.awt.HeadlessException;
import java.awt.Image;
import java.util.List;

import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.ParseException;
import java.awt.event.ActionEvent;

public class editarTecnico extends JFrame {
	private String cpf;
	private String nome;
	private String salario;
	private String datanasc;
	private String time;
	private String nacional;
	private String credencial;
	private JPanel contentPane;
	private JTextField txtNome;
	private JTextField txtCpf;
	private JTextField txtSalario;
	private JTextField txtData;
	private JTextField txtNacional;
	private JTextField txtCredencial;
	private String nomeU;
	private String tipo;
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public editarTecnico(String cpf, String nome, String salario, String datanasc, String time, String nacional,
			String credencial, String nomeU, String tipo) {
		this.cpf = cpf;
		this.nome = nome;
		this.salario = salario;
		this.datanasc = datanasc;
		this.time = time;
		this.nacional = nacional;
		this.credencial = credencial;
		this.nomeU= nomeU;
		this.time=tipo;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 953, 535);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setBackground(new Color(255, 255, 125));
		
		JMenuBar menuBar = new JMenuBar();
		setJMenuBar(menuBar);
		
		JMenu mnNewMenu_7 = new JMenu("Inicio");
		mnNewMenu_7.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				menuP menu=new menuP(nomeU, tipo);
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
				ListarEstadio estadio=new ListarEstadio(tipo, nomeU);
				estadio.setVisible(true);
				dispose();
			}
		});
		
		JMenuItem mntmNewMenuItem_11 = new JMenuItem("Registrar");
		mntmNewMenuItem_11.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cadastrarEstadio cadastrar=new cadastrarEstadio(tipo, nomeU);
				cadastrar.setVisible(true);
				dispose();
			}
		});
		mnNewMenu.add(mntmNewMenuItem_11);
		mnNewMenu.add(mntmNewMenuItem_1);
		
		JMenuItem mntmNewMenuItem_2 = new JMenuItem("Ver todos estadios");
		mntmNewMenuItem_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listarTodosEstadios estadio=new listarTodosEstadios(tipo, nomeU);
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
				listarTime time=new listarTime(tipo, nomeU);
				time.setVisible(true);
				dispose();
			}
		});
		
		JMenuItem mntmNewMenuItem_12 = new JMenuItem("Registrar");
		mntmNewMenuItem_12.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cadastrarTime cadastro=new cadastrarTime(tipo, nomeU);
				cadastro.setVisible(true);
				dispose();
			}
		});
		mnNewMenu_1.add(mntmNewMenuItem_12);
		mnNewMenu_1.add(mntmNewMenuItem_3);
		
		JMenuItem mntmNewMenuItem_4 = new JMenuItem("Ver todos times");
		mntmNewMenuItem_4.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listarTodosTimes time=new listarTodosTimes(tipo, nomeU);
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
				listarJogo jogo=new listarJogo(tipo, nomeU);
				jogo.setVisible(true);
				dispose();
			}
		});
		
		JMenuItem mntmNewMenuItem_13 = new JMenuItem("Registrar");
		mntmNewMenuItem_13.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cadastrarJogo cadastro=new cadastrarJogo(tipo, nomeU);
				cadastro.setVisible(true);
				dispose();
			}
		});
		mnNewMenu_2.add(mntmNewMenuItem_13);
		mnNewMenu_2.add(mntmNewMenuItem_5);
		
		JMenuItem mntmNewMenuItem = new JMenuItem("Ver todos jogos");
		mntmNewMenuItem.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listarTodosJogos jogo=new listarTodosJogos(tipo, nomeU);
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
				cadastrarSocio cadastro=new cadastrarSocio(tipo, nomeU);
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
				listarTodosJogadores jogador=new listarTodosJogadores(tipo, nomeU);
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
				listarTecnico tecnico=new listarTecnico(tipo, nomeU);
				tecnico.setVisible(true);
				dispose();
			}
		});
		mnNewMenu_5.add(mntmNewMenuItem_7);
		
		JMenuItem mntmNewMenuItem_8 = new JMenuItem("Ver todos tecnicos");
		mntmNewMenuItem_8.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listarTodosTecnicos tecnico=new listarTodosTecnicos(tipo, nomeU);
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
				listarTelefone telefone=new listarTelefone(tipo, nomeU);
				telefone.setVisible(true);
				dispose();
			}
		});
		
		JMenuItem mntmNewMenuItem_16 = new JMenuItem("Registrar");
		mntmNewMenuItem_16.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				regitrarTelefone registro=new regitrarTelefone(tipo, nomeU);
				registro.setVisible(true);
				dispose();
			}
		});
		mnNewMenu_6.add(mntmNewMenuItem_16);
		mnNewMenu_6.add(mntmNewMenuItem_9);
		
		JMenuItem mntmNewMenuItem_10 = new JMenuItem("Ver todos telefones");
		mntmNewMenuItem_10.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				listarTodosTelefones telefone=new listarTodosTelefones(tipo, nomeU);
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

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel_1_1_2 = new JLabel("Nome:");
		lblNewLabel_1_1_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_2.setBounds(10, 66, 98, 33);
		contentPane.add(lblNewLabel_1_1_2);
		
		txtNome = new JTextField();
		txtNome.setText("\r\n");
		txtNome.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtNome.setColumns(10);
		txtNome.setBounds(105, 66, 235, 33);
		contentPane.add(txtNome);
		
		JLabel lblNewLabel_1 = new JLabel("CPF:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(10, 110, 98, 33);
		contentPane.add(lblNewLabel_1);
		
		txtCpf = new JTextField();
		txtCpf.setText("\r\n");
		txtCpf.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtCpf.setEditable(false);
		txtCpf.setColumns(10);
		txtCpf.setBounds(86, 110, 161, 33);
		contentPane.add(txtCpf);
		
		JLabel lblNewLabel_1_1 = new JLabel("Salario:");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1.setBounds(10, 154, 98, 33);
		contentPane.add(lblNewLabel_1_1);
		
		txtSalario = new JTextField();
		txtSalario.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtSalario.setColumns(10);
		txtSalario.setBounds(109, 154, 161, 33);
		contentPane.add(txtSalario);
		
		JLabel lblNewLabel_1_2 = new JLabel("Data de Nascimento:\r\n");
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_2.setBounds(10, 198, 210, 33);
		contentPane.add(lblNewLabel_1_2);
		
		ImageIcon t=new ImageIcon("C:\\\\Users\\\\arcom\\\\Downloads\\\\graffiti-imagem-com-bolas-de-basquete-400-6013309.jpg");
		Image t1=t.getImage().getScaledInstance(937, 592, DO_NOTHING_ON_CLOSE);
		ImageIcon img=new ImageIcon(t1);
		JLabel lblNewLabel = new JLabel(img);
		lblNewLabel.setBounds(0, 0, 937, 474);
		contentPane.add(lblNewLabel);
		
		MaskFormatter mascaraHora = null;
		try {
			mascaraHora = new MaskFormatter("####-##-##");
			mascaraHora.setPlaceholder("");
		} catch (ParseException e1) {
			JOptionPane.showMessageDialog(contentPane, "Erro na formatação!");
			System.exit(-1);
		}
		
		JFormattedTextField txtData_1 = new JFormattedTextField(mascaraHora);
		lblNewLabel.add(txtData_1);
		txtData_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtData_1.setBounds(212, 198, 126, 30);
		txtData_1.setText(datanasc);
		
		
		JLabel lblNewLabel_1_1_3 = new JLabel("Time:\r\n");
		lblNewLabel_1_1_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_3.setBounds(10, 242, 98, 33);
		lblNewLabel.add(lblNewLabel_1_1_3);
		
		JComboBox timeBox = new JComboBox();
		timeBox.setBounds(86, 242, 134, 31);
		lblNewLabel.add(timeBox);
		
		socioDAO sdao=new socioDAO();
		List<time> listaTime=sdao.listarTime();
		for(time t11:listaTime) {
			timeBox.addItem(t11.getFranquia());
		}
		JLabel lblNewLabel_1_1_1 = new JLabel("Nacionalidade:");
		lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_1.setBounds(10, 286, 197, 33);
		contentPane.add(lblNewLabel_1_1_1);
		
		txtNacional = new JTextField();
		txtNacional.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtNacional.setColumns(10);
		txtNacional.setBounds(161, 286, 197, 33);
		contentPane.add(txtNacional);
		
		JLabel lblEditarTcnico = new JLabel("Editar Técnico\r\n\r\n");
		lblEditarTcnico.setFont(new Font("Snap ITC", Font.PLAIN, 25));
		lblEditarTcnico.setBounds(353, 0, 321, 33);
		contentPane.add(lblEditarTcnico);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("Credencial:\r\n");
		lblNewLabel.add(lblNewLabel_1_1_1_1);
		lblNewLabel_1_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_1_1.setBounds(10, 286, 197, 33);
		
		txtCredencial = new JTextField();
		lblNewLabel.add(txtCredencial);
		txtCredencial.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtCredencial.setColumns(10);
		txtCredencial.setBounds(161, 286, 197, 33);
		txtCredencial.setText(credencial);
		
		txtCpf.setText(cpf);
		txtNome.setText(nome);
		txtSalario.setText(salario);
		timeBox.setSelectedItem(time);
		txtData_1.setText(datanasc);
		txtNacional.setText(nacional);
		txtCredencial.setText(credencial);
		
		JButton btnCadastrar_1_2 = new JButton("Editar\r\n");
		btnCadastrar_1_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(txtCpf.getText().equals("")) {
					JOptionPane.showMessageDialog(contentPane, "Digite um valor para o CPF");
				}else {
					if(txtSalario.getText().equals("")) {
						JOptionPane.showMessageDialog(contentPane, "Digite um valor para o Salario");
					}else {
							if(txtNacional.getText().equals("")) {
								JOptionPane.showMessageDialog(contentPane, "Digite um valor para a Nacionalidade");
							}else {
								if(txtNome.getText().equals("")) {
									JOptionPane.showMessageDialog(contentPane, "Digite um valor para o Nome");
								}else {
									if(txtCredencial.getText().equals("")) {
										JOptionPane.showMessageDialog(contentPane, "Digite um valor para a Credencial");
									}else {
										if(txtCpf.getText().length()>11) {
											JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 11");
										}else {
											if(txtSalario.getText().length()>11) {
												JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de ");
											}else {
												if(txtNacional.getText().length()>50) {
													JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 50");
												}else {
													if(txtNome.getText().length()>50) {
														JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 50");
													}else {
														if(txtCredencial.getText().length()>11) {
															JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 11");
														}else {
															try {
																int cpf=Integer.parseInt(txtCpf.getText());
																int salario=Integer.parseInt(txtSalario.getText());
																int credencial=Integer.parseInt(txtCredencial.getText());
																String time= timeBox.getSelectedItem().toString();
																socio socio=new socio(cpf, salario, txtData_1.getText(), txtNacional.getText(), txtNome.getText(), time);
																tecnico tecnico = new tecnico(cpf, salario, txtData_1.getText(), txtNacional.getText(), txtNome.getText(), time, credencial);
																sdao.editarSocio(socio);
																sdao.editarTecnico(tecnico);
																JOptionPane.showMessageDialog(contentPane, "Tecnico atualizado com sucesso!");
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
		});
		btnCadastrar_1_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnCadastrar_1_2.setBounds(388, 430, 141, 33);
		lblNewLabel.add(btnCadastrar_1_2);
		
		JLabel lblEditarTecnico = new JLabel("Editar Tecnico");
		lblEditarTecnico.setFont(new Font("Snap ITC", Font.PLAIN, 25));
		lblEditarTecnico.setBounds(401, 0, 321, 33);
		lblNewLabel.add(lblEditarTecnico);
		
		
		
	}

}
