<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/init.jsp" %>

<%@ page import="com.freetours.guide.model.TourGuide" %>
<%@ page import="com.freetours.guide.service.TourGuideLocalServiceUtil" %>
<%@ page import="com.liferay.portal.kernel.util.ParamUtil" %>

<%
	long guideId = ParamUtil.getLong(request, "guideId");

	boolean editing = guideId > 0;

	TourGuide tourGuide = null;

	if (editing) {
		tourGuide = TourGuideLocalServiceUtil.getTourGuide(guideId);
	}
%>

<portlet:renderURL var="viewURL">
	<portlet:param name="mvcPath" value="/view.jsp" />
</portlet:renderURL>

<c:choose>
	<c:when test="<%= editing %>">
		<h3>Editar guía</h3>
	</c:when>
	<c:otherwise>
		<h3>Nueva guía</h3>
	</c:otherwise>
</c:choose>

<portlet:actionURL var="addActionURL" name="/tourguide/add" />
<portlet:actionURL var="updateActionURL" name="/tourguide/update" />

<aui:form action="<%= editing ? updateActionURL : addActionURL %>" method="post" name="fm">
	<aui:input name="guideId" type="hidden" value="<%= guideId %>" />

	<aui:fieldset>
		<aui:input
			name="name"
			label="Nombre"
			required="true"
			value="<%= editing ? tourGuide.getName() : \"\" %>"
		/>

		<aui:input
			name="email"
			label="Email"
			required="true"
			value="<%= editing ? tourGuide.getEmail() : \"\" %>"
		/>

		<aui:input
			name="phoneNumber"
			label="Teléfono"
			value="<%= editing ? tourGuide.getPhoneNumber() : \"\" %>"
		/>

		<aui:select name="languages" label="Idiomas">
		<aui:option value="es" label="Español"
		        selected="<%= editing && \"es\".equals(tourGuide.getLanguages()) %>" />
		<aui:option value="en" label="English"
        		selected="<%= editing && \"en\".equals(tourGuide.getLanguages()) %>" />
        <aui:option value="fr" label="Francais"
        		selected="<%= editing && \"fr\".equals(tourGuide.getLanguages()) %>" />
        <aui:option value="de" label="Deutsch"
        		selected="<%= editing && \"de\".equals(tourGuide.getLanguages()) %>" />
        <aui:option value="it" label="Italiano"
        		selected="<%= editing && \"it\".equals(tourGuide.getLanguages()) %>" />
		</aui:select>

		<aui:input
			name="biography"
			label="Biografía"
			type="textarea"
			value="<%= editing ? tourGuide.getBiography() : \"\" %>"
		/>

		<aui:input
			name="rating"
			label="Rating"
			type="number"
			value="<%= editing ? String.valueOf(tourGuide.getRating()) : \"0\" %>"
		/>

		<aui:input
			name="isActive"
			label="Activo"
			type="checkbox"
			checked="<%= !editing || tourGuide.getIsActive() %>"
		/>
	</aui:fieldset>

	<aui:button-row>
		<aui:button type="submit" cssClass="btn btn-primary" value="Guardar" />
		<a href="<%= viewURL.toString() %>" class="btn btn-secondary">Cancelar</a>
	</aui:button-row>
</aui:form>
