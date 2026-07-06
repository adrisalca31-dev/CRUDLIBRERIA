package com.myapp;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/LibroServlet")
public class LibroServlet extends HttpServlet {

    LibroDAO dao = new LibroDAO();

    @Override
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String accion = request.getParameter("accion");

        if (accion == null) {

            request.setAttribute("libros", dao.listar());

            request.getRequestDispatcher("cards.jsp")
                    .forward(request, response);

        } else if (accion.equals("eliminar")) {

            int id = Integer.parseInt(request.getParameter("id"));

            dao.eliminar(id);

            response.sendRedirect("LibroServlet");

        } else if (accion.equals("editar")) {

            int id = Integer.parseInt(request.getParameter("id"));

            Libro libro = dao.buscarPorId(id);

            request.setAttribute("libro", libro);

            request.getRequestDispatcher("editar.jsp")
                    .forward(request, response);

        }

    }

    @Override
    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String id = request.getParameter("id");

        Libro libro = new Libro();

        libro.setTitulo(request.getParameter("titulo"));
        libro.setAutor(request.getParameter("autor"));
        libro.setPrecio(Double.parseDouble(request.getParameter("precio")));
        libro.setImagen(request.getParameter("imagen"));

        if (id == null || id.isEmpty()) {

            dao.guardar(libro);

            request.setAttribute("mensaje",
                    "Libro registrado correctamente");

        } else {

            libro.setId(Integer.parseInt(id));

            dao.actualizar(libro);

            request.setAttribute("mensaje",
                    "Libro actualizado correctamente");

        }

        request.getRequestDispatcher("mensaje.jsp")
                .forward(request, response);

    }

}