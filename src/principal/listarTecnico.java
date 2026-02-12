package principal;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.util.Date;
import java.util.List;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import bean.tecnico;
import bean.time;
import dao.socioDAO;
import dao.timeDAO;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.JScrollPane;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.awt.event.ActionEvent;

public class listarTecnico extends JFrame {

	private JPanel contentPane;
	private JTable table;
	private String tipo;
	private String nomeU;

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
	public listarTecnico(String tipo, String nomeU) {
		this.tipo=tipo;
		this.nomeU=nomeU;
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 953, 476);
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
					relatorio relatorio=new relatorio(tipo, nomeU);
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
					relatorio relatorio=new relatorio(tipo, nomeU);
					relatorio.setVisible(true);
					dispose();
				}
			});
			menuBar.add(mnNewMenu_71);
		}
		
		ImageIcon t=new ImageIcon("C:\\\\Users\\\\arcom\\\\Downloads\\\\graffiti-imagem-com-bolas-de-basquete-400-6013309.jpg");
		Image t1=t.getImage().getScaledInstance(937, 440, DO_NOTHING_ON_CLOSE);
		ImageIcon img=new ImageIcon(t1);
		
		JLabel fundo = new JLabel(img);
		fundo.setBounds(0, -3, 937, 440);
		contentPane.add(fundo);
		
		JLabel lblNewLabel = new JLabel("Time:");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel.setBounds(10, 41, 69, 25);
		fundo.add(lblNewLabel);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setBounds(89, 44, 178, 22);
		fundo.add(comboBox);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(255, 255, 125));
		panel.setBounds(0, 77, 937, 360);
		fundo.add(panel);
		panel.setLayout(null);
		panel.setOpaque(false);
		
		
		JButton btnNewButton = new JButton("Pesquisar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				
				String time=comboBox.getSelectedItem().toString();
				socioDAO sdao=new socioDAO();
				List<tecnico> lista=sdao.getTecnico(time);
				if(lista==null) {
					JOptionPane.showMessageDialog(contentPane, "Nenhum tecnico encontrado!");
				}else {
					JScrollPane scrollPane = new JScrollPane();
					scrollPane.setBounds(10, 11, 917, 263);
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
							"CPF", "Nome", "Salario", "DataNasc", "Nacionalidade", "Time", "Credencial"
						}
					));
					
					DefaultTableModel tabela=(DefaultTableModel) table.getModel();
					for(tecnico t:lista) {
						String cpf=Integer.toString(t.getCpf());
						String nome=t.getNome();
						String salario=Integer.toString(t.getSalario());
						String data=t.getData();
						String nacional=t.getNacionalidade();
						String credencial=Integer.toString(t.getCredencial());
						Object[] itens=new Object[]{
								cpf,
								nome,
								salario,
								data,
								nacional,
								time,
								credencial
						};
						tabela.addRow(itens);
					}
					if(tipo.equals("Administrador")) {
						JButton btnEditar = new JButton("Editar\r\n");
						btnEditar.addActionListener(new ActionListener() {
							public void actionPerformed(ActionEvent e) {
								SimpleDateFormat modelo=new SimpleDateFormat("dd/MM/yyyy");
								Date dataSelecionada;
								try {
									int linha=table.getSelectedRow();
									String cpf=tabela.getValueAt(linha, 0).toString();
									String nome=tabela.getValueAt(linha, 1).toString();
									String salario=tabela.getValueAt(linha, 2).toString();
									String d=tabela.getValueAt(linha, 3).toString();
									dataSelecionada = modelo.parse(d);
									SimpleDateFormat dataDia=new SimpleDateFormat("dd");
									SimpleDateFormat dataMes=new SimpleDateFormat("MM");
									SimpleDateFormat dataAno=new SimpleDateFormat("yyyy");
									String dia=dataDia.format(dataSelecionada);
									String mes=dataMes.format(dataSelecionada);
									String ano=dataAno.format(dataSelecionada);
									String data=ano + "-" + mes + "-" + dia;
									String nacionalidade=tabela.getValueAt(linha, 4).toString();
									String time=tabela.getValueAt(linha, 5).toString();
									String credencial=tabela.getValueAt(linha, 6).toString();
									editarTecnico editar=new editarTecnico(cpf, nome, salario, data, time, nacionalidade, credencial, nomeU, tipo);
									editar.setVisible(true);
									dispose();
								}catch(Exception erro) {
									JOptionPane.showMessageDialog(contentPane, "Erro!");
								}
								
							}
						});
						btnEditar.setBounds(10, 285, 125, 32);
						panel.add(btnEditar);
						btnEditar.setFont(new Font("Tahoma", Font.PLAIN, 20));
						
						JButton btnDeletar = new JButton("Deletar\r\n");
						btnDeletar.addActionListener(new ActionListener() {
							public void actionPerformed(ActionEvent e) {
								int linha=table.getSelectedRow();
								String cpf=tabela.getValueAt(linha, 0).toString();
								int Cpf=Integer.parseInt(cpf);
								if(sdao.deletarTecnico(Cpf)) {
									if(sdao.deletarTelefone(Cpf)) {
										if(sdao.deletarSocio(Cpf)) {
											JOptionPane.showMessageDialog(contentPane, "Tecnico deletado com sucesso!");
											tabela.removeRow(linha);
										}else {
											JOptionPane.showMessageDialog(contentPane, "Erro ao deletar sócio!");
										}
									}
								}else {
									JOptionPane.showMessageDialog(contentPane, "Erro ao deletar técnio!");
								}
							}
						});
						btnDeletar.setBounds(802, 285, 125, 32);
						panel.add(btnDeletar);
						btnDeletar.setFont(new Font("Tahoma", Font.PLAIN, 20));
					}
				}
				
				
				
				
				}
			
		});
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnNewButton.setBounds(305, 41, 135, 25);
		fundo.add(btnNewButton);
		
		JLabel lblTecnicosDoLiga = new JLabel("Tecnicos do liga");
		lblTecnicosDoLiga.setFont(new Font("Snap ITC", Font.PLAIN, 25));
		lblTecnicosDoLiga.setBounds(351, -3, 321, 33);
		fundo.add(lblTecnicosDoLiga);
		
		
		
		timeDAO tdao=new timeDAO();
		List<time> lista=tdao.listar();
		for(time t11:lista) {
			
			comboBox.addItem(t11.getFranquia());
		}
		
		
	}
}
