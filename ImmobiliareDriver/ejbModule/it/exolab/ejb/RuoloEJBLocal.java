package it.exolab.ejb;

import java.util.List;

import javax.ejb.Local;

import it.exolab.exception.BusinessException;
import it.exolab.model.Ruolo;

@Local
public interface RuoloEJBLocal {
	
	List<Ruolo> findAll() throws BusinessException;
	
	Ruolo findById(Long id) throws BusinessException;
	

}
