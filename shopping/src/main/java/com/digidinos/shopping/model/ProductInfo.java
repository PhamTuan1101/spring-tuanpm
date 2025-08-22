package com.digidinos.shopping.model;

public class ProductInfo {
	private int id;
	private String code;
	private String image;
	private Double price;
	private String name;

	public ProductInfo(int id, String code, String image, Double price, String name) {
		this.id = id;
		this.code = code;
		this.image = image;
		this.price = price;
		this.name = name;
	}
	
	public ProductInfo(String code, String image, Double price, String name) {
	    this.code = code;
	    this.image = image;
	    this.price = price;
	    this.name = name;
	}


	public String getCode() {
		return code;
	}

	public String getImage() {
		return image;
	}

	public Double getPrice() {
		return price;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}
