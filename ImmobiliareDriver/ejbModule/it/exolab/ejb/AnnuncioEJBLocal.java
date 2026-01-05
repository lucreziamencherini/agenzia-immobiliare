package it.exolab.ejb;

import java.util.List;

import javax.ejb.Local;

import it.exolab.exception.BusinessException;
import it.exolab.model.Annuncio;
import it.exolab.model.FiltroAnnuncio;

@Local
public interface AnnuncioEJBLocal {
	

	void insert(Annuncio model) throws BusinessException;
	
	void update(Annuncio model)  throws BusinessException;
	
	void delete(Long id) throws BusinessException;
	
	Annuncio findById(Long id) throws  BusinessException;
	
	List<Annuncio> findAll() throws  BusinessException ;
	
	List<Annuncio> findByUtenteId(Long cliente_id) throws  BusinessException;
	
	void vendutoAffittato(Long id)  throws BusinessException ;
	
	void incrementaVisua(Long id) throws BusinessException;
	
	List<Annuncio> findByFiltri(FiltroAnnuncio filtro)  throws BusinessException;
	

	

	
	
	
	

}
