package com.in28minutes.springboot.myfirstwebapp.login;

import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

	private AuthenticationService authenticationService;
	/// here we are using the cpntsructor injection instead of sticking it to a
	/// instance

	public LoginController(AuthenticationService authenticationService) {
		super();
		this.authenticationService = authenticationService;
	}

	@RequestMapping(value = "login", method = RequestMethod.GET)
	public String Gotologinpage() {

		return "login";
	}
	////////

	@RequestMapping(value = "login", method = RequestMethod.POST)
	public String Gotowelcomepage(@RequestParam String name, @RequestParam String password, ModelMap map) {
		if (authenticationService.authenticate(password, name)) {
			map.addAttribute("name", name);
			map.addAttribute("password", password);
			return "welcome";
		}
		map.addAttribute("errormessage", "Please try Again");

		return "login";
	}
}