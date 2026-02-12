package bean;

public class jogador extends socio {
	int fg;
	int ppg;
	int apg;
	int rpg;
	int topg;
	int stlpg;
	int blkpg;
	String posicao;
	
	
	public jogador(int cpf, int salario, String data, String nacionalidade, String nome, String time, int fg, int ppg,
			int apg, int rpg, int topg, int stlpg, int blkpg, String posicao) {
		super(cpf, salario, data, nacionalidade, nome, time);
		this.fg = fg;
		this.ppg = ppg;
		this.apg = apg;
		this.rpg = rpg;
		this.topg = topg;
		this.stlpg = stlpg;
		this.blkpg = blkpg;
		this.posicao = posicao;
	}
	public int getFg() {
		return fg;
	}
	public void setFg(int fg) {
		this.fg = fg;
	}
	public int getPpg() {
		return ppg;
	}
	public void setPpg(int ppg) {
		this.ppg = ppg;
	}
	public int getApg() {
		return apg;
	}
	public void setApg(int apg) {
		this.apg = apg;
	}
	public int getRpg() {
		return rpg;
	}
	public void setRpg(int rpg) {
		this.rpg = rpg;
	}
	public int getTopg() {
		return topg;
	}
	public void setTopg(int topg) {
		this.topg = topg;
	}
	public int getStlpg() {
		return stlpg;
	}
	public void setStlpg(int stlpg) {
		this.stlpg = stlpg;
	}
	public int getBlkpg() {
		return blkpg;
	}
	public void setBlkpg(int blkpg) {
		this.blkpg = blkpg;
	}
	public String getPosicao() {
		return posicao;
	}
	public void setPosicao(String posicao) {
		this.posicao = posicao;
	}
	
	
	
}
