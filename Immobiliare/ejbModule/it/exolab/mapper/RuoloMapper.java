package it.exolab.mapper;

import java.util.List;


import it.exolab.model.Ruolo;


public interface RuoloMapper {
	
	 void insert();
	
	List<Ruolo> findAll();
	
	Ruolo findById(Long id);
	
	

}
