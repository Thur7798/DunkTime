package principal;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTextField;
import com.toedter.calendar.JDateChooser;

import bean.jogador;
import bean.socio;
import bean.tecnico;
import bean.time;
import dao.socioDAO;

import javax.swing.JComboBox;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.awt.event.ActionEvent;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;

public class cadastrarSocio extends JFrame {

	private JPanel contentPane;
	private JTextField txtCPF;
	private JTextField txtSalario;
	private JTextField txtNacional;
	private JTextField txtNome;
	private JTextField txtFG;
	private JTextField txtPPG;
	private JTextField txtAPG;
	private JTextField txtRPG;
	private JTextField txtTO;
	private JTextField txtSTL;
	private JTextField txtBLK;
	private JTextField txtCredencial;
	private String nome;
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
	public cadastrarSocio(String tipo, String nome) {
		this.tipo=tipo;
		this.nome=nome;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 953, 686);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		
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

		setContentPane(contentPane);
		contentPane.setLayout(null);
		contentPane.setBackground(new Color(255, 255, 125));
		JLabel lblNewLabel = new JLabel("Cadastro De Sócios\r\n");
		lblNewLabel.setFont(new Font("Snap ITC", Font.PLAIN, 25));
		lblNewLabel.setBounds(312, 0, 321, 33);
		contentPane.add(lblNewLabel);
		
		txtCPF = new JTextField();
		txtCPF.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtCPF.setColumns(10);
		txtCPF.setBounds(86, 130, 161, 33);
		contentPane.add(txtCPF);
		
