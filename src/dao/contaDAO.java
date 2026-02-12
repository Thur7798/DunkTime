package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.conta;

public class contaDAO {
	private Connection conn;
	public contaDAO(){
		conn=new dunktime().getConnection();
	}
	public int cadastro(conta conta) {
		String sql="Insert into conta(nome, usuario, senha, tipo) values (?,?,?,?)";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setString(1, conta.getNome());
			stmt.setString(2, conta.getUsuario());
			stmt.setString(3, conta.getSenha());
			stmt.setString(4, conta.getTipo());
			stmt.execute();
			return 0;
			
		}catch(Exception e) {
			e.getStackTrace();
			return 1;
		}
	}
	public List<conta> listarTodos(){
		String sql="select * from conta";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			ResultSet rs=stmt.executeQuery();
			List<conta> lista=new ArrayList<>();
			while(rs.next()) {
				conta conta=new conta(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4));
				lista.add(conta);
			}
			return lista;
			
		}catch(Exception e) {
			e.getStackTrace();
			return null;
		}
	}
}
