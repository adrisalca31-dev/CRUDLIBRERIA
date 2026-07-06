package com.myapp;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class LibroDAO {

    Database db = new Database();

    public void guardar(Libro libro) {

        try {

            String sql = "INSERT INTO libros(titulo,autor,precio,imagen) VALUES(?,?,?,?)";

            PreparedStatement ps =
                    db.getConnection().prepareStatement(sql);

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setDouble(3, libro.getPrecio());
            ps.setString(4, libro.getImagen());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public ArrayList<Libro> listar() {

        ArrayList<Libro> lista = new ArrayList<>();

        try {

            String sql = "SELECT * FROM libros";

            PreparedStatement ps =
                    db.getConnection().prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Libro libro = new Libro();

                libro.setId(rs.getInt("id"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));
                libro.setPrecio(rs.getDouble("precio"));
                libro.setImagen(rs.getString("imagen"));

                lista.add(libro);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;

    }

    public void eliminar(int id) {

        try {

            String sql = "DELETE FROM libros WHERE id=?";

            PreparedStatement ps =
                    db.getConnection().prepareStatement(sql);

            ps.setInt(1, id);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public Libro buscarPorId(int id) {

        Libro libro = null;

        try {

            String sql = "SELECT * FROM libros WHERE id=?";

            PreparedStatement ps =
                    db.getConnection().prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                libro = new Libro();

                libro.setId(rs.getInt("id"));
                libro.setTitulo(rs.getString("titulo"));
                libro.setAutor(rs.getString("autor"));
                libro.setPrecio(rs.getDouble("precio"));
                libro.setImagen(rs.getString("imagen"));

            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return libro;

    }

    public void actualizar(Libro libro) {

        try {

            String sql = "UPDATE libros SET titulo=?, autor=?, precio=?, imagen=? WHERE id=?";

            PreparedStatement ps =
                    db.getConnection().prepareStatement(sql);

            ps.setString(1, libro.getTitulo());
            ps.setString(2, libro.getAutor());
            ps.setDouble(3, libro.getPrecio());
            ps.setString(4, libro.getImagen());
            ps.setInt(5, libro.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

}