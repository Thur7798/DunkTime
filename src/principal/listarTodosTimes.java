package principal;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import bean.jogador;
import bean.time;
import dao.socioDAO;
import dao.timeDAO;

import javax.swing.JScrollPane;

public class listarTodosTimes extends JFrame {
	private String tipo;
	private String nome;
	private JPanel contentPane;
	private JTable table;
	private JScrollPane scrollPane;
	private JLabel fundo;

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
	public listarTodosTimes(String tipo, String nome) {
		this.tipo=tipo;
		this.nome=nome;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 953, 455);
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
		Image t1=t.getImage().getScaledInstance(937, 416, DO_NOTHING_ON_CLOSE);
		ImageIcon img=new ImageIcon(t1);
		fundo = new JLabel(img);
		fundo.setBounds(0, 0, 937, 416);
		contentPane.add(fundo);
		
		JLabel lblNewLabel = new JLabel("Times da Liga");
		lblNewLabel.setFont(new Font("Snap ITC", Font.PLAIN, 25));
		lblNewLabel.setBounds(342, 0, 321, 33);
		fundo.add(lblNewLabel);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 39, 917, 318);
		fundo.add(scrollPane);
		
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
				"Franquia", "Conferencia", "Divis\u00E3o", "M\u00E9dia de Idade"
			}
		));
		
		DefaultTableModel tabela=(DefaultTableModel) table.getModel();
		timeDAO tdao=new timeDAO();
		List<time> lista=tdao.listar();
		for(time t11:lista) {
			String franquia=t11.getFranquia();
			String conferencia=t11.getConferencia();
			String divisao=t11.getDivisao();
			String mediaIdade=Integer.toString(t11.getMediaIdade());
			Object[] itens=new Object[] {
					franquia,
					conferencia,
					divisao,
					mediaIdade
			};
			tabela.addRow(itens);
			if(tipo.equals("Administrador")) {
				JButton btnEditar = new JButton("Editar\r\n");
				btnEditar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						int linha=table.getSelectedRow();
						String franquia=tabela.getValueAt(linha, 0).toString();
						String conferencia=tabela.getValueAt(linha, 1).toString();
						String divisao=tabela.getValueAt(linha, 2).toString();
						String mediaIdade=tabela.getValueAt(linha, 3).toString();
						editarTime editar=new editarTime(franquia, conferencia, divisao, mediaIdade, nome, tipo);
						editar.setVisible(true);
						dispose();
						
					}
				});
				btnEditar.setFont(new Font("Tahoma", Font.PLAIN, 20));
				btnEditar.setBounds(10, 354, 125, 32);
				fundo.add(btnEditar);
				
				JButton btnDeletar = new JButton("Deletar\r\n");
				btnDeletar.addActionListener(new ActionListener() {
					public void actionPerformed(ActionEvent e) {
						int linha=table.getSelectedRow();
						String franquia=tabela.getValueAt(linha, 0).toString();
						socioDAO sdao=new socioDAO();
						List<jogador> lista=sdao.listarJogador(franquia);
						for(jogador j: lista) {
							sdao.deletarJogador(j.getCpf());
							sdao.deletarSocio(j.getCpf());
						}
						if(tdao.deletarJogo(franquia)) {
							if(tdao.deletar(franquia)) {
								JOptionPane.showMessageDialog(contentPane, "Time deletado com sucesso");
								tabela.removeRow(linha);
							}else {
								JOptionPane.showMessageDialog(contentPane, "Erro ao deletar time!");
							}
						}
						
					}
				});
				btnDeletar.setFont(new Font("Tahoma", Font.PLAIN, 20));
				btnDeletar.setBounds(802, 354, 125, 32);
				fundo.add(btnDeletar);
			}
			repaint();
		}
	}

}
