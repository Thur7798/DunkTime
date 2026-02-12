package bean;

import java.sql.Date;

public class jogo {
	String franquiaCasa;
	String franquiaVisitante;
	int codEstadio;
	String dataJogo;
	String hora;
	public jogo(String franquiaCasa, String franquiaVisitante, int codEstadio, String dataJogo, String hora) {
		this.franquiaCasa = franquiaCasa;
		this.franquiaVisitante = franquiaVisitante;
		this.codEstadio = codEstadio;
		this.dataJogo = dataJogo;
		this.hora = hora;
	}
	public String getFranquiaCasa() {
		return franquiaCasa;
	}
	public void setFranquiaCasa(String franquiaCasa) {
		this.franquiaCasa = franquiaCasa;
	}
	public String getFranquiaVisitante() {
		return franquiaVisitante;
	}
	public void setFranquiaVisitante(String franquiaVisitante) {
		this.franquiaVisitante = franquiaVisitante;
	}
	public int getCodEstadio() {
		return codEstadio;
	}
	public void setCodEstadio(int codEstadio) {
		this.codEstadio = codEstadio;
	}
	
	public String getDataJogo() {
		return dataJogo;
	}
	public void setDataJogo(String dataJogo) {
		this.dataJogo = dataJogo;
	}
	public String getHora() {
		return hora;
	}
	public void setHora(String hora) {
		this.hora = hora;
	}
	
}
