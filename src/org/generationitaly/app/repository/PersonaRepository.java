package org.generationitaly.app.repository;

import java.util.List;

import org.generationitaly.app.entity.Persona;

public interface PersonaRepository {
	void save(Persona persona);

	void upadate(Persona persona);

	void delete(Persona persona);

	Persona findById(long id);

	List<Persona> findAll();
}
