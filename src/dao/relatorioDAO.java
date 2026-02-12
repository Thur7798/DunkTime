package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import bean.estadio;
import bean.jogador;
import bean.time;

public class relatorioDAO {
	private Connection conn;
	public relatorioDAO() {
		conn=new dunktime().getConnection();
	}
	public List<time> listarOeste(){
		String sql="select * from time where conferencia='Oeste'";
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
	public List<time> listarLeste(){
		String sql="select * from time where conferencia='Leste'";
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
	public List<estadio> listaCapacidade(){
		String sql="Select * from estadio order by capacidade desc";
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
	public List<time> listarIdade(){
		String sql="select * from time order by MédiaIdade asc";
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
	public List<jogador> listarPPG(){
		String sql="select s.CPF, s.nome, j.Posição ,s.salario, s.dataNasc, s.Nacionalidade, s.Franquia_Time, j.FG, j.PPG,j.APG, j.RPG, j.TOPG, j.STLPG, j.BLKPG from sócio s inner join jogador j on s.CPF=j.Cpf_Socio order by j.PPG desc";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			ResultSet rs=stmt.executeQuery();
			List<jogador> lista=new ArrayList<>();
			while(rs.next()) {
				SimpleDateFormat data=new SimpleDateFormat("dd/MM/yyyy");
				String date=data.format(rs.getDate(5));
				jogador jogador=new jogador(rs.getInt(1), rs.getInt(4), date, rs.getString(6), rs.getString(2), rs.getString(7), rs.getInt(8), rs.getInt(9), rs.getInt(10), rs.getInt(11), rs.getInt(12), rs.getInt(13),rs.getInt(14) ,rs.getString(3));
				lista.add(jogador);
			}
			return lista;
		}catch(Exception e) {
			return null;
		}
	}
	public List<jogador> listarPosicao(String posicao){
		String sql="select s.CPF, s.nome, j.Posição , s.salario, s.dataNasc, s.Nacionalidade, s.Franquia_Time, j.FG, j.PPG,j.APG, j.RPG, j.TOPG, j.STLPG, j.BLKPG from sócio s inner join jogador j on s.CPF=j.Cpf_Socio where j.Posição=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setString(1, posicao);
			ResultSet rs=stmt.executeQuery();
			List<jogador> lista=new ArrayList<>();
			while(rs.next()) {
				SimpleDateFormat dateFormat=new SimpleDateFormat("dd/MM/yyyy");
				String date=dateFormat.format(rs.getDate(5));
				jogador jogador=new jogador(rs.getInt(1), rs.getInt(4), date, rs.getString(6), rs.getString(2), rs.getString(7), rs.getInt(8), rs.getInt(9), rs.getInt(10), rs.getInt(11), rs.getInt(12), rs.getInt(13),rs.getInt(14) ,rs.getString(3));
				lista.add(jogador);
			}
			return lista;
		}catch(Exception e) {
			return null;
		}
	}
	
	
}
