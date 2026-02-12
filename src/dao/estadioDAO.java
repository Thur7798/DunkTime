package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import bean.estadio;

public class estadioDAO {
	private Connection conn;
	public estadioDAO(){
		conn=new dunktime().getConnection();
	}
	public int inserir(estadio e) {
		String sql="insert into estadio(Codigo, Capacidade, Num, Logradouro, Bairro, Cidade, Estado, Pais) values (?,?,?,?,?,?,?,?)";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setInt(1, e.getCodigo());
			stmt.setInt(2, e.getCapacidade());
			stmt.setInt(3, e.getNum());
			stmt.setString(4, e.getLogradouro());
			stmt.setString(5, e.getBairro());
			stmt.setString(6, e.getCidade());
			stmt.setString(7, e.getEstado());
			stmt.setString(8, e.getPais());
			stmt.execute();
			stmt.close();
		}catch(Exception erro) {
			System.out.println("Erro ao adicionar estadio! Erro: " + erro);
		}
		return 0;
		
	}
	public estadio getEstadio(int codigo) {
		String sql="Select * from estadio where Codigo=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setInt(1, codigo);
			stmt.executeQuery();
			ResultSet rs=stmt.getResultSet();
			if(rs.next()) {
				estadio estadio=new estadio(codigo, rs.getInt(2), rs.getInt(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8));
				return estadio;
			}else {
				return null;
			}
			
			
		}catch(Exception e) {
			return null;
		}
	}
	public void editar(estadio estadio) {
		String sql="Update estadio set Capacidade=?, Num=?, Logradouro=?, Bairro=?, Cidade=?, Estado=?, Pais=? where Codigo=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setInt(1, estadio.getCapacidade());
			stmt.setInt(2, estadio.getNum());
			stmt.setString(3, estadio.getLogradouro());
			stmt.setString(4, estadio.getBairro());
			stmt.setString(5, estadio.getCidade());
			stmt.setString(6, estadio.getEstado());
			stmt.setString(7, estadio.getPais());
			stmt.setInt(8, estadio.getCodigo());
			stmt.execute();
			
		}catch(Exception e) {
			System.out.println("Erro ao atualizar estadio!");
			
		}
	}
	public boolean deletar(int codigo) {
		String sql="Delete from estadio where Codigo=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setInt(1, codigo);
			stmt.execute();
			return true;
		}catch(Exception e) {
			return false;
			
		}
	}
	public List<estadio> lista(){
		String sql="Select * from estadio";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			ResultSet rs=stmt.executeQuery();
			List<estadio> Lista=new ArrayList<>();
			while(rs.next()) {
				estadio estadio=new estadio(rs.getInt(1), rs.getInt(2), rs.getInt(3), rs.getString(4), rs.getString(5), rs.getString(6), rs.getString(7), rs.getString(8));
				Lista.add(estadio);
			}
			return Lista;
			
		}catch(Exception e) {
			return null;
		}
	}
	public boolean verificar(int codigo) {
		List<estadio> lista=lista();
		for(estadio arena:lista) {
			if(codigo==arena.getCodigo()) {
				return true;
			}
		}
		return false;
	}
	public boolean deletarJogo(int codigo) {
		String sql="delete from jogo where cod_estadio=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setInt(1, codigo);
			stmt.execute();
			return true;
		}catch (Exception e){
			return false;
		}
	}
	
}
