package it.exolab.ejb;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;

import it.exolab.DAO.LoginDAO;
import it.exolab.exception.BusinessException;
import it.exolab.model.Utente;


@Stateless
@LocalBean
public class LoginEJB implements LoginEJBLocal {

	private LoginDAO dao = new LoginDAO();

	public LoginEJB() {

	}

	@Override
	public Utente find(Utente utente) throws BusinessException {

		if (utente.getEmail() == null || utente.getEmail().isEmpty()) {
			throw new BusinessException("L'email è obbligatoria");
		}

		if (utente.getPassword() == null || utente.getPassword().isEmpty()) {
			throw new BusinessException("La password è obbligatoria");
		}

		try {

			Utente utenteTrovato = dao.find(utente);

			if (utenteTrovato == null) {
				throw new BusinessException("Email o password errati");
			}

			return utenteTrovato;

		} catch (BusinessException e) {
			throw e;
			
		} catch (Exception e) {
			throw new BusinessException("Errore di connessione al database. Riprova più tardi.");
		}
	}


	@Override
	public String homePerRuolo(Utente utente) {
	    if (utente == null || utente.getRuolo_id() == null) {
	        return null;
	    }
	    if (utente.getRuolo_id() == 1) return "amministratore";
	    if (utente.getRuolo_id() == 2) return "cliente";
	    if (utente.getRuolo_id() == 3) return "utente";
	    return null;
	}

}
