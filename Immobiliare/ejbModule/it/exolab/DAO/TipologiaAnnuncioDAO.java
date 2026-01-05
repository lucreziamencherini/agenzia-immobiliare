package it.exolab.DAO;

import java.util.List;

import org.apache.ibatis.session.SqlSession;


import it.exolab.mapper.TipologiaAnnuncioMapper;

import it.exolab.model.TipologiaAnnuncio;
import it.exolab.util.MyBatisUtils;

public class TipologiaAnnuncioDAO {
	

	public List<TipologiaAnnuncio> findAll() throws Exception {
        try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
            TipologiaAnnuncioMapper theMapper = session.getMapper(TipologiaAnnuncioMapper.class);
            return theMapper.findAll();
        }
    }
    
    public TipologiaAnnuncio findById(Long id) throws Exception {
        try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
            TipologiaAnnuncioMapper theMapper = session.getMapper(TipologiaAnnuncioMapper.class);
            return theMapper.findById(id);
        }
    }

}
