package it.exolab.ejb;

import java.util.List;

import javax.ejb.Local;

import it.exolab.exception.BusinessException;
import it.exolab.model.TipologiaAnnuncio;

@Local
public interface TipologiaAnnuncioLocal {
	
	List<TipologiaAnnuncio> findAll() throws BusinessException;
	
	TipologiaAnnuncio findById(Long id) throws BusinessException;

}
