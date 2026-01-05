package it.exolab.ejb;

import java.util.List;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;


import it.exolab.DAO.RuoloDAO;
import it.exolab.exception.BusinessException;
import it.exolab.model.Ruolo;



@Stateless
@LocalBean
public class RuoloEJB implements  RuoloEJBLocal {


	private RuoloDAO dao = new RuoloDAO();
  
    public RuoloEJB() {
       
    }

	@Override
	public List<Ruolo> findAll()  throws BusinessException {
		  try {
	            return dao.findAll();
	        } catch (Exception e) {
	            throw new BusinessException("Errore nel recupero dei ruoli");
	        }
	    }

	@Override
	public Ruolo findById(Long id)  throws BusinessException {
		 try {
	            return dao.findById(id);
	        } catch (Exception e) {
	            throw new BusinessException("Errore nel recupero del ruolo");
	        }
	}
    
    

}
