package it.exolab.spring.controller;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import it.exolab.ejb.RuoloEJBLocal;
import it.exolab.exception.BusinessException;
import it.exolab.model.Ruolo;

@Controller

public class RuoloController {

	@Autowired
	private RuoloEJBLocal ruoloEJB;

	@RequestMapping(value = "/ruoli", method = RequestMethod.GET)
	public String listaRuoli(Model model) {
		try {
			List<Ruolo> ruoli = ruoloEJB.findAll();
			model.addAttribute("ruoli", ruoli);
			return "listaRuoli";

		} catch (BusinessException e) {
			model.addAttribute("errore", e.getMessage());
			return "listaRuoli";

		} catch (Exception e) {
			model.addAttribute("errore", "Errore di connessione al database. Riprova più tardi.");
			return "listaRuoli";
		}
	}

}
