package it.exolab.DAO;

import java.util.List;

import org.apache.ibatis.session.SqlSession;


import it.exolab.mapper.AnnuncioMapper;
import it.exolab.model.Annuncio;
import it.exolab.model.FiltroAnnuncio;
import it.exolab.util.MyBatisUtils;

public class AnnuncioDAO {

	public void insert(Annuncio model) throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
			theMapper.insert(model);
			session.commit();
		}
	}

	public void update(Annuncio model) throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
			theMapper.update(model);
			session.commit();
		}
	}

	public void vendutoAffittato(Long id) throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
			theMapper.vendutoAffittato(id);
			session.commit();
		}
	}

	public void incrementaVisua(Long id) throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
			theMapper.incrementaVisua(id);
			
			session.commit();
		}
	}

	public void delete(Long id) throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
			theMapper.delete(id);
			session.commit();
		}
	}

	public Annuncio findById(Long id) throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
			return theMapper.findById(id);
		}
	}

	public List<Annuncio> findAll() throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
			return theMapper.findAll();
		}

	}

	public List<Annuncio> findByUtenteId(Long cliente_id) throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
			return theMapper.findByUtenteId(cliente_id);
		}

	}

	public List<Annuncio> findByFiltri(FiltroAnnuncio filtro) throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			AnnuncioMapper theMapper = session.getMapper(AnnuncioMapper.class);
			return theMapper.findByFiltri(filtro);
		}

	}
}
