package entity;

import java.io.Serializable;
import java.util.Objects;

public class Fornecedor implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Integer codigo;
	private String cnpj;
	private String razaoSocial;
	private Boolean ativa;
	private double faturamento;
	
	
	public Fornecedor(String cnpj, String razaoSocial) {
		super();
		this.cnpj = cnpj;
		this.razaoSocial = razaoSocial;
	}
	
	

	@Override
	public String toString() {
		return "Fornecedor [cnpj=" + cnpj + ", razaoSocial=" + razaoSocial + "]";
	}


	

	public Integer getCodigo() {
		return codigo;
	}



	public void setCodigo(Integer codigo) {
		this.codigo = codigo;
	}



	public String getCnpj() {
		return cnpj;
	}



	public void setCnpj(String cnpj) {
		this.cnpj = cnpj;
	}



	public String getRazaoSocial() {
		return razaoSocial;
	}



	public void setRazaoSocial(String razaoSocial) {
		this.razaoSocial = razaoSocial;
	}



	public Boolean getAtiva() {
		return ativa;
	}



	public void setAtiva(Boolean ativa) {
		this.ativa = ativa;
	}



	public double getFaturamento() {
		return faturamento;
	}



	public void setFaturamento(double faturamento) {
		this.faturamento = faturamento;
	}



	public static long getSerialversionuid() {
		return serialVersionUID;
	}



	@Override
	public int hashCode() {
		return Objects.hash(codigo);
	}



	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Fornecedor other = (Fornecedor) obj;
		return Objects.equals(codigo, other.codigo);
	}



	
	
	
	
}
