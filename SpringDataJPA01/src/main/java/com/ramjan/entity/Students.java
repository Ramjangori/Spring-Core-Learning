package com.ramjan.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Students {
	@Id
	@Column
	private int sid;
	@Column
	private String name;
	@Column
	private String course;
	@Column
	private String  address;

}
