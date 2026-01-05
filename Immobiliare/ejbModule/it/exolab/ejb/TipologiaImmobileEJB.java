package it.exolab.ejb;

import java.util.List;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;

import it.exolab.DAO.TipologiaImmobileDAO;
import it.exolab.exception.BusinessException;
import it.exolab.model.TipologiaImmobile;


@Stateless
@LocalBean
public class TipologiaImmobileEJB implements TipologiaImmobileLocal {

	
	TipologiaImmobileDAO dao = new TipologiaImmobileDAO();
 
    public TipologiaImmobileEJB() {
      
    }

	@Override
	 public List<TipologiaImmobile> findAll() throws BusinessException {
        try {
            return dao.findAll();
        } catch (Exception e) {
            throw new BusinessException("Errore nel recupero delle tipologie immobile");
        }
	}
	@Override
	public TipologiaImmobile findById(Long id) throws BusinessException {
        try {
            return dao.findById(id);
        } catch (Exception e) {
            throw new BusinessException("Errore nel recupero della tipologia immobile");
        }
    }

}
