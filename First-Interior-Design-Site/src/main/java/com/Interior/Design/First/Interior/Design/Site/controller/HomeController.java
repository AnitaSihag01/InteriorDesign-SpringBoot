package com.Interior.Design.First.Interior.Design.Site.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.Interior.Design.First.Interior.Design.Site.entity.Contact;
import com.Interior.Design.First.Interior.Design.Site.repository.ContactRepository;


@Controller
public class HomeController {
	
	 @Autowired
	    private ContactRepository repo;

	
	@GetMapping("/")
		public String gotoHome() {
		return "home";
	}
	
	@GetMapping("/services")
	public String gotoServices(){
		return"services";
	}
	
	@GetMapping("/showcase")
	public String gotoShowcase(){
		return"showcase";
	}
	@GetMapping("/designers")
	public String gotoDesigners(){
		return"designers";
	}
	@GetMapping("/packages")
	public String gotoPackages(){
		return"packages";
	}
	
	 @GetMapping("/contact")
	    public String gotoContact() {
	        return "contactUs";
	    }
	  // Save Contact Form Data
	 @PostMapping("/saveContact")
	 public String saveContact(@ModelAttribute Contact contact,
	                           RedirectAttributes redirectAttributes) {

	     try {
	         repo.save(contact);

	         redirectAttributes.addFlashAttribute("success",
	                 "Message sent successfully!");

	     } catch (Exception e) {

	         e.printStackTrace(); // 👈 IMPORTANT for debugging

	         redirectAttributes.addFlashAttribute("error",
	                 "Email already exists or something went wrong.");
	     }

	     return "redirect:/#contact";
	 }

}
