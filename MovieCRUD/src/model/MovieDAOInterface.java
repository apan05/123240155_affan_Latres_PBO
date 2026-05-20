package model;

import java.util.List;

public interface MovieDAOInterface {
    boolean      insert(MovieModel movie);
    boolean      update(MovieModel movie);
    boolean      delete(int idFilm);
    List<MovieModel> getAll();
    MovieModel   getById(int idFilm);
}