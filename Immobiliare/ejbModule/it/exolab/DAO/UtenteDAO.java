package it.exolab.DAO;

import org.apache.ibatis.session.SqlSession;


import it.exolab.mapper.UtenteMapper;
import it.exolab.model.Utente;
import it.exolab.util.MyBatisUtils;

public class UtenteDAO {
	
	
	 public void insert(Utente model) throws Exception {
	        try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
	            UtenteMapper theMapper = session.getMapper(UtenteMapper.class);
	            theMapper.insert(model);
	            session.commit();
	        }
	    }
	    
	    public void updatePassword(Utente model) throws Exception {
	        try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
	            UtenteMapper theMapper = session.getMapper(UtenteMapper.class);
	            theMapper.updatePassword(model);
	            session.commit();
	        }
	    }
	    
	    public Utente findById(Long id) throws Exception {
	        try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
	            UtenteMapper theMapper = session.getMapper(UtenteMapper.class);
	            return theMapper.findById(id);
	        }
	    }
	    
	    public Utente findByEmail(String email) throws Exception {
	        try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
	            UtenteMapper theMapper = session.getMapper(UtenteMapper.class);
	            return theMapper.findByEmail(email);
	        }
	    }
	}
