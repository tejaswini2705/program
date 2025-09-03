package com.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="progm")
public class ProgramEntity {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	int id;
	int prgmNo;
	String prgmName;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getPrgmNo() {
		return prgmNo;
	}
	public void setPrgmNo(int prgmNo) {
		this.prgmNo = prgmNo;
	}
	public String getPrgmName() {
		return prgmName;
	}
	public void setPrgmName(String prgmName) {
		this.prgmName = prgmName;
	}
	

}
