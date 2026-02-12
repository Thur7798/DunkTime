package bean;

public class telefone extends socio {
	int telefone;
	
	public telefone(int cpf, int salario, String data, String nacionalidade, String nome, String time,
			int telefone) {
		super(cpf, salario, data, nacionalidade, nome, time);
		this.telefone = telefone;
	}
	public int getCpf() {
		return cpf;
	}
	public void setCpf(int cpf) {
		this.cpf = cpf;
	}
	public int getTelefone() {
		return telefone;
	}
	public void setTelefone(int telefone) {
		this.telefone = telefone;
	}
	

}
