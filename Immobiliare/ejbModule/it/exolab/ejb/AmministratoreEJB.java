package it.exolab.ejb;

import java.util.List;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;

import it.exolab.DAO.AmministratoreDAO;
import it.exolab.exception.BusinessException;
import it.exolab.model.Utente;

/**
 * Session Bean implementation class AmministratoreEJB
 */
@Stateless
@LocalBean
public class AmministratoreEJB implements AmministratoreEJBLocal {

	private AmministratoreDAO dao = new AmministratoreDAO();

	public AmministratoreEJB() {
	}

	@Override
	public void insert(Utente model) throws BusinessException {

		if (model.getNome() == null || model.getNome().isEmpty()) {
			throw new BusinessException("NOME OBBLIGATORIO");
		}

		if (model.getCognome() == null || model.getCognome().isEmpty()) {
			throw new BusinessException("COGNOME OBBLIGATORIO");
		}

		if (model.getEmail() == null || model.getEmail().isEmpty()) {
			throw new BusinessException("EMAIL OBBLIGATORIA");
		}

		if (model.getPassword() == null || model.getPassword().isEmpty()) {
			throw new BusinessException("PASSWORD OBBLIGATORIA");
		}

		if (!model.getEmail().contains("@")) {
			throw new BusinessException("FORMATO EMAIL NON VALIDO");
		}

		try {
			
		
		if (emailEsiste(model.getEmail())) {
			throw new BusinessException("Esiste già un utente con questa email");
		}

		dao.insert(model);
            
		} catch (Exception e) {
			throw new BusinessException("ERRORE NEL SALVATAGGIO DATI");
		}

	}
	
	

	@Override
	public void updateCliente(Utente model) throws BusinessException {

		if (model.getId() == null) {
			throw new BusinessException("ID cliente mancante. Impossibile aggiornare.");
		}

		if (model.getNome() == null || model.getNome().isEmpty()) {
			throw new BusinessException("NOME OBBLIGATORIO");
		}

		if (model.getCognome() == null || model.getCognome().isEmpty()) {
			throw new BusinessException("COGNOME OBBLIGATORIO");
		}

		try {
			
			dao.updateCliente(model);
			
		} catch (Exception e) {
			throw new BusinessException("ERRORE NEL SALVATAGGIO DATI");
		}
	}
	
	

	@Override
	public void updatePassword(Utente model) throws BusinessException {

		if (model.getPassword() == null || model.getPassword().isEmpty()) {
			throw new BusinessException("La password non può essere vuota");
		}

		if (model.getPassword().length() < 4) {
			throw new BusinessException("La password deve avere almeno 4 caratteri");
		}

		try {

			dao.updatePassword(model);

		} catch (Exception e) {
			throw new BusinessException("Errore durante l'aggiornamento password: " + e.getMessage());
		}

	}
	
	

	@Override
	public List<Utente> findAllClienti() throws BusinessException {
		 try {
	            return dao.findAllClienti();
	        } catch (Exception e) {
	            throw new BusinessException("Errore nel recupero clienti");
	        }
	    }

	

	@Override
	public Utente findById(Long id) throws BusinessException {
		   try {
	            return dao.findById(id);
	        } catch (Exception e) {
	            throw new BusinessException("Errore nel recupero utente");
	        }
	}

	
	 private boolean emailEsiste(String email) throws Exception {
        Utente utente = dao.findByEmail(email);
        return utente != null;
    }

}
