package bean;

public class time {
	String franquia;
	String conferencia;
	String divisao;
	int mediaIdade;
	
	public time(String franquia, String conferencia, String divisao, int mediaIdade) {
		this.conferencia=conferencia;
		this.franquia=franquia;
		this.divisao=divisao;
		this.mediaIdade=mediaIdade;
	}
	public String getFranquia() {
		return franquia;
	}
	public void setFranquia(String franquia) {
		this.franquia = franquia;
	}
	public String getConferencia() {
		return conferencia;
	}
	public void setConferencia(String conferencia) {
		this.conferencia = conferencia;
	}
	public String getDivisao() {
		return divisao;
	}
	public void setDivisao(String divisao) {
		this.divisao = divisao;
	}
	public int getMediaIdade() {
		return mediaIdade;
	}
	public void setMediaIdade(int mediaIdade) {
		this.mediaIdade = mediaIdade;
	}
	
}
