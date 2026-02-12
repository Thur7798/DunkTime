package principal;

import java.awt.Color;
import java.awt.EventQueue;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.ImageIcon;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import bean.estadio;
import bean.jogador;
import bean.time;
import dao.relatorioDAO;

import javax.swing.JScrollPane;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;

public class relatorio extends JFrame {

	private JPanel contentPane;
	private JTable table;
	private JTable table_1;
	private JTable table_2;
	private JTable table_3;
	private JTable table_4;
	private JTable table_5;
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
	public relatorio(String tipo, String nome) {
		this.tipo=tipo;
		this.nome=nome;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 922, 470);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		contentPane.setBackground(new Color(255, 255, 125));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		if(tipo.equals("Usuario")) {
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
		}else {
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
		}
		
		ImageIcon t=new ImageIcon("C:\\\\Users\\\\arcom\\\\Downloads\\\\graffiti-imagem-com-bolas-de-basquete-400-6013309.jpg");
		Image t1=t.getImage().getScaledInstance(906, 431, DO_NOTHING_ON_CLOSE);
		ImageIcon img=new ImageIcon(t1);
		
		JLabel fundo = new JLabel(img);
		fundo.setBounds(0, 0, 906, 431);
		contentPane.add(fundo);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"", "Listar times da conferencia leste", "Listar times da conferencia oeste", "Estadios com as maiores capacidades", "Times com as menores médias de idades", "Jogadores com as melhores médias de pontos ", "Jogadores por posição"}));
		comboBox.setBounds(10, 42, 231, 29);
		fundo.add(comboBox);
		
		relatorioDAO rdao=new relatorioDAO();
		
			
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 125));
		panel.setBounds(0, 87, 906, 344);
		fundo.add(panel);
		panel.setLayout(null);
		panel.setOpaque(false);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBackground(new Color(255, 255, 125));
		panel_1.setBounds(473, 42, 245, 29);
		fundo.add(panel_1);
		panel_1.setLayout(null);
		panel_1.setOpaque(false);
		
		
		
		
			JButton btnNewButton = new JButton("Pesquisar");
			btnNewButton.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					int opc=comboBox.getSelectedIndex();
					if(opc==1) {
						panel.removeAll();
						panel_1.removeAll();
						repaint();
						JScrollPane scrollPane = new JScrollPane();
						scrollPane.setBounds(10, 11, 886, 322);
						panel.add(scrollPane);
						
						table = new JTable();
						scrollPane.setViewportView(table);
						table.setForeground(new Color(255, 255, 255));
						table.setFont(new Font("Tahoma", Font.PLAIN, 15));
						table.setShowGrid(false);
						table.setShowHorizontalLines(false);
						table.setShowVerticalLines(false);
						table.setBackground(new Color(128, 128, 128));
						table.setDefaultEditor(Object.class, null);
						table.setModel(new DefaultTableModel(
							new Object[][] {
							},
							new String[] {
								"Time", "Conferencia", "Divis\u00E3o", "M\u00E9diaIdade"
							}
						));
						DefaultTableModel tabela=(DefaultTableModel) table.getModel();
						
						List<time> lista=rdao.listarLeste();
						for(time t:lista) {
							String time=t.getFranquia();
							String conf=t.getConferencia();
							String divisao=t.getDivisao();
							String idade=Integer.toString(t.getMediaIdade());
							Object[] itens=new Object[] {
									time,
									conf,
									divisao,
									idade
							};
							tabela.addRow(itens);
						}
						
					}else if(opc==2) {
						panel.removeAll();
						panel_1.removeAll();
						repaint();
						JScrollPane scrollPane_1 = new JScrollPane();
						scrollPane_1.setBounds(10, 11, 886, 322);
						panel.add(scrollPane_1);
						
						table_1 = new JTable();
						table_1.setForeground(new Color(255, 255, 255));
						table_1.setFont(new Font("Tahoma", Font.PLAIN, 15));
						table_1.setShowGrid(false);
						table_1.setShowHorizontalLines(false);
						table_1.setShowVerticalLines(false);
						table_1.setBackground(new Color(128, 128, 128));
						table_1.setDefaultEditor(Object.class, null);
						scrollPane_1.setViewportView(table_1);
						table_1.setModel(new DefaultTableModel(
							new Object[][] {
							},
							new String[] {
								"Time", "Conferencia", "Divis\u00E3o", "M\u00E9diaIdade"
							}
						));
						
						DefaultTableModel tabela=(DefaultTableModel) table_1.getModel();
						
						List<time> lista=rdao.listarOeste();
						for(time t:lista) {
							String time=t.getFranquia();
							String conf=t.getConferencia();
							String divisao=t.getDivisao();
							String idade=Integer.toString(t.getMediaIdade());
							Object[] itens=new Object[] {
									time,
									conf,
									divisao,
									idade
							};
							tabela.addRow(itens);
						}
					}else if(opc==3) {
						panel.removeAll();
						panel_1.removeAll();
						repaint();
						JScrollPane scrollPane_2 = new JScrollPane();
						scrollPane_2.setBounds(10, 11, 886, 322);
						panel.add(scrollPane_2);
						
						table_2 = new JTable();
						table_2.setForeground(new Color(255, 255, 255));
						table_2.setFont(new Font("Tahoma", Font.PLAIN, 15));
						table_2.setShowGrid(false);
						table_2.setShowHorizontalLines(false);
						table_2.setShowVerticalLines(false);
						table_2.setBackground(new Color(128, 128, 128));
						table_2.setDefaultEditor(Object.class, null);
						scrollPane_2.setViewportView(table_2);
						table_2.setModel(new DefaultTableModel(
							new Object[][] {
							},
							new String[] {
									"Codigo", "Capacidade", "Numero", "Logradouro", "Bairro", "Cidade", "Estado", "Pais"
							}
						));
						
						DefaultTableModel tabela=(DefaultTableModel) table_2.getModel();
						List<estadio> lista=rdao.listaCapacidade();
						for(estadio c:lista) {
							String codigo=Integer.toString(c.getCodigo());
							String capacidade=Integer.toString(c.getCapacidade());
							String numero=Integer.toString(c.getNum());
							String Log=c.getLogradouro();
							String bairro=c.getBairro();
							String cidade=c.getCidade();
							String estado=c.getEstado();
							String pais=c.getPais();
							Object[] itens=new Object[] {
									codigo,
									capacidade,
									numero,
									Log,
									bairro,
									cidade,
									estado,
									pais,
									
							};
							tabela.addRow(itens);
						}
					}else if(opc==4) {
						panel.removeAll();
						panel_1.removeAll();
						repaint();
						JScrollPane scrollPane_3 = new JScrollPane();
						scrollPane_3.setBounds(10, 11, 886, 322);
						panel.add(scrollPane_3);
						
						table_3 = new JTable();
						scrollPane_3.setViewportView(table_3);
						table_3.setForeground(new Color(255, 255, 255));
						table_3.setFont(new Font("Tahoma", Font.PLAIN, 15));
						table_3.setShowGrid(false);
						table_3.setShowHorizontalLines(false);
						table_3.setShowVerticalLines(false);
						table_3.setBackground(new Color(128, 128, 128));
						table_3.setDefaultEditor(Object.class, null);
						table_3.setModel(new DefaultTableModel(
							new Object[][] {
							},
							new String[] {
								"Time", "Conferencia", "Divis\u00E3o", "M\u00E9diaIdade"
							}
						));
						DefaultTableModel tabela=(DefaultTableModel) table_3.getModel();
						
						List<time> lista=rdao.listarIdade();
						for(time t:lista) {
							
							String time=t.getFranquia();
							String conf=t.getConferencia();
							String divisao=t.getDivisao();
							String idade=Integer.toString(t.getMediaIdade());
							Object[] itens=new Object[] {
									time,
									conf,
									divisao,
									idade
							};
							tabela.addRow(itens);
						}
					}else if(opc==5) {
						panel.removeAll();
						panel_1.removeAll();
						panel.repaint();
						panel_1.repaint();
						JScrollPane scrollPane_4 = new JScrollPane();
						scrollPane_4.setBounds(10, 11, 886, 322);
						panel.add(scrollPane_4);
						
						table_4 = new JTable();
						scrollPane_4.setViewportView(table_4);
						table_4.setForeground(new Color(255, 255, 255));
						table_4.setFont(new Font("Tahoma", Font.PLAIN, 15));
						table_4.setShowGrid(false);
						table_4.setShowHorizontalLines(false);
						table_4.setShowVerticalLines(false);
						table_4.setBackground(new Color(128, 128, 128));
						table_4.setDefaultEditor(Object.class, null);
						table_4.setModel(new DefaultTableModel(
							new Object[][] {
							},
							new String[] {
									"CPF", "Nome", "Posi\u00E7\u00E3o", "Salario", "dataNasc", "Nacionalidade", "Time", "FG", "PPG", "APG", "RPG", "TOPG", "STLPG", "BLKPG"
							}
						));
						DefaultTableModel tabela=(DefaultTableModel) table_4.getModel();
						List<jogador> listaJ=rdao.listarPPG();
						for(jogador j: listaJ) {
							String cpf=Integer.toString(j.getCpf());
							String nome=j.getNome();
							String posicao=j.getPosicao();
							String salario=Integer.toString(j.getSalario());
							String data=j.getData();
							String nacional=j.getNacionalidade();
							String timeJ=j.getTime();
							String fg=Integer.toString(j.getFg());
							String ppg=Integer.toString(j.getPpg());
							String apg=Integer.toString(j.getApg());
							String rpg=Integer.toString(j.getRpg());
							String to=Integer.toString(j.getTopg());
							String stl=Integer.toString(j.getStlpg());
							String blk=Integer.toString(j.getBlkpg());
							Object[] itens=new Object[] {
									cpf,
									nome,
									posicao,
									salario,
									data,
									nacional,
									timeJ,
									fg,
									ppg,
									apg,
									rpg,
									to,
									stl,
									blk
							};
							tabela.addRow(itens);
						}
						
							

					}else if(opc==6) {
						panel.removeAll();
						panel.repaint();
						
						
						JComboBox comboBox_1 = new JComboBox();
						comboBox_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
						comboBox_1.setModel(new DefaultComboBoxModel(new String[] {"C", "PG", "SF", "PF", "SG"}));
						comboBox_1.setBounds(0, 0, 90, 29);
						panel_1.add(comboBox_1);
						
						JButton btnNewButton_1 = new JButton("Pesquisar");
						btnNewButton_1.addActionListener(new ActionListener() {
							public void actionPerformed(ActionEvent e) {
								JScrollPane scrollPane_5 = new JScrollPane();
								scrollPane_5.setBounds(10, 11, 886, 322);
								panel.add(scrollPane_5);
								
								table_5 = new JTable();
								table_5.setForeground(new Color(255, 255, 255));
								table_5.setFont(new Font("Tahoma", Font.PLAIN, 15));
								table_5.setShowGrid(false);
								table_5.setShowHorizontalLines(false);
								table_5.setShowVerticalLines(false);
								table_5.setBackground(new Color(128, 128, 128));
								table_5.setDefaultEditor(Object.class, null);
								scrollPane_5.setViewportView(table_5);
								table_5.setModel(new DefaultTableModel(
									new Object[][] {
									},
									new String[] {
											"CPF", "Nome", "Posi\u00E7\u00E3o", "Salario", "dataNasc", "Nacionalidade", "Time", "FG", "PPG", "APG", "RPG", "TOPG", "STLPG", "BLKPG"
									}
								));
								DefaultTableModel tabela=(DefaultTableModel) table_5.getModel();
								String posicao=comboBox_1.getSelectedItem().toString();
								List<jogador> listaJ=rdao.listarPosicao(posicao);
								
								for(jogador j: listaJ) {
									String cpf=Integer.toString(j.getCpf());
									String nome=j.getNome();
									String salario=Integer.toString(j.getSalario());
									String data=j.getData();
									String nacional=j.getNacionalidade();
									String timeJ=j.getTime();
									String fg=Integer.toString(j.getFg());
									String ppg=Integer.toString(j.getPpg());
									String apg=Integer.toString(j.getApg());
									String rpg=Integer.toString(j.getRpg());
									String to=Integer.toString(j.getTopg());
									String stl=Integer.toString(j.getStlpg());
									String blk=Integer.toString(j.getBlkpg());
									Object[] itens=new Object[] {
											cpf,
											nome,
											posicao,
											salario,
											data,
											nacional,
											timeJ,
											fg,
											ppg,
											apg,
											rpg,
											to,
											stl,
											blk
									};
									tabela.addRow(itens);
								}
								
								
							}
							
						});
						btnNewButton_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
						btnNewButton_1.setBounds(116, 0, 129, 29);
						panel_1.add(btnNewButton_1);
						
						repaint();

						
					}
				}
			});
			btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 20));
			btnNewButton.setBounds(255, 42, 129, 29);
			fundo.add(btnNewButton);
			
			
			
			JLabel lblRelatrio = new JLabel("Relatório");
			lblRelatrio.setFont(new Font("Snap ITC", Font.PLAIN, 25));
			lblRelatrio.setBounds(278, 0, 321, 33);
			fundo.add(lblRelatrio);
			
						
			
			
			
			
			
			
		
		
		
	}
}
