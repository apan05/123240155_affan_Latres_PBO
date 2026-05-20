package model;

import config.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDAO implements MovieDAOInterface {

    private Connection getConn() {
        return DBConnection.getConnection();
    }

    @Override
    public boolean insert(MovieModel movie) {
        String sql = "INSERT INTO film (judul, alur, penokohan, akting, nilai) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, movie.getJudul());
            ps.setFloat (2, movie.getAlur());
            ps.setFloat (3, movie.getPenokohan());
            ps.setFloat (4, movie.getAkting());
            ps.setFloat (5, movie.getNilai());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Insert gagal: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(MovieModel movie) {
        String sql = "UPDATE film SET judul=?, alur=?, penokohan=?, akting=?, nilai=? WHERE id_film=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setString(1, movie.getJudul());
            ps.setFloat (2, movie.getAlur());
            ps.setFloat (3, movie.getPenokohan());
            ps.setFloat (4, movie.getAkting());
            ps.setFloat (5, movie.getNilai());
            ps.setInt   (6, movie.getIdFilm());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Update gagal: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean delete(int idFilm) {
        String sql = "DELETE FROM film WHERE id_film=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, idFilm);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Delete gagal: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<MovieModel> getAll() {
        List<MovieModel> list = new ArrayList<>();
        String sql = "SELECT * FROM film ORDER BY id_film ASC";
        try (Statement st = getConn().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new MovieModel(
                    rs.getInt   ("id_film"),
                    rs.getString("judul"),
                    rs.getFloat ("alur"),
                    rs.getFloat ("penokohan"),
                    rs.getFloat ("akting"),
                    rs.getFloat ("nilai")
                ));
            }
        } catch (SQLException e) {
            System.err.println("GetAll gagal: " + e.getMessage());
        }
        return list;
    }

    @Override
    public MovieModel getById(int idFilm) {
        String sql = "SELECT * FROM film WHERE id_film=?";
        try (PreparedStatement ps = getConn().prepareStatement(sql)) {
            ps.setInt(1, idFilm);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new MovieModel(
                    rs.getInt   ("id_film"),
                    rs.getString("judul"),
                    rs.getFloat ("alur"),
                    rs.getFloat ("penokohan"),
                    rs.getFloat ("akting"),
                    rs.getFloat ("nilai")
                );
            }
        } catch (SQLException e) {
            System.err.println("GetById gagal: " + e.getMessage());
        }
        return null;
    }
}