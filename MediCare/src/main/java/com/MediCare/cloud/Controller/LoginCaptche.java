package com.MediCare.cloud.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.MediCare.cloud.DTO.CaptcheRequest;
import com.MediCare.cloud.Pojos.RecaptchaResponse;
import com.MediCare.cloud.service.CaptcheService;

@RestController
@RequestMapping("/Auth")
public class LoginCaptche {

	@Autowired
	private CaptcheService captchaService;

	@PostMapping("/verifyCapche")
	public RecaptchaResponse verifyCaptcha(@RequestBody CaptcheRequest request) {

		return captchaService.verifyCaptcha(request.getToken());
	}

}
