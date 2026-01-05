package it.exolab.ejb;

import java.util.List;

import javax.ejb.LocalBean;
import javax.ejb.Stateless;
import javax.transaction.UserTransaction;

import it.exolab.DAO.AnnuncioDAO;
import it.exolab.exception.BusinessException;
import it.exolab.model.Annuncio;
import it.exolab.model.FiltroAnnuncio;

/**
 * Session Bean implementation class AnnuncioEJB
 */
@Stateless
@LocalBean
public class AnnuncioEJB implements AnnuncioEJBLocal {

	private AnnuncioDAO dao = new AnnuncioDAO();

	public AnnuncioEJB() {
		

	}

	@Override
	public void insert(Annuncio model) throws BusinessException {

		if (model.getUtente_id() == null) {
			throw new BusinessException("Il cliente è obbligatorio");
		}
		if (model.getTitolo() == null || model.getTitolo().isEmpty()) {
			throw new BusinessException("Il titolo è obbligatorio");
		}

		if (model.getPrezzo() == null) {
			throw new BusinessException("Il prezzo è obbligatorio");
		}

		if (model.getPrezzo() <= 0) {
			throw new BusinessException("Il prezzo deve essere maggiore di zero");
		}

		if (model.getTipologia_annuncio_id() == null) {
			throw new BusinessException("La tipologia annuncio è obbligatoria");
		}

		if (model.getTipologia_immobile_id() == null) {
			throw new BusinessException("La tipologia immobile è obbligatoria");
		}

		if (model.getCitta_id() == null) {
			throw new BusinessException("La città è obbligatoria");
		}

		model.setNumero_visualizzazioni(0);

		try {

			dao.insert(model);

		} catch (Exception e) {
			throw new BusinessException("Errore inserimento annuncio");
		}
	}

	@Override
	public List<Annuncio> findAll() throws BusinessException {
		try {
			return dao.findAll();
		} catch (Exception e) {
			throw new BusinessException("Errore recupero annunci");
		}

	}

	@Override
	public void update(Annuncio model) throws BusinessException {

		if (model.getTitolo() == null || model.getTitolo().isEmpty()) {
			throw new BusinessException("Il titolo è obbligatorio");
		}

		if (model.getPrezzo() == null) {
			throw new BusinessException("Il prezzo è obbligatorio");
		}

		if (model.getTipologia_annuncio_id() == null) {
			throw new BusinessException("La tipologia annuncio è obbligatoria");
		}

		if (model.getTipologia_immobile_id() == null) {
			throw new BusinessException("La tipologia immobile è obbligatoria");
		}

		if (model.getCitta_id() == null) {
			throw new BusinessException("La città è obbligatoria");
		}

		try {

			dao.update(model);

		} catch (Exception e) {
			throw new BusinessException("Errore durante la modifica dell'annuncio");
		}
	}

	@Override
	public Annuncio findById(Long id) throws BusinessException {
		try {
			return dao.findById(id);
		} catch (Exception e) {
			throw new BusinessException("Errore nel recupero utente");
		}
	}

	@Override
	public void vendutoAffittato(Long id) throws BusinessException {

		try {

			Annuncio annuncio = dao.findById(id);

			if (annuncio == null) {
				throw new BusinessException("Annuncio non trovato");
			}

			if (annuncio.getData_rimozione() != null) {
				throw new BusinessException("Questo annuncio è già stato venduto/affittato");
			}

			dao.vendutoAffittato(id);

		} catch (BusinessException e) {
			throw e;

		} catch (Exception e) {
			throw new BusinessException("Errore durante l'aggiornamento dell'annuncio");
		}

	}

	@Override
	public void delete(Long id) throws BusinessException {

		if (id == null) {
			throw new BusinessException("ID annuncio mancante");
		}
		try {
			Annuncio annuncio = dao.findById(id);

			if (annuncio == null) {
				throw new BusinessException("Annuncio non trovato");
			}

			dao.delete(id);

		} catch (BusinessException e) {
			throw e;

		} catch (Exception e) {
			throw new BusinessException("Errore durante l'eliminazione dell'annuncio");
		}

	}

	@Override
	public void incrementaVisua(Long id) throws BusinessException {

		if (id == null) {
			throw new BusinessException("ID annuncio mancante");
		}
		try {
			Annuncio annuncio = dao.findById(id);

			if (annuncio == null) {
				throw new BusinessException("Annuncio non trovato");
			}

			dao.incrementaVisua(id);

		} catch (BusinessException e) {
			throw e;

		} catch (Exception e) {
			throw new BusinessException("Errore durante l'aggiornamento delle visualizzazioni");
		}
	}

	@Override
	public List<Annuncio> findByUtenteId(Long cliente_id) throws BusinessException {
		try {
			return dao.findByUtenteId(cliente_id);
		} catch (Exception e) {
			throw new BusinessException("Errore recupero annunci del cliente");
		}
	}

	@Override
	public List<Annuncio> findByFiltri(FiltroAnnuncio filtro) throws BusinessException {

		if (filtro.getPrezzo_min() != null && filtro.getPrezzo_min() < 0) {
			throw new BusinessException("Il prezzo minimo non può essere negativo");
		}

		if (filtro.getPrezzo_max() != null && filtro.getPrezzo_max() < 0) {
			throw new BusinessException("Il prezzo massimo non può essere negativo");
		}

		try {

			return dao.findByFiltri(filtro);

		} catch (Exception e) {
			throw new BusinessException("Errore durante la ricerca degli annunci");
		}
	}

}
