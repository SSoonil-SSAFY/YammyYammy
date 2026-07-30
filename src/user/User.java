package user;

import java.util.Arrays;

public class User {
	private String name;
	private String Id;
	private int password;
	private int height;
	private int weight;
	private String [] disease;
	
	public User() {
		
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getId() {
		return Id;
	}
	public void setId(String id) {
		Id = id;
	}
	public int getPassword() {
		return password;
	}
	public void setPassword(int password) {
		this.password = password;
	}
	public int getHeight() {
		return height;
	}
	public void setHeight(int height) {
		this.height = height;
	}
	public int getWeight() {
		return weight;
	}
	public void setWeight(int weight) {
		this.weight = weight;
	}
	public String[] getDisease() {
		return disease;
	}
	public void setDisease(String[] disease) {
		this.disease = disease;
	}
	@Override
	public String toString() {
		return "User [name=" + name + ", Id=" + Id + ", password=" + password + ", height=" + height + ", weight="
				+ weight + ", disease=" + Arrays.toString(disease) + "]";
	}
	
	
	
}
