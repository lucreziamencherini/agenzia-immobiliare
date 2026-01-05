package it.exolab.ejb;

import java.util.List;

import javax.ejb.Local;

import it.exolab.exception.BusinessException;
import it.exolab.model.TipologiaImmobile;

@Local
public interface TipologiaImmobileLocal {
	
	
	List<TipologiaImmobile> findAll() throws BusinessException;
	
	TipologiaImmobile findById(Long id) throws BusinessException;

}
