package it.exolab.DAO;

import java.util.List;

import org.apache.ibatis.session.SqlSession;


import it.exolab.mapper.RuoloMapper;
import it.exolab.model.Ruolo;
import it.exolab.util.MyBatisUtils;

public class RuoloDAO {
	
	 public List<Ruolo> findAll() throws Exception {
	        try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
	            RuoloMapper theMapper = session.getMapper(RuoloMapper.class);
	            return theMapper.findAll();
	        }
	    }
	    
	    public Ruolo findById(Long id) throws Exception {
	        try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
	            RuoloMapper theMapper = session.getMapper(RuoloMapper.class);
	            return theMapper.findById(id);
	        }
	    }
	}