package com.missionmanager.System.dto;

import lombok.Data;

@Data

public class AuthResponse {

    private String accessToken;

	public AuthResponse(String accessToken) {
		super();
		this.accessToken = accessToken;
	}

	public String getAccessToken() {
		return accessToken;
	}

	public void setAccessToken(String accessToken) {
		this.accessToken = accessToken;
	}
    
}
