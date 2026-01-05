package it.exolab.ejb;

import java.util.List;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;

import it.exolab.DAO.TipologiaAnnuncioDAO;
import it.exolab.exception.BusinessException;
import it.exolab.model.TipologiaAnnuncio;

@Stateless
@LocalBean
public class TipologiaAnnuncioEJB implements TipologiaAnnuncioLocal {

	TipologiaAnnuncioDAO dao = new TipologiaAnnuncioDAO();

	public TipologiaAnnuncioEJB() {

	}

	@Override
	 public List<TipologiaAnnuncio> findAll() throws BusinessException {
        try {
            return dao.findAll();
        } catch (Exception e) {
            throw new BusinessException("Errore nel recupero delle tipologie annuncio");
        }
    }
	
	
	 @Override
	    public TipologiaAnnuncio findById(Long id) throws BusinessException {
	        try {
	            return dao.findById(id);
	        } catch (Exception e) {
	            throw new BusinessException("Errore nel recupero della tipologia annuncio");
	        }
	    }
}
