package com.cjc.app.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.IdClass;

import org.hibernate.annotations.DynamicUpdate;

@Entity
@DynamicUpdate
public class Employee {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "EMPLOYEE_ID")
	private int eid;

	@Column(name = "EMPLOYEE_FIRST_NAME")
	private String firstName;

	@Column(name = "EMPLOYEE_LAST_NAME")
	private String lastName;

	@Column(name = "EMPLOYEE_ADDRESS")
	private String address;

	@Column(name = "EMPLOYEE_DESIGNATION")
	private String designation;

	@Column(name = "EMPLOYEE_AGE")
	private int age;

	@Column(name = "EMPLOYEE_SALARY")
	private double salary;

	@Column(name = "EMPLOYEE_GENDER")
	private String gender;

	public Employee() {
		// TODO Auto-generated constructor stub
	}

	public Employee(String firstName, String lastName, String address, String designation, int age, double salary,
			String gender) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.address = address;
		this.designation = designation;
		this.age = age;
		this.salary = salary;
		this.gender = gender;
	}

	public int getEid() {
		return eid;
	}

	public void setEid(int eid) {
		this.eid = eid;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getDesignation() {
		return designation;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", firstName=" + firstName + ", lastName=" + lastName + ", address=" + address
				+ ", designation=" + designation + ", age=" + age + ", salary=" + salary + ", gender=" + gender + "]";
	}

}
