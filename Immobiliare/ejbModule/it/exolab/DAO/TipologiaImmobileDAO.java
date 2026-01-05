package it.exolab.DAO;

import java.util.List;

import org.apache.ibatis.session.SqlSession;


import it.exolab.mapper.TipologiaImmobileMapper;

import it.exolab.model.TipologiaImmobile;
import it.exolab.util.MyBatisUtils;

public class TipologiaImmobileDAO {
	

	  public List<TipologiaImmobile> findAll() throws Exception {
	        try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
	            TipologiaImmobileMapper theMapper = session.getMapper(TipologiaImmobileMapper.class);
	            return theMapper.findAll();
	        }
	    }
	    
	    public TipologiaImmobile findById(Long id) throws Exception {
	        try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
	            TipologiaImmobileMapper theMapper = session.getMapper(TipologiaImmobileMapper.class);
	            return theMapper.findById(id);
	        }
	    }

}
