package it.exolab.mapper;

import java.util.List;

import it.exolab.model.Annuncio;
import it.exolab.model.FiltroAnnuncio;

public interface AnnuncioMapper {
	
	void insert(Annuncio model);
	
	void update(Annuncio model);
	
	void vendutoAffittato(Long id);
	
	void incrementaVisua(Long id);
	
	void delete(Long id);
	
	Annuncio findById(Long id);
	
	List<Annuncio> findAll();
	
	List<Annuncio> findByUtenteId(Long cliente_id);
	
	List<Annuncio> findByFiltri(FiltroAnnuncio filtro);
	
	
	

}
