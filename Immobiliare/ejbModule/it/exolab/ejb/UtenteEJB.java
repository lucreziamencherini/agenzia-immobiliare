package it.exolab.ejb;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;

import it.exolab.DAO.UtenteDAO;
import it.exolab.exception.BusinessException;
import it.exolab.model.Utente;

@Stateless
@LocalBean
public class UtenteEJB implements UtenteEJBLocal {

	private UtenteDAO dao = new UtenteDAO();

	public UtenteEJB() {
	}

	@Override
	public void insert(Utente utente) throws BusinessException {

		if (utente.getNome() == null || utente.getNome().isEmpty()) {
			throw new BusinessException("Il nome è obbligatorio");
		}

		if (utente.getCognome() == null || utente.getCognome().isEmpty()) {
			throw new BusinessException("Il cognome è obbligatorio");
		}

		if (utente.getEmail() == null || utente.getEmail().isEmpty()) {
			throw new BusinessException("L'email è obbligatoria");
		}

		if (utente.getPassword() == null || utente.getPassword().isEmpty()) {
			throw new BusinessException("La password è obbligatoria");
		}

		if (!utente.getEmail().contains("@")) {
			throw new BusinessException("Il formato dell'email non è valido");
		}
		

		if (utente.getPassword().length() < 4) {
			throw new BusinessException("La password deve avere almeno 4 caratteri");
		}

		try {
			if (esisteEmail(utente.getEmail())) {
				throw new BusinessException("Esiste già un utente con questa email");
			}

			utente.setRuolo_id(3L);
			dao.insert(utente);

		} catch (Exception e) {
			throw new BusinessException("Errore durante la registrazione. Riprova più tardi.");
		}
	}

	@Override
	public void updatePassword(Utente utente) throws BusinessException {

		if (utente.getPassword() == null || utente.getPassword().isEmpty()) {
			throw new BusinessException("La password non può essere vuota");
		}

		if (utente.getPassword().length() < 4) {
			throw new BusinessException("La password deve avere almeno 4 caratteri");
		}
		try {
			dao.updatePassword(utente);
		} catch (Exception e) {
			throw new BusinessException("Errore durante l'aggiornamento password: " + e.getMessage());
		}
	}

	@Override
	public Utente findById(Long id) throws BusinessException {
		try {
			return dao.findById(id);
		} catch (Exception e) {
			throw new BusinessException("Errore nel recupero dell'utente");
		}
	}

	@Override
	public boolean esisteEmail(String email) throws BusinessException {
		try {
			Utente utente = dao.findByEmail(email);
			return utente != null;
		} catch (Exception e) {
			throw new BusinessException("Errore nella verifica dell'email");
		}
	}

}
