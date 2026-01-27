package com.missionmanager.System.model;

public enum Status {

	VALIDATION_UTILISATEUR(1,"VALIDATION UTILISATEUR"),
	VALIDATION_UR(2,"VALIDATION UR"),
	VALIDATION_CT(3,"VALIDATION CT"),
	VALIDATION_CF(4,"VALIDATION CF"),
	VALIDATION_DCAMG(5, "VALIDATION DCAMG"),
	VALIDATION_DCGA(6,"VALIDATION DCGA"),
	VALIDATION_DGA(7,"VALIDATION DGA"),
	VALIDATION_DG(8,"VALIDATION DG"),
	VALIDATION_DFC(9,"VALIDATION DFC"),
	VALIDATION_DRH(10,"VALIDATION DRH"),
	ANNULEE(11,"ANNULEE"),
	UNKNOWN(12,"UNKNOWN");
	
	private java.lang.String name;

    private int id;

	private Status(int id,String name) {
		this.name = name;
		this.id = id;
	}
    
    
	public static String getById(int id) {
	    for(Status e : values()) {
	        if(e.id==id) return e.name();
	    }
	    return UNKNOWN.name();
	}
}
