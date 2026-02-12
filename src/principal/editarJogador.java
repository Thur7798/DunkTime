package principal;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.HeadlessException;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.text.MaskFormatter;

import com.toedter.calendar.JDateChooser;

import dao.socioDAO;
import dao.timeDAO;
import bean.jogador;
import bean.socio;
import bean.time;
import javax.swing.JFormattedTextField;

public class editarJogador extends JFrame {

	private JPanel contentPane;
	private String cpf;
	private String nome;
	private String salario;
	private String datanasc;
	private String time;
	private String nacional;
	private String fg;
	private String ppg;
	private String apg;
	private String rpg;
	private String to;
	private String blk;
	private String stl;
	private String posicao;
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
	public editarJogador(String cpf, String nome, String salario, String datanasc, String time, String nacional,
			String fg, String ppg, String apg, String rpg, String to, String blk, String stl, String posicao, String nomeU, String tipo) {
		this.cpf = cpf;
		this.nome = nome;
		this.salario = salario;
		this.datanasc = datanasc;
		this.time = time;
		this.nacional = nacional;
		this.fg = fg;
		this.ppg = ppg;
		this.apg = apg;
		this.rpg = rpg;
		this.to = to;
		this.blk = blk;
		this.stl = stl;
		this.posicao = posicao;
		this.nomeU=nomeU;
		this.tipo=tipo;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 953, 653);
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
		
		JLabel lblNewLabel = new JLabel("Editar Jogador\r\n");
		lblNewLabel.setFont(new Font("Snap ITC", Font.PLAIN, 25));
		lblNewLabel.setBounds(312, 0, 321, 33);
		contentPane.add(lblNewLabel);
		
		JTextField txtCPF = new JTextField();
		txtCPF.setEditable(false);
		txtCPF.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtCPF.setColumns(10);
		txtCPF.setBounds(86, 130, 161, 33);
		contentPane.add(txtCPF);
		