		JLabel lblNewLabel_1 = new JLabel("CPF:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(10, 130, 98, 33);
		contentPane.add(lblNewLabel_1);
		
		txtSalario = new JTextField();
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
		
		JDateChooser dateChooser = new JDateChooser();
		dateChooser.setBounds(230, 218, 131, 33);
		contentPane.add(dateChooser);
		
		txtNacional = new JTextField();
		txtNacional.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtNacional.setColumns(10);
		txtNacional.setBounds(179, 262, 197, 33);
		contentPane.add(txtNacional);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Nacionalidade:");
		lblNewLabel_1_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1_1.setBounds(10, 262, 197, 33);
		contentPane.add(lblNewLabel_1_1_1);
		
		txtNome = new JTextField();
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
		lblNewLabel_1_1_3.setBounds(10, 306, 98, 33);
		contentPane.add(lblNewLabel_1_1_3);
		
		JComboBox timeBox = new JComboBox();
		timeBox.setBounds(86, 308, 134, 31);
		contentPane.add(timeBox);
		

		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 125));
		panel.setBounds(0, 350, 593, 275);
		contentPane.add(panel);
		panel.setLayout(null);
		panel.setOpaque(false);
		
		
		
		
		
		
		
		JLabel lblScio = new JLabel("Sócio é:\r\n");
		lblScio.setFont(new Font("Snap ITC", Font.PLAIN, 22));
		lblScio.setBounds(553, 44, 321, 33);
		contentPane.add(lblScio);
		
		JButton btnCadastrar_1 = new JButton("Jogador\r\n");
		btnCadastrar_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panel.removeAll();
				JLabel lblNewLabel_1_1_4 = new JLabel("FG:");
				lblNewLabel_1_1_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
				lblNewLabel_1_1_4.setBounds(10, 0, 50, 33);
				panel.add(lblNewLabel_1_1_4);
				
				txtFG = new JTextField();
				txtFG.setFont(new Font("Tahoma", Font.PLAIN, 20));
				txtFG.setColumns(10);
				txtFG.setBounds(74, 0, 56, 33);
				panel.add(txtFG);
				
				txtPPG = new JTextField();
				txtPPG.setFont(new Font("Tahoma", Font.PLAIN, 20));
				txtPPG.setColumns(10);
				txtPPG.setBounds(74, 44, 56, 33);
				panel.add(txtPPG);
				
				JLabel lblNewLabel_1_1_4_1 = new JLabel("PPG:");
				lblNewLabel_1_1_4_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
				lblNewLabel_1_1_4_1.setBounds(10, 44, 50, 33);
				panel.add(lblNewLabel_1_1_4_1);
				
				txtAPG = new JTextField();
				txtAPG.setFont(new Font("Tahoma", Font.PLAIN, 20));
				txtAPG.setColumns(10);
				txtAPG.setBounds(74, 88, 56, 33);
				panel.add(txtAPG);
				
				JLabel lblNewLabel_1_1_4_2 = new JLabel("APG:");
				lblNewLabel_1_1_4_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
				lblNewLabel_1_1_4_2.setBounds(10, 88, 50, 33);
				panel.add(lblNewLabel_1_1_4_2);
				
				txtRPG = new JTextField();
				txtRPG.setFont(new Font("Tahoma", Font.PLAIN, 20));
				txtRPG.setColumns(10);
				txtRPG.setBounds(231, 0, 56, 33);
				panel.add(txtRPG);
				
				JLabel lblNewLabel_1_1_4_3 = new JLabel("RPG:");
				lblNewLabel_1_1_4_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
				lblNewLabel_1_1_4_3.setBounds(167, 0, 50, 33);
				panel.add(lblNewLabel_1_1_4_3);
				
				txtTO = new JTextField();
				txtTO.setFont(new Font("Tahoma", Font.PLAIN, 20));
				txtTO.setColumns(10);
				txtTO.setBounds(231, 44, 56, 33);
				panel.add(txtTO);
				
				JLabel lblNewLabel_1_1_4_4 = new JLabel("TOPG:\r\n");
				lblNewLabel_1_1_4_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
				lblNewLabel_1_1_4_4.setBounds(167, 44, 67, 33);
				panel.add(lblNewLabel_1_1_4_4);
				
				txtSTL = new JTextField();
				txtSTL.setFont(new Font("Tahoma", Font.PLAIN, 20));
				txtSTL.setColumns(10);
				txtSTL.setBounds(231, 88, 56, 33);
				panel.add(txtSTL);
				
				JLabel lblNewLabel_1_1_4_5 = new JLabel("STLPG:");
				lblNewLabel_1_1_4_5.setFont(new Font("Tahoma", Font.PLAIN, 20));
				lblNewLabel_1_1_4_5.setBounds(167, 88, 67, 33);
				panel.add(lblNewLabel_1_1_4_5);

				JLabel lblNewLabel_1_1_4_6 = new JLabel("BLKPG:");
				lblNewLabel_1_1_4_6.setFont(new Font("Tahoma", Font.PLAIN, 20));
				lblNewLabel_1_1_4_6.setBounds(10, 132, 67, 33);
				panel.add(lblNewLabel_1_1_4_6);
				
				txtBLK = new JTextField();
				txtBLK.setFont(new Font("Tahoma", Font.PLAIN, 20));
				txtBLK.setColumns(10);
				txtBLK.setBounds(74, 132, 56, 33);
				panel.add(txtBLK);
				
				JLabel lblNewLabel_1_1_4_1_1 = new JLabel("Posição:\r\n");
				lblNewLabel_1_1_4_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
				lblNewLabel_1_1_4_1_1.setBounds(167, 132, 97, 33);
				panel.add(lblNewLabel_1_1_4_1_1);
				
				JComboBox comboBox = new JComboBox();
				comboBox.setFont(new Font("Tahoma", Font.PLAIN, 20));
				comboBox.setModel(new DefaultComboBoxModel(new String[] {"C", "PG", "SF", "PF", "SG"}));
				comboBox.setBounds(257, 133, 50, 30);
				panel.add(comboBox);
				JButton btnCadastrar_1_2 = new JButton("Registrar\r\n");
				btnCadastrar_1_2.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						socioDAO sdao=new socioDAO();
						if(txtNome.getText().equals("")) {
							JOptionPane.showMessageDialog(contentPane, "Digite um valor para o Nome");
						}else {
							if(txtCPF.getText().equals("")) {
								JOptionPane.showMessageDialog(contentPane, "Digite um valor para o CPF");
						}else {
							try {
								int cpf=Integer.parseInt(txtCPF.getText());
								if(sdao.verificar(cpf)) {
									JOptionPane.showMessageDialog(contentPane, "CPF ja registrado");
								}
							}catch(Exception lero) {
								JOptionPane.showMessageDialog(contentPane, "Digite um valor correto para CPF!");
							}
							if(txtSalario.getText().equals("")) {
								JOptionPane.showMessageDialog(contentPane, "Digite um valor para o Salario");
							}else {
								if(dateChooser.getDate()==null) {
									JOptionPane.showMessageDialog(contentPane, "Digite um valor para a Data de Nascimento");
								}else {
									if(txtNacional.getText().equals("")) {
										JOptionPane.showMessageDialog(contentPane, "Digite um valor para a Nacionalidade");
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
																				JOptionPane.showMessageDialog(contentPane, "Valor excede o numero de caracteres! Max de ");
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
																														int cpf=Integer.parseInt(txtCPF.getText());
																														java.util.Date dataSelecionada=dateChooser.getDate();
																														SimpleDateFormat dataDia=new SimpleDateFormat("dd");
																														SimpleDateFormat dataMes=new SimpleDateFormat("MM");
																														SimpleDateFormat dataAno=new SimpleDateFormat("yyyy");
																														String dia=dataDia.format(dataSelecionada);
																														String mes=dataMes.format(dataSelecionada);
																														String ano=dataAno.format(dataSelecionada);
																														String data=ano + "-" + mes + "-" + dia;
																														int salario=Integer.parseInt(txtSalario.getText());
																														int fg=Integer.parseInt(txtFG.getText());
																														int ppg=Integer.parseInt(txtPPG.getText());
																														int apg=Integer.parseInt(txtAPG.getText());
																														int rpg=Integer.parseInt(txtRPG.getText());
																														int to=Integer.parseInt(txtTO.getText());
																														int stl=Integer.parseInt(txtSTL.getText());
																														int blk=Integer.parseInt(txtBLK.getText());
																														String time=timeBox.getSelectedItem().toString();
																														socio socio=new socio(cpf, salario, data, txtNacional.getText(), txtNome.getText(), time);
																														
																														if(sdao.inserir(socio)==0) {
																															String posicao=comboBox.getSelectedItem().toString();
																															jogador jogador=new jogador(socio.getCpf(), socio.getSalario(), data, socio.getNacionalidade(), socio.getNome(), socio.getTime(), fg, ppg, apg, rpg, to, stl, blk, posicao);
																															if(sdao.inserirJogador(jogador)==0) {
																																JOptionPane.showMessageDialog(contentPane, "Jogador registrado com sucesso!");
																																txtCPF.setText("");
																																txtSalario.setText("");
																																txtNome.setText("");
																																txtNacional.setText("");
																																panel.removeAll();
																																repaint();
																																
																															}else {
																																JOptionPane.showMessageDialog(contentPane, "Erro ao registrar jogador");
																															}
																														}else {
																															JOptionPane.showMessageDialog(contentPane, "Erro");
																														}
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
						
					
				});
				btnCadastrar_1_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
				btnCadastrar_1_2.setBounds(442, 192, 141, 33);
				panel.add(btnCadastrar_1_2);
				
				repaint();

			}
		});
		btnCadastrar_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnCadastrar_1.setBounds(452, 86, 141, 33);
		contentPane.add(btnCadastrar_1);
		
		
		
		JButton btnCadastrar_1_1 = new JButton("Técnico");
		btnCadastrar_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				panel.removeAll();
				JLabel lblNewLabel_1_1_5 = new JLabel("Credencial:");
				lblNewLabel_1_1_5.setFont(new Font("Tahoma", Font.PLAIN, 20));
				lblNewLabel_1_1_5.setBounds(10, 0, 132, 33);
				panel.add(lblNewLabel_1_1_5);
				
				txtCredencial = new JTextField();
				txtCredencial.setFont(new Font("Tahoma", Font.PLAIN, 20));
				txtCredencial.setColumns(10);
				txtCredencial.setBounds(133, 0, 161, 33);
				panel.add(txtCredencial);
				JButton btnCadastrar_1_2 = new JButton("Registrar\r\n");
				btnCadastrar_1_2.setBounds(452, 238, 141, 33);
				panel.add(btnCadastrar_1_2);
				btnCadastrar_1_2.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						if(txtCPF.getText().equals("")) {
							JOptionPane.showMessageDialog(contentPane, "Digite um valor para o CPF");
						}else {
							if(txtSalario.getText().equals("")) {
								JOptionPane.showMessageDialog(contentPane, "Digite um valor para o Salario");
							}else {
								if(dateChooser.getDate()==null) {
									JOptionPane.showMessageDialog(contentPane, "Digite um valor para a Data de Nascimento");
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
												if(txtCPF.getText().length()>11) {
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
																		java.util.Date dataSelecionada=dateChooser.getDate();
																		SimpleDateFormat dataDia=new SimpleDateFormat("dd");
																		SimpleDateFormat dataMes=new SimpleDateFormat("MM");
																		SimpleDateFormat dataAno=new SimpleDateFormat("yyyy");
																		String dia=dataDia.format(dataSelecionada);
																		String mes=dataMes.format(dataSelecionada);
																		String ano=dataAno.format(dataSelecionada);
																		String data=ano + "-" + mes + "-" + dia;
																		int cpf=Integer.parseInt(txtCPF.getText());
																		int salario=Integer.parseInt(txtSalario.getText());
																		int credencial=Integer.parseInt(txtCredencial.getText());
																		String time=timeBox.getSelectedItem().toString();
																		socio socio=new socio(cpf, salario, data, txtNacional.getText(), txtNome.getText(), time);
																		socioDAO sdao=new socioDAO();
																		if(sdao.inserir(socio)==0) {
																			tecnico tecnico=new tecnico(socio.getCpf(), socio.getSalario(), socio.getData(), socio.getNacionalidade(), socio.getNome(), socio.getTime(), credencial);
																			if(sdao.inserirTecnico(tecnico)==0) {
																				JOptionPane.showMessageDialog(contentPane, "Técnico registrado com sucesso");
																				txtCPF.setText("");
																				txtSalario.setText("");
																				txtNome.setText("");
																				txtNacional.setText("");
																				panel.removeAll();
																				repaint();
																			}else {
																				JOptionPane.showMessageDialog(contentPane, "Erro ao registrar técnico");
																			}
																		}else {
																			JOptionPane.showMessageDialog(contentPane, "Erro");
																		}
																	}catch(Exception erro){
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
				});
				btnCadastrar_1_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
				repaint();

			}
		});
		btnCadastrar_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnCadastrar_1_1.setBounds(709, 86, 141, 33);
		contentPane.add(btnCadastrar_1_1);
		
		
		ImageIcon t_1=new ImageIcon("C:\\\\Users\\\\arcom\\\\Downloads\\\\graffiti-imagem-com-bolas-de-basquete-400-6013309.jpg");
		Image t1=t_1.getImage().getScaledInstance(937, 632, DO_NOTHING_ON_CLOSE);
		ImageIcon img=new ImageIcon(t1);
		JLabel lblNewLabel_2 = new JLabel(img);
		lblNewLabel_2.setBounds(0, 0, 937, 632);
		contentPane.add(lblNewLabel_2);
		

		
		socioDAO sdao=new socioDAO();
		List<time> lista=sdao.listarTime();
		for(time t:lista) {
			timeBox.addItem(t.getFranquia());
		}
		
	}
}
