package it.exolab.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;


import it.exolab.ejb.UtenteEJBLocal;
import it.exolab.exception.BusinessException;
import it.exolab.model.Utente;

@Controller
public class RegistrazioneController {
	
	@Autowired
    private UtenteEJBLocal utenteEJB;
	
	
	@RequestMapping(value = "/registrazione", method = RequestMethod.GET)
	public String registrazioneForm() {
	    return "registrazione";  
	}


	@RequestMapping(value = "/registrazione", method = RequestMethod.POST)
	public String registrazione(Utente utente, Model model) {
		
		try {
			
			utenteEJB.insert(utente);
			return "redirect:/login/enter"; 
			
		} catch (Exception e) {
            model.addAttribute("errore", "Si è verificato un errore imprevisto. Riprova più tardi.");
            return "registrazione";
        }
		
	    
	    
	  
	}

}
