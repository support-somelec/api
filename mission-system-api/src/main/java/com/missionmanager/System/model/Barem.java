package com.missionmanager.System.model;

public enum Barem {
	CHEFDEPARTEMENT(1, 500),
	DIRECTEUR(2,600),
	Autre(3,400);
	
	int id;
	int rate ;

	private Barem(int id,int rate) {
		this.id=id;
		this.rate = rate;
	}
	

}
