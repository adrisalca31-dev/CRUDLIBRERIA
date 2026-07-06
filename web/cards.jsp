<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.ArrayList"%>
<%@page import="com.myapp.Libro"%>

<!DOCTYPE html>
<html>
<head>

    <title>Biblioteca</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css"
          rel="stylesheet">

</head>

<body>

<div class="container mt-4">

    <h2 class="mb-4">Biblioteca</h2>

    <a href="formulario.jsp"
       class="btn btn-primary mb-4">
        Nuevo Libro
    </a>

    <div class="row">

<%

ArrayList<Libro> lista =
(ArrayList<Libro>) request.getAttribute("libros");

if(lista != null){

    for(Libro libro : lista){

%>

<div class="col-md-4 mb-4">

    <div class="card h-100 shadow">

        <img src="<%= libro.getImagen() %>"
             class="card-img-top"
             style="height:300px; object-fit:cover;">

        <div class="card-body">

            <h5 class="card-title">
                <%= libro.getTitulo() %>
            </h5>

            <p class="card-text">

                <strong>Autor:</strong><br>
                <%= libro.getAutor() %>

                <br><br>

                <strong>Precio:</strong><br>
                ₡<%= libro.getPrecio() %>

            </p>

        </div>

        <div class="card-footer text-center">

            <a href="LibroServlet?accion=editar&id=<%= libro.getId() %>"
               class="btn btn-warning btn-sm">
                Editar
            </a>

            <a href="LibroServlet?accion=eliminar&id=<%= libro.getId() %>"
               class="btn btn-danger btn-sm"
               onclick="return confirm('¿Desea eliminar este libro?');">
                Eliminar
            </a>

        </div>

    </div>

</div>

<%

    }

}

%>

    </div>

</div>

</body>
</html>