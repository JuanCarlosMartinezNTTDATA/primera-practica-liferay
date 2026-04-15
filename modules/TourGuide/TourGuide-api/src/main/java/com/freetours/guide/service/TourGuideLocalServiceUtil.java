/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.freetours.guide.service;

import com.freetours.guide.model.TourGuide;

import com.liferay.petra.sql.dsl.query.DSLQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.module.service.Snapshot;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;

/**
 * Provides the local service utility for TourGuide. This utility wraps
 * <code>com.freetours.guide.service.impl.TourGuideLocalServiceImpl</code> and
 * is an access point for service operations in application layer code running
 * on the local server. Methods of this service will not have security checks
 * based on the propagated JAAS credentials because this service can only be
 * accessed from within the same VM.
 *
 * @author Brian Wing Shun Chan
 * @see TourGuideLocalService
 * @generated
 */
public class TourGuideLocalServiceUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Add custom service methods to <code>com.freetours.guide.service.impl.TourGuideLocalServiceImpl</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * Crea un nuevo guía turístico con todos los campos
	 */
	public static TourGuide addTourGuide(
			long userId, String name, String email, String phoneNumber,
			String languages, String biography, double rating,
			java.util.Date hireDate, boolean isActive,
			com.liferay.portal.kernel.service.ServiceContext serviceContext)
		throws PortalException {

		return getService().addTourGuide(
			userId, name, email, phoneNumber, languages, biography, rating,
			hireDate, isActive, serviceContext);
	}

	/**
	 * Adds the tour guide to the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect TourGuideLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param tourGuide the tour guide
	 * @return the tour guide that was added
	 */
	public static TourGuide addTourGuide(TourGuide tourGuide) {
		return getService().addTourGuide(tourGuide);
	}

	/**
	 * @throws PortalException
	 */
	public static PersistedModel createPersistedModel(
			Serializable primaryKeyObj)
		throws PortalException {

		return getService().createPersistedModel(primaryKeyObj);
	}

	/**
	 * Creates a new tour guide with the primary key. Does not add the tour guide to the database.
	 *
	 * @param guideId the primary key for the new tour guide
	 * @return the new tour guide
	 */
	public static TourGuide createTourGuide(long guideId) {
		return getService().createTourGuide(guideId);
	}

	/**
	 * @throws PortalException
	 */
	public static PersistedModel deletePersistedModel(
			PersistedModel persistedModel)
		throws PortalException {

		return getService().deletePersistedModel(persistedModel);
	}

	/**
	 * Deletes the tour guide with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect TourGuideLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param guideId the primary key of the tour guide
	 * @return the tour guide that was removed
	 * @throws PortalException if a tour guide with the primary key could not be found
	 */
	public static TourGuide deleteTourGuide(long guideId)
		throws PortalException {

		return getService().deleteTourGuide(guideId);
	}

	/**
	 * Deletes the tour guide from the database. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect TourGuideLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param tourGuide the tour guide
	 * @return the tour guide that was removed
	 */
	public static TourGuide deleteTourGuide(TourGuide tourGuide) {
		return getService().deleteTourGuide(tourGuide);
	}

	public static <T> T dslQuery(DSLQuery dslQuery) {
		return getService().dslQuery(dslQuery);
	}

	public static int dslQueryCount(DSLQuery dslQuery) {
		return getService().dslQueryCount(dslQuery);
	}

	public static DynamicQuery dynamicQuery() {
		return getService().dynamicQuery();
	}

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	public static <T> List<T> dynamicQuery(DynamicQuery dynamicQuery) {
		return getService().dynamicQuery(dynamicQuery);
	}

	/**
	 * Performs a dynamic query on the database and returns a range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.freetours.guide.model.impl.TourGuideModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @return the range of matching rows
	 */
	public static <T> List<T> dynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getService().dynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * Performs a dynamic query on the database and returns an ordered range of the matching rows.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.freetours.guide.model.impl.TourGuideModelImpl</code>.
	 * </p>
	 *
	 * @param dynamicQuery the dynamic query
	 * @param start the lower bound of the range of model instances
	 * @param end the upper bound of the range of model instances (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching rows
	 */
	public static <T> List<T> dynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<T> orderByComparator) {

		return getService().dynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	public static long dynamicQueryCount(DynamicQuery dynamicQuery) {
		return getService().dynamicQueryCount(dynamicQuery);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @param projection the projection to apply to the query
	 * @return the number of rows matching the dynamic query
	 */
	public static long dynamicQueryCount(
		DynamicQuery dynamicQuery,
		com.liferay.portal.kernel.dao.orm.Projection projection) {

		return getService().dynamicQueryCount(dynamicQuery, projection);
	}

	public static TourGuide fetchTourGuide(long guideId) {
		return getService().fetchTourGuide(guideId);
	}

	/**
	 * Returns the tour guide matching the UUID and group.
	 *
	 * @param uuid the tour guide's UUID
	 * @param groupId the primary key of the group
	 * @return the matching tour guide, or <code>null</code> if a matching tour guide could not be found
	 */
	public static TourGuide fetchTourGuideByUuidAndGroupId(
		String uuid, long groupId) {

		return getService().fetchTourGuideByUuidAndGroupId(uuid, groupId);
	}

	public static com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return getService().getActionableDynamicQuery();
	}

	public static com.liferay.portal.kernel.dao.orm.ExportActionableDynamicQuery
		getExportActionableDynamicQuery(
			com.liferay.exportimport.kernel.lar.PortletDataContext
				portletDataContext) {

		return getService().getExportActionableDynamicQuery(portletDataContext);
	}

	public static
		com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
			getIndexableActionableDynamicQuery() {

		return getService().getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	public static String getOSGiServiceIdentifier() {
		return getService().getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	public static PersistedModel getPersistedModel(Serializable primaryKeyObj)
		throws PortalException {

		return getService().getPersistedModel(primaryKeyObj);
	}

	/**
	 * Returns the tour guide with the primary key.
	 *
	 * @param guideId the primary key of the tour guide
	 * @return the tour guide
	 * @throws PortalException if a tour guide with the primary key could not be found
	 */
	public static TourGuide getTourGuide(long guideId) throws PortalException {
		return getService().getTourGuide(guideId);
	}

	/**
	 * Returns the tour guide matching the UUID and group.
	 *
	 * @param uuid the tour guide's UUID
	 * @param groupId the primary key of the group
	 * @return the matching tour guide
	 * @throws PortalException if a matching tour guide could not be found
	 */
	public static TourGuide getTourGuideByUuidAndGroupId(
			String uuid, long groupId)
		throws PortalException {

		return getService().getTourGuideByUuidAndGroupId(uuid, groupId);
	}

	/**
	 * Returns a range of all the tour guides.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>com.liferay.portal.kernel.dao.orm.QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>com.freetours.guide.model.impl.TourGuideModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of tour guides
	 * @param end the upper bound of the range of tour guides (not inclusive)
	 * @return the range of tour guides
	 */
	public static List<TourGuide> getTourGuides(int start, int end) {
		return getService().getTourGuides(start, end);
	}

	/**
	 * Returns all the tour guides matching the UUID and company.
	 *
	 * @param uuid the UUID of the tour guides
	 * @param companyId the primary key of the company
	 * @return the matching tour guides, or an empty list if no matches were found
	 */
	public static List<TourGuide> getTourGuidesByUuidAndCompanyId(
		String uuid, long companyId) {

		return getService().getTourGuidesByUuidAndCompanyId(uuid, companyId);
	}

	/**
	 * Returns a range of tour guides matching the UUID and company.
	 *
	 * @param uuid the UUID of the tour guides
	 * @param companyId the primary key of the company
	 * @param start the lower bound of the range of tour guides
	 * @param end the upper bound of the range of tour guides (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the range of matching tour guides, or an empty list if no matches were found
	 */
	public static List<TourGuide> getTourGuidesByUuidAndCompanyId(
		String uuid, long companyId, int start, int end,
		OrderByComparator<TourGuide> orderByComparator) {

		return getService().getTourGuidesByUuidAndCompanyId(
			uuid, companyId, start, end, orderByComparator);
	}

	/**
	 * Returns the number of tour guides.
	 *
	 * @return the number of tour guides
	 */
	public static int getTourGuidesCount() {
		return getService().getTourGuidesCount();
	}

	/**
	 * Actualiza un guía existente
	 */
	public static TourGuide updateTourGuide(
			long guideId, String name, String email, String phoneNumber,
			String languages, String biography, double rating,
			java.util.Date hireDate, boolean isActive)
		throws PortalException {

		return getService().updateTourGuide(
			guideId, name, email, phoneNumber, languages, biography, rating,
			hireDate, isActive);
	}

	/**
	 * Updates the tour guide in the database or adds it if it does not yet exist. Also notifies the appropriate model listeners.
	 *
	 * <p>
	 * <strong>Important:</strong> Inspect TourGuideLocalServiceImpl for overloaded versions of the method. If provided, use these entry points to the API, as the implementation logic may require the additional parameters defined there.
	 * </p>
	 *
	 * @param tourGuide the tour guide
	 * @return the tour guide that was updated
	 */
	public static TourGuide updateTourGuide(TourGuide tourGuide) {
		return getService().updateTourGuide(tourGuide);
	}

	public static TourGuideLocalService getService() {
		return _serviceSnapshot.get();
	}

	private static final Snapshot<TourGuideLocalService> _serviceSnapshot =
		new Snapshot<>(
			TourGuideLocalServiceUtil.class, TourGuideLocalService.class);

}