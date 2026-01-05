package it.exolab.mapper;

import java.util.List;


import it.exolab.model.TipologiaAnnuncio;

public interface TipologiaAnnuncioMapper {
	
	List<TipologiaAnnuncio> findAll();
	
	TipologiaAnnuncio findById(Long id);
}
