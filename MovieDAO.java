package cine.dao;

import cine.DBConnection;
import cine.model.Movie;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MovieDAO {

    // Create (insert)
    public int add(Movie m) throws SQLException {
        String sql = "INSERT INTO Cartelera (titulo, director, anio, duracion_min, genero) VALUES (?, ?, ?, ?, ?)";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, m.getTitulo());
            ps.setString(2, m.getDirector());
            ps.setInt(3, m.getAnio());
            ps.setInt(4, m.getDuracionMin());
            ps.setString(5, m.getGenero());
            int affected = ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    m.setId(rs.getInt(1));
                }
            }
            return affected;
        }
    }

    // Read single by id
    public Movie findById(int id) throws SQLException {
        String sql = "SELECT * FROM Cartelera WHERE id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
                return null;
            }
        }
    }

    // Update
    public int update(Movie m) throws SQLException {
        String sql = "UPDATE Cartelera SET titulo=?, director=?, anio=?, duracion_min=?, genero=? WHERE id=?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, m.getTitulo());
            ps.setString(2, m.getDirector());
            ps.setInt(3, m.getAnio());
            ps.setInt(4, m.getDuracionMin());
            ps.setString(5, m.getGenero());
            ps.setInt(6, m.getId());
            return ps.executeUpdate();
        }
    }

    // Delete
    public int delete(int id) throws SQLException {
        String sql = "DELETE FROM Cartelera WHERE id = ?";
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        }
    }

    // List all
    public List<Movie> findAll() throws SQLException {
        String sql = "SELECT * FROM Cartelera ORDER BY id";
        List<Movie> list = new ArrayList<>();
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    // Search by title or director (simple)
    public List<Movie> search(String q) throws SQLException {
        String sql = "SELECT * FROM Cartelera WHERE titulo LIKE ? OR director LIKE ? ORDER BY id";
        List<Movie> list = new ArrayList<>();
        try (Connection cn = DBConnection.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            String like = "%" + q + "%";
            ps.setString(1, like);
            ps.setString(2, like);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapRow(rs));
                }
            }
        }
        return list;
    }

    private Movie mapRow(ResultSet rs) throws SQLException {
        Movie m = new Movie();
        m.setId(rs.getInt("id"));
        m.setTitulo(rs.getString("titulo"));
        m.setDirector(rs.getString("director"));
        m.setAnio(rs.getInt("anio"));
        m.setDuracionMin(rs.getInt("duracion_min"));
        m.setGenero(rs.getString("genero"));
        return m;
    }
}
