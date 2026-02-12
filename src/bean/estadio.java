package bean;

import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class estadio {
	int codigo;
	int capacidade;
	int num;
	String logradouro;
	String bairro;
	String cidade;
	String estado;
	String pais;
	public estadio(int Codigo, int Capacidade, int Num, String Log, String Bairro, String Cidade, String Estado, String Pais) {
		this.codigo=Codigo;
		this.capacidade=Capacidade;
		this.num=Num;
		this.logradouro=Log;
		this.bairro=Bairro;
		this.cidade=Cidade;
		this.estado=Estado;
		this.pais=Pais;
		
	}
	public int getCodigo() {
		return codigo;
	}
	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}
	public int getCapacidade() {
		return capacidade;
	}
	public void setCapacidade(int capacidade) {
		this.capacidade = capacidade;
	}
	public int getNum() {
		return num;
	}
	public void setNum(int num) {
		this.num = num;
	}
	public String getLogradouro() {
		return logradouro;
	}
	public void setLogradouro(String logradouro) {
		this.logradouro = logradouro;
	}
	public String getBairro() {
		return bairro;
	}
	public void setBairro(String bairro) {
		this.bairro = bairro;
	}
	public String getCidade() {
		return cidade;
	}
	public void setCidade(String cidade) {
		this.cidade = cidade;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
	public String getPais() {
		return pais;
	}
	public void setPais(String pais) {
		this.pais = pais;
	}
	@Override
	public String toString() {
		return "estadio [codigo=" + codigo + ", capacidade=" + capacidade + ", num=" + num + ", logradouro="
				+ logradouro + ", bairro=" + bairro + ", cidade=" + cidade + ", estado=" + estado + ", pais=" + pais
				+ "]";
	}
	
}


