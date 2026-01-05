package it.exolab.ejb;

import java.util.List;

import javax.ejb.Local;

import it.exolab.exception.BusinessException;
import it.exolab.model.Citta;

@Local
public interface CittaEJBLocal {
	
	List<Citta> findAll() throws BusinessException;
	
	Citta findById(Long id) throws BusinessException;
	

}
