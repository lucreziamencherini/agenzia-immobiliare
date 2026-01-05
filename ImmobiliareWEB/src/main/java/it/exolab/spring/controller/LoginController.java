package it.exolab.spring.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import it.exolab.ejb.LoginEJBLocal;
import it.exolab.exception.BusinessException;
import it.exolab.model.Utente;

@Controller
@RequestMapping(value = "login")
public class LoginController {

	@Autowired
	private LoginEJBLocal loginEJB;

	@RequestMapping(value = "enter", method = RequestMethod.GET)
	public String login() {
		return "/login";
	}


	 @RequestMapping(value = "enter", method = RequestMethod.POST)
	    public String login(Utente utente, Model model, HttpSession session) {
	        try {
	            utente = loginEJB.find(utente);
	            session.setAttribute("utente", utente);
	            
	            String ruolo = loginEJB.homePerRuolo(utente);
	            
	            if (ruolo == null) {
	                return "redirect:/login";
	            }
	            
	            return "redirect:/" + ruolo + "/home";
	            
	        } catch (BusinessException e) {
	            model.addAttribute("errore", e.getMessage());
	            return "/login";
	            
	        } catch (Exception e) {
	            model.addAttribute("errore", "Si è verificato un errore. Riprova più tardi.");
	            return "/login";
	        }
	    }
	}

