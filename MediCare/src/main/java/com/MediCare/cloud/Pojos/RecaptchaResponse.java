package com.MediCare.cloud.Pojos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;

@Data
public class RecaptchaResponse {
	private boolean success;

	@JsonProperty("challenge_ts")
	private String challengeTs;

	private String hostname;

	@JsonProperty("error-codes")
	private List<String> errorCodes;
}
