package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import bean.time;

public class timeDAO {
	private Connection conn;
	public timeDAO() {
		conn=new dunktime().getConnection();
	}
	public int inserir(time time) {
		String sql="Insert into time(Franquia, Conferencia, Divisão, MédiaIdade) value (?,?,?,?)";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setString(1, time.getFranquia());
			stmt.setString(2, time.getConferencia());
			stmt.setString(3, time.getDivisao());
			stmt.setInt(4, time.getMediaIdade());
			stmt.execute();
			stmt.close();
			return 0;
		}catch(Exception e) {
			return 1;
		}
	}
	public time getTime(String franquia) {
		String sql="Select * from time where Franquia=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setString(1, franquia);
			ResultSet rs=stmt.executeQuery();
			if(rs.next()) {
				time time=new time(franquia, rs.getString(2), rs.getString(3), rs.getInt(4));
				return time;
			}else {
				return null;
			}
		}catch(Exception e) {
			return null;
		}
	}
	public void editar(time time) {
		String sql="Update time set Conferencia=?, Divisão=?, MédiaIdade=? where Franquia=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setString(1, time.getConferencia());
			stmt.setString(2, time.getDivisao());
			stmt.setInt(3, time.getMediaIdade());
			stmt.setString(4, time.getFranquia());
			stmt.execute();
		}catch(Exception e) {
			System.out.println("Erro ao atualizar time");
		}
	}
	public boolean deletar(String franquia) {
		String sql="Delete from time where Franquia=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setString(1, franquia);
			stmt.execute();
			return true;
		}catch(Exception e) {
			return false;
		}
	}
	public List<time> listar(){
		String sql="select * from time";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			ResultSet rs=stmt.executeQuery();
			List<time> lista=new ArrayList<>();
			while(rs.next()) {
				time time=new time(rs.getString(1), rs.getString(2), rs.getString(3), rs.getInt(4));
				lista.add(time);
			}
			return lista;
		}catch(Exception e){
			return null;
		}
	}
	public boolean verificar(String time) {
		List<time> lista=listar();
		for(time t:lista) {
			if(time.equals(t.getFranquia())) {
				return true;
			}
		}
		return false;
	}
	public boolean deletarJogo(String time) {
		String sql="delete from jogo where Franquia_Casa=? or Franquia_Visitante=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setString(1, time);
			stmt.setString(2, time);
			stmt.execute();
			return true;
		}catch(Exception e) {
			return false;
		}
	}
}
