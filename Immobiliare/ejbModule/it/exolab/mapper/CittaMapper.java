package it.exolab.mapper;

import java.util.List;

import it.exolab.model.Citta;

public interface CittaMapper {
	
	List<Citta> findAll();
	
	Citta findById(Long id);
	
	

}
