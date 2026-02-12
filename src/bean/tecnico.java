package bean;

public class tecnico extends socio {
	int credencial;

	public tecnico(int cpf, int salario, String data, String nacionalidade, String nome, String time, int credencial) {
		super(cpf, salario, data, nacionalidade, nome, time);
		this.credencial = credencial;
	}

	public int getCredencial() {
		return credencial;
	}

	public void setCredencial(int credencial) {
		this.credencial = credencial;
	}
	
	

}
