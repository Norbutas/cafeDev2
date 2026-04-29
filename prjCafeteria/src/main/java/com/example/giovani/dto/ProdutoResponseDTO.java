package com.example.giovani.dto;

public class ProdutoResponseDTO {
	
	Long id;
	String nome;
	Double preco;
	
	public ProdutoResponseDTO() {
		
	}
	
	public ProdutoResponseDTO(Long id, String nome, Double preco) {
		super();
		this.id = id;
		this.nome = nome;
		this.preco = preco;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public Double getPreco() {
		return preco;
	}

	public void setPreco(Double preco) {
		this.preco = preco;
	}

}
