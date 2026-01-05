package it.exolab.spring.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import it.exolab.ejb.AnnuncioEJBLocal;
import it.exolab.ejb.CittaEJBLocal;
import it.exolab.ejb.TipologiaAnnuncioLocal;
import it.exolab.ejb.TipologiaImmobileLocal;
import it.exolab.ejb.UtenteEJBLocal;
import it.exolab.exception.BusinessException;
import it.exolab.model.Annuncio;
import it.exolab.model.Citta;
import it.exolab.model.FiltroAnnuncio;
import it.exolab.model.TipologiaAnnuncio;
import it.exolab.model.TipologiaImmobile;
import it.exolab.model.Utente;

@Controller
@RequestMapping(value = "utente")
public class UtenteController {

	@Autowired
	private UtenteEJBLocal utenteEJB;

	@Autowired
	private AnnuncioEJBLocal annuncioEJB;

	@Autowired
	private TipologiaAnnuncioLocal tipologiaAnnuncioEJB;

	@Autowired
	private TipologiaImmobileLocal tipologiaImmobileEJB;

	@Autowired
	private CittaEJBLocal cittaEJB;

	@RequestMapping(value = "home", method = RequestMethod.GET)
	public String home() {
		return "home/utente";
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

			utenteEJB.updatePassword(u);
			return "redirect:home";

		} catch (BusinessException e) {
			model.addAttribute("errore", e.getMessage());
			return "updatePasswordForm";

		} catch (Exception e) {
			model.addAttribute("errore", "Si è verificato un errore imprevisto. Riprova più tardi.");
			return "updatePasswordForm";
		}
	}

	@RequestMapping(value = "ricercaAnnunci", method = RequestMethod.GET)
	public String ricercaAnnunciForm(HttpSession session, Model model) {
		try {

			List<Citta> listaCitta = cittaEJB.findAll();
			List<TipologiaImmobile> listaTipologiaImmobile = tipologiaImmobileEJB.findAll();
			List<TipologiaAnnuncio> listaTipologiaAnnuncio = tipologiaAnnuncioEJB.findAll();

			session.setAttribute("listaCitta", listaCitta);
			session.setAttribute("listaTipologiaImmobile", listaTipologiaImmobile);
			session.setAttribute("listaTipologiaAnnuncio", listaTipologiaAnnuncio);

			return "ricercaAnnunci";
		} catch (BusinessException e) {
			model.addAttribute("errore", e.getMessage());
			return "home/utente";

		} catch (Exception e) {
			model.addAttribute("errore", "Errore di connessione al database. Riprova più tardi.");
			return "home/utente";
		}
	}

	@RequestMapping(value = "ricercaAnnunci", method = RequestMethod.POST)
	public String ricercaAnnunci(FiltroAnnuncio filtro, HttpSession session, Model model) {

		try {

			List<Annuncio> risultati = annuncioEJB.findByFiltri(filtro);
			session.setAttribute("risultatiRicerca", risultati);

			List<Citta> listaCitta = cittaEJB.findAll();
			List<TipologiaImmobile> listaTipologiaImmobile = tipologiaImmobileEJB.findAll();
			List<TipologiaAnnuncio> listaTipologiaAnnuncio = tipologiaAnnuncioEJB.findAll();

			session.setAttribute("listaCitta", listaCitta);
			session.setAttribute("listaTipologiaImmobile", listaTipologiaImmobile);
			session.setAttribute("listaTipologiaAnnuncio", listaTipologiaAnnuncio);

			return "risultatiRicerca";

		} catch (BusinessException e) {

			model.addAttribute("errore", e.getMessage());

			try {

				session.setAttribute("listaCitta", cittaEJB.findAll());
				session.setAttribute("listaTipologiaImmobile", tipologiaImmobileEJB.findAll());
				session.setAttribute("listaTipologiaAnnuncio", tipologiaAnnuncioEJB.findAll());

			} catch (Exception ex) {

			}

			return "ricercaAnnunci";

		} catch (Exception e) {
			model.addAttribute("errore", "Errore di connessione al database. Riprova più tardi.");
			return "ricercaAnnunci";
		}
	}

	@RequestMapping(value = "dettaglioAnnuncio", method = RequestMethod.GET)
	public String dettaglioAnnuncio(@RequestParam("id") Long id, HttpSession session, Model model) {

		try {
			annuncioEJB.incrementaVisua(id);

			Annuncio annuncio = annuncioEJB.findById(id);
			session.setAttribute("annuncioDettaglio", annuncio);

			return "dettaglioAnnuncioUtente";
		} catch (BusinessException e) {
			model.addAttribute("errore", e.getMessage());

			try {
				List<Citta> listaCitta = cittaEJB.findAll();
				List<TipologiaImmobile> listaTipologiaImmobile = tipologiaImmobileEJB.findAll();
				List<TipologiaAnnuncio> listaTipologiaAnnuncio = tipologiaAnnuncioEJB.findAll();

				session.setAttribute("listaCitta", listaCitta);
				session.setAttribute("listaTipologiaImmobile", listaTipologiaImmobile);
				session.setAttribute("listaTipologiaAnnuncio", listaTipologiaAnnuncio);
			} catch (Exception ex) {

			}
			return "ricercaAnnunci";

		} catch (Exception e) {
			model.addAttribute("errore", "Errore di connessione al database. Riprova più tardi.");
			return "ricercaAnnunci";
		}
	}
}
