package com.Ninza.HRM.PojoUtility;

import java.util.List;

public class StudentDetails {
	private String name;
	private int phone;
	private List<Education> education;
	private List<String> hobbies;
	private Address address;

	public StudentDetails(String name, int phone, List<Education> education, List<String> hobbies, Address address) {
		this.name = name;
		this.phone = phone;
		this.education = education;
		this.hobbies = hobbies;
		this.address = address;
	}
	
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getPhone() {
		return phone;
	}

	public void setPhone(int phone) {
		this.phone = phone;
	}

	public List<Education> getEducation() {
		return education;
	}

	public void setEducation(List<Education> education) {
		this.education = education;
	}

	public List<String> getHobbies() {
		return hobbies;
	}

	public void setHobbies(List<String> hobbies) {
		this.hobbies = hobbies;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}


	public static class Education {
		private String type;
		private String result;

		public Education(String type, String result) {
			this.type = type;
			this.result = result;
		}

		public String getType() {
			return type;
		}

		public void setType(String type) {
			this.type = type;
		}

		public String getResult() {
			return result;
		}

		public void setResult(String result) {
			this.result = result;
		}
		
	}
	

	public static class Address {
		private String city;
		private int pincode;
		private String area;

		public Address(String city, int pincode, String area) {
			this.city = city;
			this.pincode = pincode;
			this.area = area;
		}

		public String getCity() {
			return city;
		}

		public void setCity(String city) {
			this.city = city;
		}

		public int getPincode() {
			return pincode;
		}

		public void setPincode(int pincode) {
			this.pincode = pincode;
		}

		public String getArea() {
			return area;
		}

		public void setArea(String area) {
			this.area = area;
		}
		
	}

}
