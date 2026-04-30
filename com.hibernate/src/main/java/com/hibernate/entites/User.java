package com.hibernate.entites;





@Entity
@Table
public class User {
 @Id
 @Column
  private long id;
 @Column
  private String name;
 @Column
  private String gender;
 @Column
  private String city;
  public long getId() {
	return id;
  }
  public void setId(long id) {
	this.id = id;
  }
  public String getName() {
	return name;
  }
  public void setName(String name) {
	this.name = name;
  }
  public String getGender() {
	return gender;
  }
  public void setGender(String gender) {
	this.gender = gender;
  }
  public String getCity() {
	return city;
  }
  public void setCity(String city) {
	this.city = city;
  }
  
  
}

