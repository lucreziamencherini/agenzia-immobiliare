package it.exolab.spring.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import it.exolab.ejb.AnnuncioEJBLocal;
import it.exolab.ejb.ClienteEJBLocal;
import it.exolab.exception.BusinessException;
import it.exolab.model.Annuncio;
import it.exolab.model.Utente;

@Controller
@RequestMapping(value = "cliente")
public class ClienteController {

	@Autowired
	private ClienteEJBLocal clienteEJB;

	@Autowired
	private AnnuncioEJBLocal annuncioEJB;

	@RequestMapping(value = "home", method = RequestMethod.GET)
	public String home() {
		return "home/cliente";
	}

	@RequestMapping(value = "updatePassword", method = RequestMethod.GET)
	public String updatePassword() {
		return "updatePasswordForm";
	}

	@RequestMapping(value = "updatePassword", method = RequestMethod.POST)
	public String updatePassword(Long id, String password, Model model) {

		try {
			Utente u = new Utente();
			u.setId(id);
			u.setPassword(password);

			clienteEJB.updatePassword(u);
			return "redirect:home";

		} catch (BusinessException e) {
			model.addAttribute("errore", e.getMessage());

			return "updatePasswordForm";

		} catch (Exception e) {
			model.addAttribute("errore", "Si è verificato un errore imprevisto. Riprova più tardi.");
			return "updatePasswordForm";
		}
	}

	@RequestMapping(value = "listaAnnunciCliente", method = RequestMethod.GET)
	public String listaAnnunciCliente(HttpSession session, Model model) {

		Utente utente = (Utente) session.getAttribute("utente");

		if (utente == null) {
			return "redirect:/login/enter";
		}
		
		try {
			List<Annuncio> lista = annuncioEJB.findByUtenteId(utente.getId());
			session.setAttribute("listaAnnunci", lista);
			return "listaAnnunciCliente";

		} catch (BusinessException e) {
			model.addAttribute("errore", e.getMessage());
			return "home/cliente";
			
		} catch (Exception e) {
			model.addAttribute("errore", "Errore di connessione al database. Riprova più tardi.");
			return "home/cliente";
		}
	}

}
