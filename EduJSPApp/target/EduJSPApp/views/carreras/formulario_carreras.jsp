<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<h2>${carrera != null ? "Editar Carrera" : "Nueva Carrera"}</h2>

<form method="post" action="carreras" class="row g-3">
    <c:if test="${carrera != null}">
        <input type="hidden" name="id" value="${carrera.id}"/>
    </c:if>

    <div class="col-md-6">
        <label>Nombre de la Carrera:</label>
        <input type="text" name="nombre" class="form-control"
               required value="${carrera != null ? carrera.nombre : ''}" />
    </div>

    <div class="col-md-6">
        <label>Código:</label>
        <input type="text" name="codigo" class="form-control"
               required value="${carrera != null ? carrera.codigo : ''}" />
    </div>

    <div class="col-md-6">
        <label>Facultad:</label>
        <input type="text" name="facultad" class="form-control"
               required value="${carrera != null ? carrera.facultad : ''}" />
    </div>

    <div class="col-md-6">
        <label>Nivel:</label>
        <input type="text" name="nivel" class="form-control"
               required value="${carrera != null ? carrera.nivel : ''}" />
    </div>

    <div class="col-md-6">
        <label>Modalidad:</label>
        <select name="modalidad" class="form-select">
            <c:forEach var="mo" items="${['Presencial','Virtual','Semipresencial']}">
                <option value="${mo}" <c:if test="${carrera.modalidad == mo}">selected</c:if>>${mo}</option>
            </c:forEach>
        </select>
    </div>

    <div class="col-md-6">
        <label>Estado:</label>
        <input type="checkbox" name="activo"
        <c:if test="${carrera.estado}">checked</c:if> /> Activo
    </div>

    <div class="col-6">
        <label>Descripción:</label>
        <textarea type="text" name="descripcion" class="form-control">
            ${carrera != null ? carrera.descripcion : ''}</textarea>
    </div>

    <div class="col-12">
        <button type="submit" class="btn btn-success">Guardar</button>
        <a href="${pageContext.request.contextPath}/carreras?accion=listar" class="btn btn-secondary">Cancelar</a>
    </div>
</form>