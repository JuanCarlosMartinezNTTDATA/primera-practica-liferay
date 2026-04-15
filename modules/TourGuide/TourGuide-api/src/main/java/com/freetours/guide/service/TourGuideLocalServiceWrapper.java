/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.freetours.guide.service;

import com.liferay.portal.kernel.service.ServiceWrapper;
import com.liferay.portal.kernel.service.persistence.BasePersistence;

/**
 * Provides a wrapper for {@link TourGuideLocalService}.
 *
 * @author Brian Wing Shun Chan
 * @see TourGuideLocalService
 * @generated
 */
public class TourGuideLocalServiceWrapper
	implements ServiceWrapper<TourGuideLocalService>, TourGuideLocalService {

	public TourGuideLocalServiceWrapper() {
		this(null);
	}

	public TourGuideLocalServiceWrapper(
		TourGuideLocalService tourGuideLocalService) {

		_tourGuideLocalService = tourGuideLocalService;
	}

	/**
	 * Crea un nuevo guía turístico con todos los campos
	 */
	@Override
	public com.freetours.guide.model.TourGuide addTourGuide(
			long userId, String name, String email, String phoneNumber,
			String languages, String biography, double rating,
			java.util.Date hireDate, boolean isActive,
			com.liferay.portal.kernel.service.ServiceContext serviceContext)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _tourGuideLocalService.addTourGuide(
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
	@Override
	public com.freetours.guide.model.TourGuide addTourGuide(
		com.freetours.guide.model.TourGuide tourGuide) {

		return _tourGuideLocalService.addTourGuide(tourGuide);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel createPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _tourGuideLocalService.createPersistedModel(primaryKeyObj);
	}

	/**
	 * Creates a new tour guide with the primary key. Does not add the tour guide to the database.
	 *
	 * @param guideId the primary key for the new tour guide
	 * @return the new tour guide
	 */
	@Override
	public com.freetours.guide.model.TourGuide createTourGuide(long guideId) {
		return _tourGuideLocalService.createTourGuide(guideId);
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel deletePersistedModel(
			com.liferay.portal.kernel.model.PersistedModel persistedModel)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _tourGuideLocalService.deletePersistedModel(persistedModel);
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
	@Override
	public com.freetours.guide.model.TourGuide deleteTourGuide(long guideId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _tourGuideLocalService.deleteTourGuide(guideId);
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
	@Override
	public com.freetours.guide.model.TourGuide deleteTourGuide(
		com.freetours.guide.model.TourGuide tourGuide) {

		return _tourGuideLocalService.deleteTourGuide(tourGuide);
	}

	@Override
	public <T> T dslQuery(com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {
		return _tourGuideLocalService.dslQuery(dslQuery);
	}

	@Override
	public int dslQueryCount(
		com.liferay.petra.sql.dsl.query.DSLQuery dslQuery) {

		return _tourGuideLocalService.dslQueryCount(dslQuery);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery() {
		return _tourGuideLocalService.dynamicQuery();
	}

	/**
	 * Performs a dynamic query on the database and returns the matching rows.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the matching rows
	 */
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _tourGuideLocalService.dynamicQuery(dynamicQuery);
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
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end) {

		return _tourGuideLocalService.dynamicQuery(dynamicQuery, start, end);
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
	@Override
	public <T> java.util.List<T> dynamicQuery(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery, int start,
		int end,
		com.liferay.portal.kernel.util.OrderByComparator<T> orderByComparator) {

		return _tourGuideLocalService.dynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery) {

		return _tourGuideLocalService.dynamicQueryCount(dynamicQuery);
	}

	/**
	 * Returns the number of rows matching the dynamic query.
	 *
	 * @param dynamicQuery the dynamic query
	 * @param projection the projection to apply to the query
	 * @return the number of rows matching the dynamic query
	 */
	@Override
	public long dynamicQueryCount(
		com.liferay.portal.kernel.dao.orm.DynamicQuery dynamicQuery,
		com.liferay.portal.kernel.dao.orm.Projection projection) {

		return _tourGuideLocalService.dynamicQueryCount(
			dynamicQuery, projection);
	}

	@Override
	public com.freetours.guide.model.TourGuide fetchTourGuide(long guideId) {
		return _tourGuideLocalService.fetchTourGuide(guideId);
	}

	/**
	 * Returns the tour guide matching the UUID and group.
	 *
	 * @param uuid the tour guide's UUID
	 * @param groupId the primary key of the group
	 * @return the matching tour guide, or <code>null</code> if a matching tour guide could not be found
	 */
	@Override
	public com.freetours.guide.model.TourGuide fetchTourGuideByUuidAndGroupId(
		String uuid, long groupId) {

		return _tourGuideLocalService.fetchTourGuideByUuidAndGroupId(
			uuid, groupId);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery
		getActionableDynamicQuery() {

		return _tourGuideLocalService.getActionableDynamicQuery();
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.ExportActionableDynamicQuery
		getExportActionableDynamicQuery(
			com.liferay.exportimport.kernel.lar.PortletDataContext
				portletDataContext) {

		return _tourGuideLocalService.getExportActionableDynamicQuery(
			portletDataContext);
	}

	@Override
	public com.liferay.portal.kernel.dao.orm.IndexableActionableDynamicQuery
		getIndexableActionableDynamicQuery() {

		return _tourGuideLocalService.getIndexableActionableDynamicQuery();
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _tourGuideLocalService.getOSGiServiceIdentifier();
	}

	/**
	 * @throws PortalException
	 */
	@Override
	public com.liferay.portal.kernel.model.PersistedModel getPersistedModel(
			java.io.Serializable primaryKeyObj)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _tourGuideLocalService.getPersistedModel(primaryKeyObj);
	}

	/**
	 * Returns the tour guide with the primary key.
	 *
	 * @param guideId the primary key of the tour guide
	 * @return the tour guide
	 * @throws PortalException if a tour guide with the primary key could not be found
	 */
	@Override
	public com.freetours.guide.model.TourGuide getTourGuide(long guideId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _tourGuideLocalService.getTourGuide(guideId);
	}

	/**
	 * Returns the tour guide matching the UUID and group.
	 *
	 * @param uuid the tour guide's UUID
	 * @param groupId the primary key of the group
	 * @return the matching tour guide
	 * @throws PortalException if a matching tour guide could not be found
	 */
	@Override
	public com.freetours.guide.model.TourGuide getTourGuideByUuidAndGroupId(
			String uuid, long groupId)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _tourGuideLocalService.getTourGuideByUuidAndGroupId(
			uuid, groupId);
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
	@Override
	public java.util.List<com.freetours.guide.model.TourGuide> getTourGuides(
		int start, int end) {

		return _tourGuideLocalService.getTourGuides(start, end);
	}

	/**
	 * Returns all the tour guides matching the UUID and company.
	 *
	 * @param uuid the UUID of the tour guides
	 * @param companyId the primary key of the company
	 * @return the matching tour guides, or an empty list if no matches were found
	 */
	@Override
	public java.util.List<com.freetours.guide.model.TourGuide>
		getTourGuidesByUuidAndCompanyId(String uuid, long companyId) {

		return _tourGuideLocalService.getTourGuidesByUuidAndCompanyId(
			uuid, companyId);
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
	@Override
	public java.util.List<com.freetours.guide.model.TourGuide>
		getTourGuidesByUuidAndCompanyId(
			String uuid, long companyId, int start, int end,
			com.liferay.portal.kernel.util.OrderByComparator
				<com.freetours.guide.model.TourGuide> orderByComparator) {

		return _tourGuideLocalService.getTourGuidesByUuidAndCompanyId(
			uuid, companyId, start, end, orderByComparator);
	}

	/**
	 * Returns the number of tour guides.
	 *
	 * @return the number of tour guides
	 */
	@Override
	public int getTourGuidesCount() {
		return _tourGuideLocalService.getTourGuidesCount();
	}

	/**
	 * Actualiza un guía existente
	 */
	@Override
	public com.freetours.guide.model.TourGuide updateTourGuide(
			long guideId, String name, String email, String phoneNumber,
			String languages, String biography, double rating,
			java.util.Date hireDate, boolean isActive)
		throws com.liferay.portal.kernel.exception.PortalException {

		return _tourGuideLocalService.updateTourGuide(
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
	@Override
	public com.freetours.guide.model.TourGuide updateTourGuide(
		com.freetours.guide.model.TourGuide tourGuide) {

		return _tourGuideLocalService.updateTourGuide(tourGuide);
	}

	@Override
	public BasePersistence<?> getBasePersistence() {
		return _tourGuideLocalService.getBasePersistence();
	}

	@Override
	public TourGuideLocalService getWrappedService() {
		return _tourGuideLocalService;
	}

	@Override
	public void setWrappedService(TourGuideLocalService tourGuideLocalService) {
		_tourGuideLocalService = tourGuideLocalService;
	}

	private TourGuideLocalService _tourGuideLocalService;

}