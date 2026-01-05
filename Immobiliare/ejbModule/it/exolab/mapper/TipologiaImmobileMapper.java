package it.exolab.mapper;

import java.util.List;


import it.exolab.model.TipologiaImmobile;

public interface TipologiaImmobileMapper {
	
	List<TipologiaImmobile> findAll();
	
	TipologiaImmobile findById(Long id);

}
