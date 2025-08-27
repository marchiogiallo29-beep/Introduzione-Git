package org.generationitaly.app.repository;

import java.util.List;

import org.generationitaly.app.entity.Indirizzo;

public interface IndirizzoRepository {
	void save(Indirizzo indirizzo);

	void upadate(Indirizzo indirizzo);

	void delete(Indirizzo indirizzo);

	Indirizzo findById(long id);

	List<Indirizzo> findAll();
}
