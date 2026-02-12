package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import bean.estadio;
import bean.jogo;
import bean.time;

public class jogoDAO {
	private Connection conn;
	public jogoDAO() {
		conn=new dunktime().getConnection();
	}
	public List<time> listarTime(){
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
	public List<estadio> listarEstadio(){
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
	public int inserir(jogo jogo) {
		String sql="insert into jogo(Franquia_Casa, Franquia_Visitante, cod_estadio, DataJ, Hora) values (?,?,?,?,?)";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setString(1, jogo.getFranquiaCasa());
			stmt.setString(2, jogo.getFranquiaVisitante());
			stmt.setInt(3, jogo.getCodEstadio());
			stmt.setString(4, jogo.getDataJogo());
			stmt.setString(5, jogo.getHora());
			stmt.execute();
			return 0;
		}catch(Exception e) {
			return 1; 
		}
	}
	public List<jogo> listar() {
		String sql="Select * from jogo";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			List<jogo> lista=new ArrayList<>();
			ResultSet rs=stmt.executeQuery();
			while(rs.next()) {
				SimpleDateFormat data=new SimpleDateFormat("dd/MM/yyyy");
				String date=data.format(rs.getDate(4));
				jogo jogo=new jogo(rs.getString(1), rs.getString(2), rs.getInt(3), date, rs.getString(5));
				lista.add(jogo);
			}
			return lista;
		}catch(Exception e) {
			return null;
		}
	}
	public boolean deletar(String timeCasa, String timeVisitante, int codEstadio, String data) {
		String sql="Delete from jogo where Franquia_Casa=? and Franquia_Visitante=? and cod_estadio=? and DataJ=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setString(1, timeCasa);
			stmt.setString(2, timeVisitante);
			stmt.setInt(3, codEstadio);
			stmt.setString(4, data);
			stmt.execute();
			return true;
		}catch(Exception e) {
			return false;
		}
	}
	public void editar(jogo jogo) {
		String sql="Update jogo set hora=? where Franquia_Casa=? and Franquia_Visitante=? and cod_estadio=? and DataJ=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setString(1, jogo.getHora());
			stmt.setString(2, jogo.getFranquiaCasa());
			stmt.setString(3, jogo.getFranquiaVisitante());
			stmt.setInt(4, jogo.getCodEstadio());
			stmt.setString(5, jogo.getDataJogo());
			stmt.execute();
		}catch(Exception e) {
			System.out.println("Erro ao atualizar jogo");
		}
	}
	public List<jogo> listarJogos(String data){
		String sql="select * from jogo where DataJ=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setString(1, data);
			ResultSet rs=stmt.executeQuery();
			List<jogo> lista=new ArrayList<>();
			while(rs.next()) {
				SimpleDateFormat dateFormat=new SimpleDateFormat("dd/MM/yyyy");
				String date=dateFormat.format(rs.getDate(4));
				jogo jogo=new jogo(rs.getString(1), rs.getString(2), rs.getInt(3), date, rs.getString(5));
				lista.add(jogo);
			}
			return lista;
		}catch(Exception e) {
			return null;
		}
	}
	public boolean verificar (String timeC, String timeV, String data, int cod) {
		List<jogo> lista=listar();
		for(jogo j: lista) {
			if(j.getFranquiaCasa().equals(timeC) && j.getFranquiaVisitante().equals(timeV) && j.getDataJogo().equals(data) & j.getCodEstadio()==cod) {
				return true;
			}
		}
		return false;
	}
}
