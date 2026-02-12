package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import bean.jogador;
import bean.socio;
import bean.tecnico;
import bean.telefone;
import bean.time;

public class socioDAO {
	private Connection conn;
	public socioDAO() {
		conn=new dunktime().getConnection();
	}
	public int inserir(socio socio) {
		String sql="Insert into sócio(CPF, salario, dataNasc, Nacionalidade, nome, Franquia_Time) values(?,?,?,?,?,?)";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setInt(1, socio.getCpf());
			stmt.setInt(2, socio.getSalario());
			stmt.setString(3, socio.getData());
			stmt.setString(4, socio.getNacionalidade());
			stmt.setString(5, socio.getNome());
			stmt.setString(6, socio.getTime());
			stmt.execute();
			return 0;
		}catch(Exception e) {
			return 1;
		}
	}
	
	public List<socio> lista(){
		String sql="select * from sócio";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			List<socio> lista=new ArrayList<>();
			ResultSet rs=stmt.executeQuery();
			while(rs.next()) {
				String date=rs.getDate(3).toString();
				socio socio=new socio(rs.getInt(1), rs.getInt(2), date, rs.getString(4), rs.getString(5), rs.getString(6));
				lista.add(socio);
			}
			return lista;
		}catch(Exception e) {
			e.getStackTrace();
			return null;
		}
	}
	public int inserirJogador(jogador jogador) {
		String sql="Insert into jogador(Cpf_Socio, FG, PPG, APG, RPG, TOPG, STLPG, BLKPG, Posição) value (?,?,?,?,?,?,?,?, ?)";
			try {
				PreparedStatement stmt=this.conn.prepareStatement(sql);
				stmt.setInt(1, jogador.getCpf());
				stmt.setInt(2, jogador.getFg());
				stmt.setInt(3, jogador.getPpg());
				stmt.setInt(4, jogador.getApg());
				stmt.setInt(5, jogador.getRpg());
				stmt.setInt(6, jogador.getTopg());
				stmt.setInt(7, jogador.getStlpg());
				stmt.setInt(8, jogador.getBlkpg());
				stmt.setString(9, jogador.getPosicao());
				stmt.execute();
				return 0;
			}catch(Exception er){
				return 1;
			}
		
	}
	public int inserirTecnico(tecnico tecnico) {
		String sql="Insert into tecnico(Cpf_Socio, Credencial) values (?,?)";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setInt(1, tecnico.getCpf());
			stmt.setInt(2, tecnico.getCredencial());
			stmt.execute();
			return 0;
		}catch(Exception e) {
			return 1;
		}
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
	public List<jogador> getJogador(){
		String sql="select s.CPF, s.nome, j.Posição , s.salario, s.dataNasc, s.Nacionalidade, s.Franquia_Time, j.FG, j.PPG,j.APG, j.RPG, j.TOPG, j.STLPG, j.BLKPG\r\n"
				+ "from sócio s inner join jogador j on s.CPF=j.Cpf_Socio order by s.CPF asc";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			ResultSet rs=stmt.executeQuery();
			List<jogador> listaJ=new ArrayList<>();
			while(rs.next()) {
				SimpleDateFormat dateFormat=new SimpleDateFormat("dd/MM/yyyy");
				String date=dateFormat.format(rs.getDate(5));
				jogador jogador=new jogador(rs.getInt(1), rs.getInt(4), date, rs.getString(6), rs.getString(2), rs.getString(7), rs.getInt(8), rs.getInt(9), rs.getInt(10), rs.getInt(11), rs.getInt(12), rs.getInt(13),rs.getInt(14) ,rs.getString(3));
				listaJ.add(jogador);
			}
			return listaJ;
		}catch(Exception e) {
			return null;
		}
	}
	public List<tecnico> getTecnico(String time) {
		String sql="select s.CPF, s.nome, s.salario, s.dataNasc, s.Nacionalidade, s.Franquia_Time, t.Credencial\r\n"
				+ "from sócio s inner join tecnico t on s.CPF=t.Cpf_Socio\r\n"
				+ "where s.Franquia_Time=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setString(1, time);
			ResultSet rs=stmt.executeQuery();
			List<tecnico> lista=new ArrayList<>();
			while(rs.next()) {
				SimpleDateFormat dateFormat=new SimpleDateFormat("dd/MM/yyyy");
				String date=dateFormat.format(rs.getDate(4));
				tecnico tecnico=new tecnico(rs.getInt(1), rs.getInt(3), date, rs.getString(5), rs.getString(2), rs.getString(6), rs.getInt(7));
				lista.add(tecnico);
			}
			return lista;
		}catch(Exception e) {
			return null;
		}
	}
	public List<jogador> listarJogador(String time){
		String sql="select s.CPF, s.nome, j.Posição ,s.salario, s.dataNasc, s.Nacionalidade, s.Franquia_Time, j.FG, j.PPG,j.APG, j.RPG, j.TOPG, j.STLPG, j.BLKPG  from sócio s inner join jogador j on s.CPF=j.Cpf_Socio where s.Franquia_Time=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setString(1, time);
			ResultSet rs=stmt.executeQuery();
			List<jogador> lista=new ArrayList<>();
			while(rs.next()) {
				SimpleDateFormat dateFormat=new SimpleDateFormat("dd/MM/yyyy");
				String date=dateFormat.format(rs.getDate(5));
				jogador jogador=new jogador(rs.getInt(1), rs.getInt(4), date, rs.getString(6), rs.getString(2), rs.getString(7), rs.getInt(8), rs.getInt(9), rs.getInt(10), rs.getInt(11), rs.getInt(12), rs.getInt(13),rs.getInt(14) ,rs.getString(3));
				lista.add(jogador);
			}
			return lista;
		}catch(SQLException e) {
			e.printStackTrace();
			return null;
		}
	}
	
	
	public List<tecnico> listarTecnico(){
		String sql="select s.CPF, s.nome, s.salario, s.dataNasc, s.Nacionalidade, s.Franquia_Time, t.Credencial\r\n"
				+ "from sócio s inner join tecnico t on s.CPF=t.Cpf_Socio\r\n"
				+ "order by s.CPF asc";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			ResultSet rs=stmt.executeQuery();
			List<tecnico> lista=new ArrayList<>();
			while(rs.next()) {
				SimpleDateFormat dateFormat=new SimpleDateFormat("dd/MM/yyyy");
				String date=dateFormat.format(rs.getDate(4));
				tecnico tecnico=new tecnico(rs.getInt(1), rs.getInt(3), date, rs.getString(5), rs.getString(2), rs.getString(6), rs.getInt(7));
				lista.add(tecnico);
			}
			return lista;
		}catch(Exception e) {
			return null;
		}
	}
	public boolean deletarJogador(int cpf) {
		String sql="delete from jogador where Cpf_Socio=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setInt(1, cpf);
			stmt.execute();
			return true;
		}catch(Exception e) {
			return false;
		}
	}
	public boolean deletarSocio(int cpf) {
		String sql="delete from sócio where CPF=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setInt(1, cpf);
			stmt.execute();
			return true;
		}catch(Exception e) {
			e.getStackTrace();
			return false;
		}
	}
	
	public void editarSocio(socio socio) {
		String sql="Update sócio set salario=?, Nacionalidade=?, nome=?, Franquia_Time=? where CPF=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setInt(1, socio.getSalario());
			stmt.setString(2, socio.getNacionalidade());
			stmt.setString(3, socio.getNome());
			stmt.setString(4, socio.getTime());
			stmt.setInt(5, socio.getCpf());
			stmt.execute();
		}catch(Exception e) {
			e.getStackTrace();
		}
		
	}
	public void editarJogador(jogador jogador) {
		String sql="Update jogador set Posição=?, FG=?, PPG=?, APG=?, RPG=?, TOPG=?, STLPG=?, BLKPG=? where Cpf_Socio=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setString(1, jogador.getPosicao());
			stmt.setInt(2, jogador.getFg());
			stmt.setInt(3, jogador.getPpg());
			stmt.setInt(4, jogador.getApg());
			stmt.setInt(5, jogador.getRpg());
			stmt.setInt(6, jogador.getTopg());
			stmt.setInt(7, jogador.getStlpg());
			stmt.setInt(8, jogador.getBlkpg());
			stmt.setInt(9, jogador.getCpf());
			stmt.execute();
		}catch(Exception e) {
			e.getStackTrace();
		}
	}
	public boolean deletarTecnico(int cpf) {
		String sql="delete from tecnico where Cpf_Socio=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setInt(1, cpf);
			stmt.execute();
			return true;
		}catch(Exception e) {
			e.getStackTrace();
			return false;
		}
	}
	public void editarTecnico(tecnico tecnico) {
		String sql="Update tecnico set Credencial=? where Cpf_Socio=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setInt(1, tecnico.getCredencial());
			stmt.setInt(2, tecnico.getCpf());
			stmt.execute();
		}catch(Exception e) {
			e.getStackTrace();
		}
	}
	public int inserirTelefone(int cpf, int telefone) {
		String sql="Insert into tel_socio(Cpf_Socio, Telefone) values(?,?)";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setInt(1, cpf);
			stmt.setInt(2, telefone);
			stmt.execute();
			return 0;
		}catch(Exception e) {
			e.getStackTrace();
			return 1;
		}
	}
	public List<telefone> listarTelefone() {
		String sql="select s.*, t.Telefone from sócio s inner join tel_socio t on s.CPF=t.Cpf_Socio order by s.CPF asc";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			ResultSet rs=stmt.executeQuery();
			List<telefone> listaT=new ArrayList<>();
			while(rs.next()) {
				SimpleDateFormat dateFormat=new SimpleDateFormat("dd/MM/yyyy");
				String date=dateFormat.format(rs.getDate(3));
				telefone tel=new telefone(rs.getInt(1),rs.getInt(2), date, rs.getString(4), rs.getString(5), rs.getString(6), rs.getInt(7));
				listaT.add(tel);
			}
			return listaT;
			
		}catch (Exception e){
			e.getStackTrace();
			return null;
		}
	}
	public boolean deletarTelefone(int cpf) {
		String sql="delete from tel_socio where Cpf_Socio=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setInt(1, cpf);
			stmt.execute();
			return true;
		}catch(Exception e) {
			e.getStackTrace();
			return false;
		}
	}
	public void editarTelefone(int cpf, int tel) {
		String sql="update tel_socio set Telefone=? where Cpf_Socio=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setInt(1, tel);
			stmt.setInt(2, cpf);
			stmt.execute();
		}catch(Exception e) {
			e.getStackTrace();
		}
	}
	public List<telefone> getTelefone(int cpf) {
		String sql="select s.*, t.Telefone from sócio s inner join tel_socio t on s.CPF=t.Cpf_Socio where s.CPF=?";
		try {
			PreparedStatement stmt=this.conn.prepareStatement(sql);
			stmt.setInt(1, cpf);
			List<telefone> lista=new ArrayList<>();
			ResultSet rs=stmt.executeQuery();
			while(rs.next()) {
				SimpleDateFormat dateFormat=new SimpleDateFormat("dd/MM/yyyy");
				String date=dateFormat.format(rs.getDate(3));
				telefone tel=new telefone(rs.getInt(1),rs.getInt(2), date, rs.getString(4), rs.getString(5), rs.getString(6), rs.getInt(7));
				lista.add(tel);
			}
			return lista;
			
		}catch(Exception e) {
			e.getStackTrace();
			return null;
		}
	}
	public boolean verificar(int cpf) {
		List<socio> lista=lista();
		for(socio s:lista) {
			if(s.getCpf()==cpf) {
				return true;
			}
		}
		return false;
	}
	
	public boolean verificarTelefone(int tel) {
		List<telefone> tele=listarTelefone();
		for(telefone t: tele) {
			if(t.getTelefone()==tel);
			return true;
		}
		return false;
	}
	
	
}