		JLabel lblNewLabel_1 = new JLabel("CPF:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(10, 130, 98, 33);
		contentPane.add(lblNewLabel_1);
		
		JTextField txtSalario = new JTextField();
		txtSalario.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtSalario.setColumns(10);
		txtSalario.setBounds(109, 174, 161, 33);
		contentPane.add(txtSalario);
		
		JLabel lblNewLabel_1_1 = new JLabel("Salario:");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1.setBounds(10, 174, 98, 33);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Data de Nascimento:\r\n");
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_2.setBounds(10, 218, 210, 33);
		contentPane.add(lblNewLabel_1_2);
		
		JTextField txtNacional = new JTextField();
		txtNacional.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtNacional.setColumns(10);
		txtNacional.setBounds(161, 306, 197, 33);
		contentPane.add(txtNacional);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Nacionalidade:");
		lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_1.setBounds(10, 306, 197, 33);
		contentPane.add(lblNewLabel_1_1_1);
		
		JTextField txtNome = new JTextField();
		txtNome.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtNome.setColumns(10);
		txtNome.setBounds(105, 86, 235, 33);
		contentPane.add(txtNome);
		
		JLabel lblNewLabel_1_1_2 = new JLabel("Nome:");
		lblNewLabel_1_1_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_2.setBounds(10, 86, 98, 33);
		contentPane.add(lblNewLabel_1_1_2);
		
		JLabel lblNewLabel_1_1_3 = new JLabel("Time:\r\n");
		lblNewLabel_1_1_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_3.setBounds(10, 262, 98, 33);
		contentPane.add(lblNewLabel_1_1_3);
		
		JComboBox timeBox = new JComboBox();
		timeBox.setBounds(86, 262, 134, 31);
		contentPane.add(timeBox);
		
		timeDAO tdao=new timeDAO();
		List<time> lista=tdao.listar();
		for(time t:lista) {
			timeBox.addItem(t.getFranquia());
		}
		
		JLabel lblNewLabel_1_1_4 = new JLabel("FG:");
		lblNewLabel_1_1_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_4.setBounds(10, 350, 50, 33);
		contentPane.add(lblNewLabel_1_1_4);
		
		JTextField txtFG = new JTextField();
		txtFG.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtFG.setColumns(10);
		txtFG.setBounds(62, 350, 56, 33);
		contentPane.add(txtFG);
		
		JTextField txtPPG = new JTextField();
		txtPPG.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtPPG.setColumns(10);
		txtPPG.setBounds(62, 394, 56, 33);
		contentPane.add(txtPPG);
		
		JLabel lblNewLabel_1_1_4_1 = new JLabel("PPG:");
		lblNewLabel_1_1_4_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_4_1.setBounds(10, 394, 50, 33);
		contentPane.add(lblNewLabel_1_1_4_1);
		
		JTextField txtAPG = new JTextField();
		txtAPG.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtAPG.setColumns(10);
		txtAPG.setBounds(62, 438, 56, 33);
		contentPane.add(txtAPG);
		
		JLabel lblNewLabel_1_1_4_2 = new JLabel("APG:");
		lblNewLabel_1_1_4_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_4_2.setBounds(10, 438, 50, 33);
		contentPane.add(lblNewLabel_1_1_4_2);
		
		JTextField txtRPG = new JTextField();
		txtRPG.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtRPG.setColumns(10);
		txtRPG.setBounds(62, 482, 56, 33);
		contentPane.add(txtRPG);
		
		JLabel lblNewLabel_1_1_4_3 = new JLabel("RPG:");
		lblNewLabel_1_1_4_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_4_3.setBounds(10, 482, 50, 33);
		contentPane.add(lblNewLabel_1_1_4_3);
		
		JTextField txtTO = new JTextField();
		txtTO.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtTO.setColumns(10);
		txtTO.setBounds(235, 350, 56, 33);
		contentPane.add(txtTO);
		
		JLabel lblNewLabel_1_1_4_4 = new JLabel("TOPG:\r\n");
		lblNewLabel_1_1_4_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_4_4.setBounds(171, 350, 67, 33);
		contentPane.add(lblNewLabel_1_1_4_4);
		
		JTextField txtSTL = new JTextField();
		txtSTL.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtSTL.setColumns(10);
		txtSTL.setBounds(235, 394, 56, 33);
		contentPane.add(txtSTL);
		
		JLabel lblNewLabel_1_1_4_5 = new JLabel("STLPG:");
		lblNewLabel_1_1_4_5.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_4_5.setBounds(171, 394, 67, 33);
		contentPane.add(lblNewLabel_1_1_4_5);

		JLabel lblNewLabel_1_1_4_6 = new JLabel("BLKPG:");
		lblNewLabel_1_1_4_6.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_4_6.setBounds(171, 438, 67, 33);
		contentPane.add(lblNewLabel_1_1_4_6);
		
		JTextField txtBLK = new JTextField();
		txtBLK.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtBLK.setColumns(10);
		txtBLK.setBounds(235, 438, 56, 33);
		contentPane.add(txtBLK);
		
		ImageIcon t=new ImageIcon("C:\\\\Users\\\\arcom\\\\Downloads\\\\graffiti-imagem-com-bolas-de-basquete-400-6013309.jpg");
		Image t1=t.getImage().getScaledInstance(937, 592, DO_NOTHING_ON_CLOSE);
		ImageIcon img=new ImageIcon(t1);
		
		JLabel fundo = new JLabel(img);
		fundo.setBounds(0, 0, 937, 592);
		contentPane.add(fundo);
		
		JLabel lblNewLabel_1_1_4_1_1 = new JLabel("Posição:\r\n");
		lblNewLabel_1_1_4_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_4_1_1.setBounds(171, 482, 97, 33);
		contentPane.add(lblNewLabel_1_1_4_1_1);
		
		
		
		JComboBox comboBox = new JComboBox();
		comboBox.setFont(new Font("Tahoma", Font.PLAIN, 20));
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"C", "PG", "SF", "PF", "SG"}));
		comboBox.setBounds(254, 483, 50, 30);
		fundo.add(comboBox);
		
		MaskFormatter mascaraHora = null;
		try {
			mascaraHora = new MaskFormatter("####-##-##");
			mascaraHora.setPlaceholder("");
		} catch (ParseException e1) {
			JOptionPane.showMessageDialog(contentPane, "Erro na formatação!");
			System.exit(-1);
		}
		
		
		JFormattedTextField txtData = new JFormattedTextField();
		txtData.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtData.setBounds(209, 218, 117, 30);
		fundo.add(txtData);
		
		txtCPF.setText(cpf);
		txtNome.setText(nome);
		txtSalario.setText(salario);
		timeBox.setSelectedItem(time);
		txtNacional.setText(nacional);
		txtFG.setText(fg);
		txtPPG.setText(ppg);
		txtAPG.setText(apg);
		txtRPG.setText(rpg);
		txtBLK.setText(blk);
		txtTO.setText(to);
		txtSTL.setText(stl);
		txtData.setText(datanasc);
		comboBox.setSelectedItem(posicao);
		JButton btnCadastrar_1_2 = new JButton("Editar");
		btnCadastrar_1_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(txtCPF.getText().equals("")) {
					JOptionPane.showMessageDialog(contentPane, "Digite um valor para o CPF");
				}else {
					if(txtSalario.getText().equals("")) {
						JOptionPane.showMessageDialog(contentPane, "Digite um valor para o Salario");
					}else {
						if(txtData.getText().equals("")) {
							JOptionPane.showMessageDialog(contentPane, "Digite uma data(AAAA-MM-DD)");
						}else {
							
						
							if(txtNacional.getText().equals("")) {
								JOptionPane.showMessageDialog(contentPane, "Digite um valor para a Nacionalidade");
							}else {
								if(txtNome.getText().equals("")) {
									JOptionPane.showMessageDialog(contentPane, "Digite um valor para o Nome");
								}else {
									if(txtFG.getText().equals("")) {
										JOptionPane.showMessageDialog(contentPane, "Digite um valor para o FG");
									}else {
										if(txtPPG.getText().equals("")) {
											JOptionPane.showMessageDialog(contentPane, "Digite um valor para o PPG");
										}else {
											if(txtAPG.getText().equals("")){
												JOptionPane.showMessageDialog(contentPane, "Digite um valor para o APG");
											}else {
												if(txtRPG.getText().equals("")) {
													JOptionPane.showMessageDialog(contentPane, "Digite um valor para o RPG");
												}else {
													if(txtTO.getText().equals("")) {
														JOptionPane.showMessageDialog(contentPane, "Digite um valor para o TOPG");
													}else {
														if(txtSTL.getText().equals("")) {
															JOptionPane.showMessageDialog(contentPane, "Digite um valor para o STLPG");
														}else {
															if(txtBLK.getText().equals("")) {
																JOptionPane.showMessageDialog(contentPane, "Digite um valor para o BLKPG");
															}else {
																if(txtCPF.getText().length()>11) {
																	JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 11");
																}else {
																	if(txtSalario.getText().length()>11) {
																		JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 11");
																	}else {
																		if(txtData.getText().length()>10) {
																			JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 10");
																		}else {
																			
																		
																		if(txtNacional.getText().length()>50) {
																			JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 50");
																		}else {
																			if(txtNome.getText().length()>50) {
																				JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 50");
																			}else {
																				if(txtFG.getText().length()>2) {
																					JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 2");
																				}else {
																					if(txtPPG.getText().length()>2) {
																						JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 2");
																					}else {
																						if(txtAPG.getText().length()>2) {
																							JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 2");
																						}else {
																							if(txtRPG.getText().length()>2) {
																								JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 2");
																							}else {
																								if(txtTO.getText().length()>2) {
																									JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 2");
																								}else {
																									if(txtSTL.getText().length()>2) {
																										JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 2");
																									}else {
																										if(txtBLK.getText().length()>2) {
																											JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de 2");
																										}else {
																											try {
																												String date=txtData.getText();
																												String nacional=txtNacional.getText();
																												int cpf=Integer.parseInt(txtCPF.getText());
																												int salario=Integer.parseInt(txtSalario.getText());
																												int fg=Integer.parseInt(txtFG.getText());
																												int ppg=Integer.parseInt(txtPPG.getText());
																												int apg=Integer.parseInt(txtAPG.getText());
																												int rpg=Integer.parseInt(txtRPG.getText());
																												int to=Integer.parseInt(txtTO.getText());
																												int stl=Integer.parseInt(txtSTL.getText());
																												int blk=Integer.parseInt(txtBLK.getText());
																												String time=timeBox.getSelectedItem().toString();
																												String nome=txtNome.getText();
																												socioDAO sdao=new socioDAO();
																												String posicao=comboBox.getSelectedItem().toString();
																												socio socio=new socio(cpf, salario, date, nacional, nome, time);
																												jogador jogador=new jogador(cpf, salario, date, nacional, nome, time, fg, ppg, apg, rpg, to, stl ,blk, posicao);
																												sdao.editarSocio(socio);
																												sdao.editarJogador(jogador);
																												JOptionPane.showInternalMessageDialog(contentPane, "Jogador atualizado com sucesso");
																												txtCPF.setText("");
																												txtNome.setText("");
																												txtSalario.setText("");
																												txtData.setText("");
																												txtNacional.setText("");
																												txtFG.setText("");
																												txtPPG.setText("");
																												txtAPG.setText("");
																												txtRPG.setText("");
																												txtBLK.setText("");
																												txtTO.setText("");
																												txtSTL.setText("");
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
		btnCadastrar_1_2.setBounds(420, 536, 141, 33);
		fundo.add(btnCadastrar_1_2);
		
		JLabel lblNewLabel_1_1_4_6_1 = new JLabel("BLKPG:");
		lblNewLabel_1_1_4_6_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_4_6_1.setBounds(171, 482, 67, 33);
		fundo.add(lblNewLabel_1_1_4_6_1);
		
		
		
		
		
		
	}
}
