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
import java.awt.Image;

import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.util.List;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.ImageIcon;

public class login extends menuPrincipal {

	private JPanel contentPane;
	private JTextField txtUsuario;
	private JPasswordField txtSenha;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					login frame = new login();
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
	public login() {
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 513, 237);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(200, 196, 219));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Usuario:");
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel.setBounds(0, 11, 99, 27);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Senha:");
		lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		lblNewLabel_1.setBounds(0, 49, 99, 32);
		contentPane.add(lblNewLabel_1);
		
		txtUsuario = new JTextField();
		txtUsuario.setColumns(10);
		txtUsuario.setBounds(101, 11, 146, 30);
		contentPane.add(txtUsuario);
		
		txtSenha = new JPasswordField();
		txtSenha.setBounds(101, 49, 146, 29);
		contentPane.add(txtSenha);
		
		JButton btnNewButton = new JButton("Entrar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				char[] senhaChar=txtSenha.getPassword();
				String senha=new String(senhaChar);
				contaDAO cdao=new contaDAO();
				List<conta> contas=cdao.listarTodos();
				boolean flag=false;
				for(conta c:contas) {
					if(c.getUsuario().equals(txtUsuario.getText())) {
						if(c.getSenha().equals(senha)) {
							JOptionPane.showMessageDialog(contentPane, "Bem vindo " + c.getNome());
							
							menuP menu=new menuP(c.getNome(), c.getTipo());
							menu.setVisible(true);
							flag=true;
							dispose();
							
							
						}
					}
				}
				if(flag==false) {
					JOptionPane.showMessageDialog(contentPane, "Usuario não encontrado");
				}
			}
		});
		btnNewButton.setFont(new Font("Tahoma", Font.PLAIN, 20));
		btnNewButton.setBounds(163, 160, 120, 27);
		contentPane.add(btnNewButton);
		
		ImageIcon t=new ImageIcon("C:\\Users\\arcom\\Downloads\\voltar.png");
		Image t1=t.getImage().getScaledInstance(60, 32, DO_NOTHING_ON_CLOSE);
		ImageIcon img=new ImageIcon(t1);
		
		JLabel voltar = new JLabel(img);
		voltar.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				menuPrincipal menu=new menuPrincipal();
				menu.setVisible(true);
				dispose();
				
			}
		});
		voltar.setBounds(0, 166, 60, 32);
		contentPane.add(voltar);
		
	}
}
