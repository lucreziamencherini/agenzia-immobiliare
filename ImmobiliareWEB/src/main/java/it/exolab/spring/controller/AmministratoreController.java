package it.exolab.spring.controller;

import java.util.List;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;

import it.exolab.ejb.AmministratoreEJBLocal;
import it.exolab.ejb.AnnuncioEJBLocal;
import it.exolab.ejb.CittaEJBLocal;
import it.exolab.ejb.TipologiaAnnuncioLocal;
import it.exolab.ejb.TipologiaImmobileLocal;
import it.exolab.exception.BusinessException;
import it.exolab.model.Annuncio;
import it.exolab.model.Utente;

@Controller
@RequestMapping(value = "amministratore")
public class AmministratoreController {

	@Autowired
	private AmministratoreEJBLocal amministratoreEJB;

	@Autowired
	private AnnuncioEJBLocal annuncioEJB;

	@Autowired
	private CittaEJBLocal cittaEJB;

	@Autowired
	private TipologiaImmobileLocal tipologiaImmobileEJB;

	@Autowired
	private TipologiaAnnuncioLocal tipologiaAnnuncioEJB;

	@RequestMapping(value = "home", method = RequestMethod.GET)
	public String home() {
		return "home/amministratore";

	}

	@RequestMapping(value = "insert", method = RequestMethod.GET)
	public String insert() {
		return "insertForm";
	}

	@RequestMapping(value = "insert", method = RequestMethod.POST)
	public String insert(Utente model, HttpSession session, Model view) {
		try {

			amministratoreEJB.insert(model);
			session.setAttribute("model", model);

			return "insert";

		} catch (Exception e) {
			view.addAttribute("errore", "Si è verificato un errore imprevisto. Riprova più tardi.");
			return "insertForm";
		}
	}

	@RequestMapping(value = "updateCliente", method = RequestMethod.GET)
	public String updateFormCliente(@RequestParam Long id, HttpSession session) {
		session.setAttribute("id", id);
		return "updateFormCliente";
	}

