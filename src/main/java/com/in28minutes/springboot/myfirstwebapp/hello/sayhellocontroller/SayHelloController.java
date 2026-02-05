package com.in28minutes.springboot.myfirstwebapp.hello.sayhellocontroller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller///controllers are something that handles web request
public class SayHelloController {
	
	///"say-hello" ->"Hello! What are you learning today?"
	
	///say-hello
	@RequestMapping("say-hello")
	@ResponseBody///its is used to return string string as it is
	public String sayHello() {
		return "Hello! What are you learning today?";
	}
	
	
	@RequestMapping("say-hello-html")
	@ResponseBody///its is used to return string string as it is
	public String sayHellohtml() {
		
		StringBuffer sb = new StringBuffer();
		sb.append("<html>");
		sb.append("<head>");
		sb.append("<title>My first Html page</title>");
		sb.append("</head>");
		sb.append("<body>");
		sb.append("<p>welcome to my frst web page changed</p>");
		sb.append("</body>");
		sb.append("</html>");
		
		
		return sb.toString();
	}
	
	
	@RequestMapping("say-hello-thymeleaf")
	public String sayHellojsp() {
		return "sayhello";
	}
	

}