package com.spring.web.SpringWebApp.controller;


import org.springframework.web.bind.annotation.RequestMapping;
// import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

//import org.springframework.stereotype.Controller;
// this will only return the static view and other index file name not json or any other thing
//@Controller

//this will return JSON/text like data usefull for RestApi 
@RestController
public class HomeController {
	// whenever you want to map the class by controller and you want a specific function to sent     the raw data like JSON/text than you can map that using RequestBody.
	//@RequestBody
	@RequestMapping("/")
	public String greet() {
		return "Hii Welocem vedant in the amazing world of spring and spring boot";
	}

}
