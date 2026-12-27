package lib.persistence.entities;

import java.util.ArrayList;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

@Table(name = "web_service")
@Entity
public class WebService {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	@Column
	private String name;
	
	@Transient
	private ArrayList<String> unsecuredPaths;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public ArrayList<String> getUnsecuredPaths() {
		return unsecuredPaths;
	}

	public void setUnsecuredPaths(ArrayList<String> unsecuredPaths) {
		this.unsecuredPaths = unsecuredPaths;
	}
	
}
