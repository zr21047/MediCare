package com.MediCare.cloud.service;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

import com.MediCare.cloud.Pojos.RecaptchaResponse;

@Service
public class CaptcheService {
	private static final String SECRET_KEY = "YOUR_SECRET_KEY";

	private static final String VERIFY_URL = "https://www.google.com/recaptcha/api/siteverify";

	public RecaptchaResponse verifyCaptcha(String token) {
		RestTemplate restTemplate = new RestTemplate();

		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

		MultiValueMap<String, String> body = new LinkedMultiValueMap();

		body.add("secret", SECRET_KEY);
		body.add("response", token);

		HttpEntity<MultiValueMap<String, String>> request = new HttpEntity<>(body, headers);

		ResponseEntity<RecaptchaResponse> response = restTemplate.postForEntity(VERIFY_URL, request,
				RecaptchaResponse.class);

		return response.getBody();
	}
}
