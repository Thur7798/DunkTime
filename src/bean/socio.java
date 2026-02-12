package bean;

public class socio {
	int cpf;
	int salario;
	String data;
	String nacionalidade;
	String nome;
	String time;
	
	public socio(int cpf, int salario, String data, String nacionalidade, String nome, String time) {
		super();
		this.cpf = cpf;
		this.salario = salario;
		this.data = data;
		this.nacionalidade = nacionalidade;
		this.nome = nome;
		this.time = time;
	}
	public int getCpf() {
		return cpf;
	}
	public void setCpf(int cpf) {
		this.cpf = cpf;
	}
	public int getSalario() {
		return salario;
	}
	public void setSalario(int salario) {
		this.salario = salario;
	}
	public String getData() {
		return data;
	}
	public void setData(String data) {
		this.data = data;
	}
	public String getNacionalidade() {
		return nacionalidade;
	}
	public void setNacionalidade(String nacionalidade) {
		this.nacionalidade = nacionalidade;
	}
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public String getTime() {
		return time;
	}
	public void setTime(String time) {
		this.time = time;
	}
	
}
