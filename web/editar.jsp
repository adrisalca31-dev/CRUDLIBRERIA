<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="com.myapp.Libro"%>

<%
Libro libro = (Libro) request.getAttribute("libro");
%>

<!DOCTYPE html>
<html>
<head>

    <title>Editar Libro</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

</head>

<body>

<div class="container mt-5">

    <h2>Editar Libro</h2>

    <form action="LibroServlet" method="post">

        <input type="hidden"
               name="id"
               value="<%= libro.getId() %>">

        <div class="mb-3">

            <label>Título</label>

            <input type="text"
                   name="titulo"
                   class="form-control"
                   value="<%= libro.getTitulo() %>">

        </div>

        <div class="mb-3">

            <label>Autor</label>

            <input type="text"
                   name="autor"
                   class="form-control"
                   value="<%= libro.getAutor() %>">

        </div>

        <div class="mb-3">

            <label>Precio</label>

            <input type="number"
                   step="0.01"
                   name="precio"
                   class="form-control"
                   value="<%= libro.getPrecio() %>">

        </div>

        <div class="mb-3">

            <label>Imagen</label>

            <input type="text"
                   name="imagen"
                   class="form-control"
                   value="<%= libro.getImagen() %>">

        </div>

        <button class="btn btn-warning">
            Actualizar
        </button>

        <a href="LibroServlet"
           class="btn btn-secondary">
           Cancelar
        </a>

    </form>

</div>

</body>
</html>