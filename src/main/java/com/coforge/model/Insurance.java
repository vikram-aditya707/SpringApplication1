package com.coforge.model;

import jakarta.annotation.PostConstruct;

public class Insurance {
	private int insuranceid;
	private String insuranceName;
	
@PostConstruct
public void init() {
	this.insuranceid=8777887;
	this.insuranceName="healthcare insurance";
	
}

public int getInsuranceid() {
	return insuranceid;
}

public void setInsuranceid(int insuranceid) {
	this.insuranceid = insuranceid;
}

public String getInsuranceName() {
	return insuranceName;
}

public void setInsuranceName(String insuranceName) {
	this.insuranceName = insuranceName;
}


	

}
