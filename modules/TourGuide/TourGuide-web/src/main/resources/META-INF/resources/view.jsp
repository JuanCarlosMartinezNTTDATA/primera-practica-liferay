<%@ include file="/init.jsp" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<%@ page import="com.freetours.guide.model.TourGuide" %>
<%@ page import="com.freetours.guide.service.TourGuideLocalServiceUtil" %>
<%@ page import="com.liferay.portal.kernel.dao.search.SearchContainer" %>
<%@ page import="com.liferay.portal.kernel.util.ParamUtil" %>

<liferay-ui:success key="tourGuideAdded" message="Tour guide añadido correctamente." />
<liferay-ui:success key="tourGuideUpdated" message="Tour guide actualizado correctamente." />
<liferay-ui:success key="tourGuideDeleted" message="Tour guide eliminado correctamente." />

<%
	long groupId = themeDisplay.getScopeGroupId();

	int delta = ParamUtil.getInteger(request, SearchContainer.DEFAULT_DELTA_PARAM, SearchContainer.DEFAULT_DELTA);
	int cur = ParamUtil.getInteger(request, SearchContainer.DEFAULT_CUR_PARAM, SearchContainer.DEFAULT_CUR);

	int start = (cur - 1) * delta;
	int end = start + delta;

	int tourGuidesTotal = TourGuideLocalServiceUtil.getTourGuidesCount();

	java.util.List<TourGuide> tourGuides = TourGuideLocalServiceUtil.getTourGuides(start, end);

	portletDisplay.setShowBackIcon(false);
%>

<portlet:renderURL var="addTourGuideURL">
	<portlet:param name="mvcPath" value="/edit.jsp" />
</portlet:renderURL>

<div class="mb-3">
	<aui:button-row>
		<aui:button cssClass="btn btn-primary" onClick="<%= addTourGuideURL.toString() %>" value="Añadir guía" />
	</aui:button-row>
</div>

<liferay-ui:search-container
	delta="<%= delta %>"
	emptyResultsMessage="No hay guías todavía."
	total="<%= tourGuidesTotal %>"
>
	<liferay-ui:search-container-results results="<%= tourGuides %>" />

	<liferay-ui:search-container-row
		className="com.freetours.guide.model.TourGuide"
		modelVar="tourGuide"
	>
		<liferay-ui:search-container-column-text name="Nombre" value="<%= tourGuide.getName() %>" />
		<liferay-ui:search-container-column-text name="Email" value="<%= tourGuide.getEmail() %>" />
		<liferay-ui:search-container-column-text name="Teléfono" value="<%= tourGuide.getPhoneNumber() %>" />
		<%
		String langCode = tourGuide.getLanguages();
		String langLabel = "es".equals(langCode) ? "Español" :
		                   "en".equals(langCode) ? "English" :
		                   "fr".equals(langCode) ? "Francais" :
                           "de".equals(langCode) ? "Deutsch" :
                           "it".equals(langCode) ? "Italiano" : langCode;
        %>
        <liferay-ui:search-container-column-text name="languages" value="<%= langLabel %>" />
		<liferay-ui:search-container-column-text name="Rating" value="<%= String.valueOf(tourGuide.getRating()) %>" />
		<liferay-ui:search-container-column-text
			name="Activo"
			value="<%= tourGuide.getIsActive() ? \"Sí\" : \"No\" %>"
		/>

		<portlet:renderURL var="editTourGuideURL">
        			<portlet:param name="mvcPath" value="/edit.jsp" />
        			<portlet:param name="guideId" value="<%= String.valueOf(tourGuide.getGuideId()) %>" />
        </portlet:renderURL>

        <portlet:actionURL var="deleteTourGuideURL" name="/tourguide/delete">
                	<portlet:param name="guideId" value="<%= String.valueOf(tourGuide.getGuideId()) %>" />
        </portlet:actionURL>

        <liferay-ui:search-container-column-text name="Acciones">
            <a href="<%= editTourGuideURL.toString() %>" class="btn btn-secondary btn-sm">
                Editar
            </a>

            <a href="<%= deleteTourGuideURL.toString() %>" class="btn btn-danger btn-sm" onClick="return confirm('¿Eliminar este guía?');">
                Eliminar
            </a>
        </liferay-ui:search-container-column-text>

	</liferay-ui:search-container-row>

	<liferay-ui:search-iterator />
</liferay-ui:search-container>
