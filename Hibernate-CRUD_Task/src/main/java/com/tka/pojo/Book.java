package com.tka.pojo;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

import lombok.Data;

@Data
@Entity
public class Book {
	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
	@Column
    private int id;

@Column
private String Bookname;
@Column(name="Book_Auther")

private String author;

@Column(name="Book_Price")
private int price;

}
