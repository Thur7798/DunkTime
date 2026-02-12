
package principal;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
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

import bean.estadio;
import bean.jogo;
import bean.time;
import dao.jogoDAO;

public class editarJogo extends JFrame {

	private JPanel contentPane;
	private String timeCasa;
	private String timeVisitante;
	private String data;
	private String hora;
	private String codigo;
	private JTextField txtData;
	private JTextField txtTimeCasa;
	private JTextField txtTimeVisitante;
	private JTextField txtCodigo;
	private String nome;
	private String tipo;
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
	public editarJogo(String timeC, String timeV, String codigo, String data, String hora, String nome, String tipo) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 953, 530);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setBackground(new Color(255, 255, 125));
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
		
		JLabel lblNewLabel = new JLabel("Editar Jogos\r\n");
		lblNewLabel.setFont(new Font("Snap ITC", Font.PLAIN, 25));
		lblNewLabel.setBounds(312, 0, 321, 33);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Time da casa:\r\n\r\n");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(10, 50, 149, 33);
		contentPane.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Time Visitante:");
		lblNewLabel_1_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_1.setBounds(10, 110, 149, 33);
		contentPane.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_2 = new JLabel("Data:\r\n");
		lblNewLabel_1_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_2.setBounds(10, 223, 98, 33);
		contentPane.add(lblNewLabel_1_2);
		
		JLabel lblNewLabel_1_3 = new JLabel("Codigo de Estadio:");
		lblNewLabel_1_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_3.setBounds(10, 167, 190, 33);
		contentPane.add(lblNewLabel_1_3);
		
		JLabel lblNewLabel_1_4 = new JLabel("Hora:");
		lblNewLabel_1_4.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1_4.setBounds(10, 272, 98, 33);
		contentPane.add(lblNewLabel_1_4);
		
		MaskFormatter mascaraHora = null;
		try {
			mascaraHora = new MaskFormatter("##h##");
			mascaraHora.setPlaceholder("_");
		} catch (ParseException e1) {
			JOptionPane.showMessageDialog(contentPane, "Erro na formatação!");
			System.exit(-1);
		}
		
		JFormattedTextField txtHora = new JFormattedTextField(mascaraHora);
		txtHora.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtHora.setBounds(86, 269, 87, 33);
		contentPane.add(txtHora);
		
		
		
		txtData = new JTextField();
		txtData.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtData.setEditable(false);
		txtData.setBounds(97, 227, 131, 33);
		contentPane.add(txtData);
		txtData.setColumns(10);
		
		txtTimeCasa = new JTextField();
		txtTimeCasa.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtTimeCasa.setEditable(false);
		txtTimeCasa.setColumns(10);
		txtTimeCasa.setBounds(158, 50, 262, 33);
		contentPane.add(txtTimeCasa);
		
		txtTimeVisitante = new JTextField();
		txtTimeVisitante.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtTimeVisitante.setEditable(false);
		txtTimeVisitante.setColumns(10);
		txtTimeVisitante.setBounds(169, 110, 278, 33);
		contentPane.add(txtTimeVisitante);
		
		txtCodigo = new JTextField();
		txtCodigo.setFont(new Font("Tahoma", Font.PLAIN, 20));
		txtCodigo.setEditable(false);
		txtCodigo.setColumns(10);
		txtCodigo.setBounds(210, 167, 98, 33);
		contentPane.add(txtCodigo);
		
		txtTimeCasa.setText(timeC);
		txtTimeVisitante.setText(timeV);
		txtCodigo.setText(codigo);
		txtData.setText(data);
		txtHora.setText(hora);
		JButton btnCadastrar_1 = new JButton("Editar\r\n");
		btnCadastrar_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String timeCasa=txtTimeCasa.getText();
				String timeVisitante=txtTimeVisitante.getText();
				int codigo=Integer.parseInt(txtCodigo.getText());
				String d=txtData.getText();
				SimpleDateFormat data=new SimpleDateFormat("dd/MM/yyyy");
				Date dataT;
				try {
					dataT = data.parse(d);
					SimpleDateFormat dataDia=new SimpleDateFormat("dd");
					SimpleDateFormat dataMes=new SimpleDateFormat("MM");
					SimpleDateFormat dataAno=new SimpleDateFormat("yyyy");
					
					String dia=dataDia.format(dataT);
					String mes=dataMes.format(dataT);
					String ano=dataAno.format(dataT);
					
					String date=ano+"-"+mes+"-"+dia;
					
					jogoDAO jdao=new jogoDAO();
					jogo jogo=new jogo(timeCasa, timeVisitante, codigo, date, txtHora.getText());
					jdao.editar(jogo);
					JOptionPane.showMessageDialog(contentPane, "Jogo atualizado com sucesso!");
					txtHora.setText("");
				} catch (ParseException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
				
				
				
			}
		});
		btnCadastrar_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnCadastrar_1.setBounds(369, 423, 141, 33);
		contentPane.add(btnCadastrar_1);
		
		ImageIcon t=new ImageIcon("C:\\\\Users\\\\arcom\\\\Downloads\\\\graffiti-imagem-com-bolas-de-basquete-400-6013309.jpg");
		Image t1=t.getImage().getScaledInstance(937, 469, DO_NOTHING_ON_CLOSE);
		ImageIcon img=new ImageIcon(t1);
		
		JLabel lblNewLabel_2 = new JLabel(img);
		lblNewLabel_2.setBounds(0, 0, 937, 469);
		contentPane.add(lblNewLabel_2);
	}
}
