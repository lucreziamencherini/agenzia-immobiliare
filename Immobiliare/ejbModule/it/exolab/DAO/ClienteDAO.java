package it.exolab.DAO;

import org.apache.ibatis.session.SqlSession;


import it.exolab.mapper.ClienteMapper;
import it.exolab.model.Utente;
import it.exolab.util.MyBatisUtils;

public class ClienteDAO {

	
	 public void updatePassword(Utente model) throws Exception {
	        try (SqlSession session = MyBatisUtils.getSqlSessionFactory().openSession()) {
	            ClienteMapper theMapper = session.getMapper(ClienteMapper.class);
	            theMapper.updatePassword(model);
	            session.commit();
	        }
	    }
}
