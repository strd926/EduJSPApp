<%--
  Created by IntelliJ IDEA.
  User: marlo
  Date: 4/08/2025
  Time: 10:24
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h2>Listado de Carreras</h2>

<table class="table table-striped table-bordered">
    <thead class="table-dark">
    <tr>
        <th>#</th>
        <th>Nombre</th>
        <th>Código</th>
        <th>Facultad</th>
        <th>Nivel</th>
        <th>Modalidad</th>
        <th>Estado</th>
        <th>Descripción</th>
        <th>Acciones</th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="p" items="${carreras}">
    <tr>
        <td>${p.id}</td>
        <td>${p.nombre}</td>
        <td>${p.codigo}</td>
        <td>${p.facultad}</td>
        <td>${p.nivel}</td>
        <td>
            <ul class="mb-0">
                <c:forEach var="c" items="${p.modalidad}">
                    <li>${c}</li>
                </c:forEach>
            </ul>
        </td>
        <td>
            <c:choose>
                <c:when test="${p.estado}">Activo</c:when>
                <c:otherwise>Inactivo</c:otherwise>
            </c:choose>
        </td>
        <td>${p.descripcion}</td>
        <td>
            <a href="?accion=editar&id=${p.id}" class="btn btn-sm btn-primary">Editar</a>
            <a href="?accion=eliminar&id=${p.id}" class="btn btn-sm btn-danger"
                onclick="return confirm('¿Eliminar esta carrera?');">Eliminar</a>

        </td>
    </tr>
    </c:forEach>
    </tbody>
</table>
