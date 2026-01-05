package it.exolab.DAO;

import org.apache.ibatis.session.SqlSession;

import it.exolab.mapper.LoginMapper;

import it.exolab.model.Utente;
import it.exolab.util.MyBatisUtils;

public class LoginDAO {

	public Utente find(Utente utente) throws Exception {
		try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
			LoginMapper theMapper = session.getMapper(LoginMapper.class);
			Utente ret = theMapper.find(utente);
			return ret;
		}
	}
}
