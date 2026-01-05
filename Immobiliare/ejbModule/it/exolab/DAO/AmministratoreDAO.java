package it.exolab.DAO;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import it.exolab.mapper.AmministratoreMapper;

import it.exolab.model.Utente;
import it.exolab.util.MyBatisUtils;

public class AmministratoreDAO {

	public void insert(Utente model) throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			AmministratoreMapper theMapper = session.getMapper(AmministratoreMapper.class);
			theMapper.insert(model);
			session.commit();

		}
	}

	public void updateCliente(Utente model) throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			AmministratoreMapper theMapper = session.getMapper(AmministratoreMapper.class);
			theMapper.updateCliente(model);
			session.commit();
		}
	}

	public void updatePassword(Utente model) throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			AmministratoreMapper theMapper = session.getMapper(AmministratoreMapper.class);
			theMapper.updatePassword(model);
			session.commit();
		}
	}

	public List<Utente> findAllClienti() throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			AmministratoreMapper theMapper = session.getMapper(AmministratoreMapper.class);
			return theMapper.findAllClienti();
		}
	}

	public Utente findById(Long id) throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			AmministratoreMapper theMapper = session.getMapper(AmministratoreMapper.class);
			return theMapper.findById(id);
		}
	}

	public Utente findByEmail(String email) throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			AmministratoreMapper theMapper = session.getMapper(AmministratoreMapper.class);
			return theMapper.findByEmail(email);
		}
	}
}
