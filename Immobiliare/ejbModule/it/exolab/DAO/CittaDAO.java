package it.exolab.DAO;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import it.exolab.mapper.CittaMapper;

import it.exolab.model.Citta;
import it.exolab.util.MyBatisUtils;

public class CittaDAO {

	public List<Citta> findAll() throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			CittaMapper theMapper = session.getMapper(CittaMapper.class);
			return theMapper.findAll();
		}
	}

	public Citta findById(Long id) throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			CittaMapper theMapper = session.getMapper(CittaMapper.class);
			return theMapper.findById(id);
		}
	}
}
