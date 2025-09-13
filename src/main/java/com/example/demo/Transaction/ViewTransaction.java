package com.example.demo.Transaction;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="viewtransaction")
public class ViewTransaction {

	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id;
	
	@Column(name="Customer_Id")
	private long cid;
	
	@Column(name="Amount")
	private double amount;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public long getCid() {
		return cid;
	}

	public void setCid(long cid) {
		this.cid = cid;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	@Override
	public String toString() {
		return "ViewTransaction [id=" + id + ", cid=" + cid + ", amount=" + amount + "]";
	}

	public ViewTransaction(long id, long cid, double amount) {
		super();
		this.id = id;
		this.cid = cid;
		this.amount = amount;
	}

	public ViewTransaction() {
		super();
	}
	
	
	
	
}
