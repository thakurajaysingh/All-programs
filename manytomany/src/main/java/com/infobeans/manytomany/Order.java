package com.infobeans.manytomany;

import java.time.LocalDate;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name="orders")
public class Order {

	@Id
	private int id;
	
	
	private LocalDate purchaseDate;
	
	@ManyToMany(cascade = CascadeType.ALL)
//	@JoinTable(name="product_order",joinColumns = {@JoinColumn(name="order_id")},inverseJoinColumns = {@JoinColumn(name="product_id")})
	private Set<Product> products=new HashSet();

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public LocalDate getPurchaseDate() {
		return purchaseDate;
	}

	public void setPurchaseDate(LocalDate purchaseDate) {
		this.purchaseDate = purchaseDate;
	}

	public Set<Product> getProducts() {
		return products;
	}

	public void setProducts(Set<Product> products) {
		this.products = products;
	}

	public Order() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Order(int id, LocalDate purchaseDate, Set<Product> products) {
		super();
		this.id = id;
		this.purchaseDate = purchaseDate;
		this.products = products;
	}

	@Override
	public String toString() {
		return "Order [id=" + id + ", purchaseDate=" + purchaseDate + ", products=" + products + "]";
	}

	
	
	
	
}
