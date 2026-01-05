package it.exolab.ejb;

import java.util.List;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;

import it.exolab.DAO.CittaDAO;
import it.exolab.exception.BusinessException;
import it.exolab.model.Citta;

@Stateless
@LocalBean
public class CittaEJB implements CittaEJBLocal {

	private CittaDAO dao = new CittaDAO();

	public CittaEJB() {

	}

	@Override
	public List<Citta> findAll() throws BusinessException {
		try {
			return dao.findAll();
			
		} catch (Exception e) {
			throw new BusinessException("Errore nel recupero delle città");
		}
	}

	@Override
	public Citta findById(Long id) throws BusinessException {
		try {
			return dao.findById(id);
			
		} catch (Exception e) {
			throw new BusinessException("Errore nel recupero della città");
		}
	}

}