	@RequestMapping(value = "updateCliente", method = RequestMethod.POST)
	public String updateCliente(Utente utente, HttpSession session, Long id, Model view) {
		try {

			utente.setId(id);
			amministratoreEJB.updateCliente(utente);
			session.setAttribute("utente", utente);

			return "updateCliente";

		} catch (Exception e) {
			view.addAttribute("errore", "Si è verificato un errore imprevisto. Riprova più tardi.");
			session.setAttribute("id", id);
			return "updateFormCliente";
		}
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

			amministratoreEJB.updatePassword(u);

			return "redirect:home";

		} catch (Exception e) {
			model.addAttribute("errore", "Si è verificato un errore imprevisto. Riprova più tardi.");
			return "updatePasswordForm";
		}

	}

	@RequestMapping(value = "findAllClienti", method = RequestMethod.GET)
	public String findAllClienti(HttpSession session, Model model) {
		try {
			List<Utente> lista = amministratoreEJB.findAllClienti();
			session.setAttribute("lista", lista);
			return "findAllClienti";
		} catch (BusinessException e) {
			model.addAttribute("errore", e.getMessage());
			return "home/amministratore";
		} catch (Exception e) {
			model.addAttribute("errore", "Si è verificato un errore imprevisto. Riprova più tardi.");
			return "home/amministratore";
		}

	}

	@RequestMapping(value = "inserisciAnnuncio", method = RequestMethod.GET)
	public String inserisciAnnuncio(HttpSession session, Model model) {

		try {

			session.setAttribute("citta", cittaEJB.findAll());
			session.setAttribute("tipologiaImmobile", tipologiaImmobileEJB.findAll());
			session.setAttribute("tipologiaAnnuncio", tipologiaAnnuncioEJB.findAll());
			session.setAttribute("clienti", amministratoreEJB.findAllClienti());

			return "inserisciAnnuncioForm";

		} catch (BusinessException e) {
			model.addAttribute("errore", e.getMessage());

			return "home/amministratore";

		} catch (Exception e) {
			model.addAttribute("errore", "Errore di connessione al database. Riprova più tardi.");
			return "home/amministratore";
		}
	}

	@RequestMapping(value = "inserisciAnnuncio", method = RequestMethod.POST)
	public String inserisciAnnuncio(Annuncio annuncio, HttpSession session, Model model) {
		try {
			annuncioEJB.insert(annuncio);
			return "annuncioInserito";

		} catch (BusinessException e) {
			model.addAttribute("errore", e.getMessage());
		} catch (Exception e) {
			model.addAttribute("errore", "Errore di connessione al database. Riprova più tardi.");
		}

		try {
			session.setAttribute("citta", cittaEJB.findAll());
			session.setAttribute("tipologiaImmobile", tipologiaImmobileEJB.findAll());
			session.setAttribute("tipologiaAnnuncio", tipologiaAnnuncioEJB.findAll());
			session.setAttribute("clienti", amministratoreEJB.findAllClienti());
		} catch (Exception e) {

		}

		return "inserisciAnnuncioForm";
	}

	@RequestMapping(value = "modificaAnnuncio", method = RequestMethod.GET)
	public String modificaAnnuncioForm(@RequestParam Long id, HttpSession session, Model model) {

		try {
			Annuncio annuncio = annuncioEJB.findById(id);

			session.setAttribute("annuncio", annuncio);
			session.setAttribute("citta", cittaEJB.findAll());
			session.setAttribute("tipologiaImmobile", tipologiaImmobileEJB.findAll());
			session.setAttribute("tipologiaAnnuncio", tipologiaAnnuncioEJB.findAll());

			return "modificaAnnuncioForm";

		} catch (BusinessException e) {
			model.addAttribute("errore", e.getMessage());

			return "listaAnnunci";

		} catch (Exception e) {
			model.addAttribute("errore", "Errore di connessione al database. Riprova più tardi.");
			return "listaAnnunci";
		}
	}

	@RequestMapping(value = "modificaAnnuncio", method = RequestMethod.POST)
	public String modificaAnnuncio(Annuncio annuncio, Model model, HttpSession session) {

		try {
			annuncioEJB.update(annuncio);
			return "redirect:listaAnnunci";

		} catch (BusinessException e) {
			model.addAttribute("errore", e.getMessage());
			return "modificaAnnuncioForm";

		} catch (Exception e) {
			model.addAttribute("errore", "Errore di connessione al database. Riprova più tardi.");
			return "modificaAnnuncioForm";
		}
	}

	@RequestMapping(value = "listaAnnunci", method = RequestMethod.GET)
	public String listaAnnunci(HttpSession session, Model model) {
		try {
			List<Annuncio> lista = annuncioEJB.findAll();
			session.setAttribute("annunci", lista);
			return "listaAnnunci";
		} catch (BusinessException e) {
			model.addAttribute("errore", e.getMessage());
			return "home/amministratore";
		} catch (Exception e) {
			model.addAttribute("errore", "Errore di connessione al database. Riprova più tardi.");
			return "home/amministratore";
		}
	}

	@RequestMapping(value = "vendutoAffittato", method = RequestMethod.POST)
	public String vendutoAffittato(@RequestParam("id") Long id, HttpSession session, Model model) {

		try {
			annuncioEJB.vendutoAffittato(id);
			return "redirect:listaAnnunci";

		} catch (BusinessException e) {
			model.addAttribute("errore", e.getMessage());
			return "redirect:listaAnnunci";

		} catch (Exception e) {
			model.addAttribute("errore", "Errore di connessione al database. Riprova più tardi.");
			return "redirect:listaAnnunci";
		}
	}

	@RequestMapping(value = "eliminaAnnuncio", method = RequestMethod.POST)
	public String eliminaAnnuncio(@RequestParam Long id, Model model, HttpSession session) {
		try {
			annuncioEJB.delete(id);
			return "redirect:listaAnnunci";

		} catch (BusinessException e) {
			model.addAttribute("errore", e.getMessage());
			try {
				List<Annuncio> lista = annuncioEJB.findAll();
				session.setAttribute("annunci", lista);
			} catch (BusinessException ex) {

			}
			return "listaAnnunci";

		} catch (Exception e) {
			model.addAttribute("errore", "Errore di connessione al database. Riprova più tardi.");
			return "listaAnnunci";
		}
	}

	@RequestMapping(value = "dettaglioAnnuncio", method = RequestMethod.GET)
	public String dettaglioAnnuncio(HttpSession session, Long id, Model model) {
		try {
			Annuncio annuncio = annuncioEJB.findById(id);

			if (annuncio == null) {
				model.addAttribute("errore", "Annuncio non trovato");
				List<Annuncio> lista = annuncioEJB.findAll();
				session.setAttribute("annunci", lista);
				return "listaAnnunci";
			}

			session.setAttribute("annuncio", annuncio);

			Utente cliente = amministratoreEJB.findById(annuncio.getUtente_id());
			session.setAttribute("cliente", cliente);

			return "dettaglioAnnuncio";

		} catch (BusinessException e) {
			model.addAttribute("errore", e.getMessage());

			try {
				List<Annuncio> lista = annuncioEJB.findAll();
				session.setAttribute("annunci", lista);
			} catch (BusinessException ex) {

			}

			return "listaAnnunci";

		} catch (Exception e) {
			model.addAttribute("errore", "Errore di connessione al database. Riprova più tardi.");
			return "listaAnnunci";
		}
	}

}
