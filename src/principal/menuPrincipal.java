package principal;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

import bean.estadio;
import dao.estadioDAO;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class menuPrincipal extends JFrame {

	private JPanel contentPane;
	private String nome;
	private String tipo;
	
	
	

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					menuPrincipal frame = new menuPrincipal();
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
	public menuPrincipal() {
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 953, 644);
		
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		
		ImageIcon t=new ImageIcon("C:\\\\Users\\\\arcom\\\\Downloads\\\\escrita.png");
		Image t1=t.getImage().getScaledInstance(953, 644, DO_NOTHING_ON_CLOSE);
		ImageIcon img=new ImageIcon(t1);
		JLabel fundo = new JLabel(img);
		fundo.setBounds(0, 0, 937, 583);
		contentPane.add(fundo);
		
		
		ImageIcon a=new ImageIcon("C:\\\\Users\\\\arcom\\\\Downloads\\\\logo DunkTime.png");
		Image a1=a.getImage().getScaledInstance(91, 81, DO_NOTHING_ON_CLOSE);
		ImageIcon logo=new ImageIcon(a1);
		
		JLabel labelLogo = new JLabel(logo);
		fundo.add(labelLogo);
		labelLogo.setBounds(0, 502, 91, 81);
		
		JLabel lblNewLabel = new JLabel("Login\r\n");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 13));
		lblNewLabel.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				login login=new login();
				login.setVisible(true);
				dispose();
				
				
			}
		});
		lblNewLabel.setBounds(0, 0, 67, 37);
		fundo.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Cadastro");
		lblNewLabel_1.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				cadastro cadastro=new cadastro();
				cadastro.setVisible(true);
			}
		});
		lblNewLabel_1.setFont(new Font("Tahoma", Font.BOLD | Font.ITALIC, 13));
		lblNewLabel_1.setBounds(67, 0, 71, 36);
		fundo.add(lblNewLabel_1);
		
		
		
	
		
		
	}
	
}
