package it.exolab.ejb;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;

import it.exolab.DAO.ClienteDAO;
import it.exolab.exception.BusinessException;
import it.exolab.model.Utente;

@Stateless
@LocalBean
public class ClienteEJB implements ClienteEJBLocal {

	private ClienteDAO dao = new ClienteDAO();

	public ClienteEJB() {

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
}
