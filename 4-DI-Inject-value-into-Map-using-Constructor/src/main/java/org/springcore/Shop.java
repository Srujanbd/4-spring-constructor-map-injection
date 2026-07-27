package org.springcore;
import java.util.Map;


public class Shop {
	String name;
	String location;
	Map<Integer,String>product;
	
	public Shop() {
		
	}
	public Shop(String name, String location, Map<Integer, String> product) {
		super();
		this.name = name;
		this.location = location;
		this.product = product;
	}
	@Override
	public String toString() {
		return "Shop [name=" + name + ", location=" + location + ", product=" + product + "]";
	}
	

}
