/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.freetours.guide.service.persistence;

import com.freetours.guide.model.TourGuide;

import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.OrderByComparator;

import java.io.Serializable;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The persistence utility for the tour guide service. This utility wraps <code>com.freetours.guide.service.persistence.impl.TourGuidePersistenceImpl</code> and provides direct access to the database for CRUD operations. This utility should only be used by the service layer, as it must operate within a transaction. Never access this utility in a JSP, controller, model, or other front-end class.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TourGuidePersistence
 * @generated
 */
public class TourGuideUtil {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this class directly. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache()
	 */
	public static void clearCache() {
		getPersistence().clearCache();
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#clearCache(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static void clearCache(TourGuide tourGuide) {
		getPersistence().clearCache(tourGuide);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#countWithDynamicQuery(DynamicQuery)
	 */
	public static long countWithDynamicQuery(DynamicQuery dynamicQuery) {
		return getPersistence().countWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#fetchByPrimaryKeys(Set)
	 */
	public static Map<Serializable, TourGuide> fetchByPrimaryKeys(
		Set<Serializable> primaryKeys) {

		return getPersistence().fetchByPrimaryKeys(primaryKeys);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery)
	 */
	public static List<TourGuide> findWithDynamicQuery(
		DynamicQuery dynamicQuery) {

		return getPersistence().findWithDynamicQuery(dynamicQuery);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int)
	 */
	public static List<TourGuide> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end) {

		return getPersistence().findWithDynamicQuery(dynamicQuery, start, end);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#findWithDynamicQuery(DynamicQuery, int, int, OrderByComparator)
	 */
	public static List<TourGuide> findWithDynamicQuery(
		DynamicQuery dynamicQuery, int start, int end,
		OrderByComparator<TourGuide> orderByComparator) {

		return getPersistence().findWithDynamicQuery(
			dynamicQuery, start, end, orderByComparator);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel)
	 */
	public static TourGuide update(TourGuide tourGuide) {
		return getPersistence().update(tourGuide);
	}

	/**
	 * @see com.liferay.portal.kernel.service.persistence.BasePersistence#update(com.liferay.portal.kernel.model.BaseModel, ServiceContext)
	 */
	public static TourGuide update(
		TourGuide tourGuide, ServiceContext serviceContext) {

		return getPersistence().update(tourGuide, serviceContext);
	}

	/**
	 * Returns all the tour guides where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching tour guides
	 */
	public static List<TourGuide> findByUuid(String uuid) {
		return getPersistence().findByUuid(uuid);
	}

	/**
	 * Returns a range of all the tour guides where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>TourGuideModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of tour guides
	 * @param end the upper bound of the range of tour guides (not inclusive)
	 * @return the range of matching tour guides
	 */
	public static List<TourGuide> findByUuid(String uuid, int start, int end) {
		return getPersistence().findByUuid(uuid, start, end);
	}

	/**
	 * Returns an ordered range of all the tour guides where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>TourGuideModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of tour guides
	 * @param end the upper bound of the range of tour guides (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching tour guides
	 */
	public static List<TourGuide> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<TourGuide> orderByComparator) {

		return getPersistence().findByUuid(uuid, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the tour guides where uuid = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>TourGuideModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param start the lower bound of the range of tour guides
	 * @param end the upper bound of the range of tour guides (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching tour guides
	 */
	public static List<TourGuide> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<TourGuide> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByUuid(
			uuid, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first tour guide in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching tour guide
	 * @throws NoSuchTourGuideException if a matching tour guide could not be found
	 */
	public static TourGuide findByUuid_First(
			String uuid, OrderByComparator<TourGuide> orderByComparator)
		throws com.freetours.guide.exception.NoSuchTourGuideException {

		return getPersistence().findByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Returns the first tour guide in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching tour guide, or <code>null</code> if a matching tour guide could not be found
	 */
	public static TourGuide fetchByUuid_First(
		String uuid, OrderByComparator<TourGuide> orderByComparator) {

		return getPersistence().fetchByUuid_First(uuid, orderByComparator);
	}

	/**
	 * Returns the last tour guide in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching tour guide
	 * @throws NoSuchTourGuideException if a matching tour guide could not be found
	 */
	public static TourGuide findByUuid_Last(
			String uuid, OrderByComparator<TourGuide> orderByComparator)
		throws com.freetours.guide.exception.NoSuchTourGuideException {

		return getPersistence().findByUuid_Last(uuid, orderByComparator);
	}

	/**
	 * Returns the last tour guide in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching tour guide, or <code>null</code> if a matching tour guide could not be found
	 */
	public static TourGuide fetchByUuid_Last(
		String uuid, OrderByComparator<TourGuide> orderByComparator) {

		return getPersistence().fetchByUuid_Last(uuid, orderByComparator);
	}

	/**
	 * Returns the tour guides before and after the current tour guide in the ordered set where uuid = &#63;.
	 *
	 * @param guideId the primary key of the current tour guide
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next tour guide
	 * @throws NoSuchTourGuideException if a tour guide with the primary key could not be found
	 */
	public static TourGuide[] findByUuid_PrevAndNext(
			long guideId, String uuid,
			OrderByComparator<TourGuide> orderByComparator)
		throws com.freetours.guide.exception.NoSuchTourGuideException {

		return getPersistence().findByUuid_PrevAndNext(
			guideId, uuid, orderByComparator);
	}

	/**
	 * Removes all the tour guides where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	public static void removeByUuid(String uuid) {
		getPersistence().removeByUuid(uuid);
	}

	/**
	 * Returns the number of tour guides where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching tour guides
	 */
	public static int countByUuid(String uuid) {
		return getPersistence().countByUuid(uuid);
	}

	/**
	 * Returns the tour guide where uuid = &#63; and groupId = &#63; or throws a <code>NoSuchTourGuideException</code> if it could not be found.
	 *
	 * @param uuid the uuid
	 * @param groupId the group ID
	 * @return the matching tour guide
	 * @throws NoSuchTourGuideException if a matching tour guide could not be found
	 */
	public static TourGuide findByUUID_G(String uuid, long groupId)
		throws com.freetours.guide.exception.NoSuchTourGuideException {

		return getPersistence().findByUUID_G(uuid, groupId);
	}

	/**
	 * Returns the tour guide where uuid = &#63; and groupId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param uuid the uuid
	 * @param groupId the group ID
	 * @return the matching tour guide, or <code>null</code> if a matching tour guide could not be found
	 */
	public static TourGuide fetchByUUID_G(String uuid, long groupId) {
		return getPersistence().fetchByUUID_G(uuid, groupId);
	}

	/**
	 * Returns the tour guide where uuid = &#63; and groupId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param uuid the uuid
	 * @param groupId the group ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching tour guide, or <code>null</code> if a matching tour guide could not be found
	 */
	public static TourGuide fetchByUUID_G(
		String uuid, long groupId, boolean useFinderCache) {

		return getPersistence().fetchByUUID_G(uuid, groupId, useFinderCache);
	}

	/**
	 * Removes the tour guide where uuid = &#63; and groupId = &#63; from the database.
	 *
	 * @param uuid the uuid
	 * @param groupId the group ID
	 * @return the tour guide that was removed
	 */
	public static TourGuide removeByUUID_G(String uuid, long groupId)
		throws com.freetours.guide.exception.NoSuchTourGuideException {

		return getPersistence().removeByUUID_G(uuid, groupId);
	}

	/**
	 * Returns the number of tour guides where uuid = &#63; and groupId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param groupId the group ID
	 * @return the number of matching tour guides
	 */
	public static int countByUUID_G(String uuid, long groupId) {
		return getPersistence().countByUUID_G(uuid, groupId);
	}

	/**
	 * Returns all the tour guides where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the matching tour guides
	 */
	public static List<TourGuide> findByUuid_C(String uuid, long companyId) {
		return getPersistence().findByUuid_C(uuid, companyId);
	}

	/**
	 * Returns a range of all the tour guides where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>TourGuideModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param start the lower bound of the range of tour guides
	 * @param end the upper bound of the range of tour guides (not inclusive)
	 * @return the range of matching tour guides
	 */
	public static List<TourGuide> findByUuid_C(
		String uuid, long companyId, int start, int end) {

		return getPersistence().findByUuid_C(uuid, companyId, start, end);
	}

	/**
	 * Returns an ordered range of all the tour guides where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>TourGuideModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param start the lower bound of the range of tour guides
	 * @param end the upper bound of the range of tour guides (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of matching tour guides
	 */
	public static List<TourGuide> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<TourGuide> orderByComparator) {

		return getPersistence().findByUuid_C(
			uuid, companyId, start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the tour guides where uuid = &#63; and companyId = &#63;.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>TourGuideModelImpl</code>.
	 * </p>
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param start the lower bound of the range of tour guides
	 * @param end the upper bound of the range of tour guides (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of matching tour guides
	 */
	public static List<TourGuide> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<TourGuide> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findByUuid_C(
			uuid, companyId, start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Returns the first tour guide in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching tour guide
	 * @throws NoSuchTourGuideException if a matching tour guide could not be found
	 */
	public static TourGuide findByUuid_C_First(
			String uuid, long companyId,
			OrderByComparator<TourGuide> orderByComparator)
		throws com.freetours.guide.exception.NoSuchTourGuideException {

		return getPersistence().findByUuid_C_First(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Returns the first tour guide in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching tour guide, or <code>null</code> if a matching tour guide could not be found
	 */
	public static TourGuide fetchByUuid_C_First(
		String uuid, long companyId,
		OrderByComparator<TourGuide> orderByComparator) {

		return getPersistence().fetchByUuid_C_First(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Returns the last tour guide in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching tour guide
	 * @throws NoSuchTourGuideException if a matching tour guide could not be found
	 */
	public static TourGuide findByUuid_C_Last(
			String uuid, long companyId,
			OrderByComparator<TourGuide> orderByComparator)
		throws com.freetours.guide.exception.NoSuchTourGuideException {

		return getPersistence().findByUuid_C_Last(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Returns the last tour guide in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching tour guide, or <code>null</code> if a matching tour guide could not be found
	 */
	public static TourGuide fetchByUuid_C_Last(
		String uuid, long companyId,
		OrderByComparator<TourGuide> orderByComparator) {

		return getPersistence().fetchByUuid_C_Last(
			uuid, companyId, orderByComparator);
	}

	/**
	 * Returns the tour guides before and after the current tour guide in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param guideId the primary key of the current tour guide
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the previous, current, and next tour guide
	 * @throws NoSuchTourGuideException if a tour guide with the primary key could not be found
	 */
	public static TourGuide[] findByUuid_C_PrevAndNext(
			long guideId, String uuid, long companyId,
			OrderByComparator<TourGuide> orderByComparator)
		throws com.freetours.guide.exception.NoSuchTourGuideException {

		return getPersistence().findByUuid_C_PrevAndNext(
			guideId, uuid, companyId, orderByComparator);
	}

	/**
	 * Removes all the tour guides where uuid = &#63; and companyId = &#63; from the database.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 */
	public static void removeByUuid_C(String uuid, long companyId) {
		getPersistence().removeByUuid_C(uuid, companyId);
	}

	/**
	 * Returns the number of tour guides where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the number of matching tour guides
	 */
	public static int countByUuid_C(String uuid, long companyId) {
		return getPersistence().countByUuid_C(uuid, companyId);
	}

	/**
	 * Caches the tour guide in the entity cache if it is enabled.
	 *
	 * @param tourGuide the tour guide
	 */
	public static void cacheResult(TourGuide tourGuide) {
		getPersistence().cacheResult(tourGuide);
	}

	/**
	 * Caches the tour guides in the entity cache if it is enabled.
	 *
	 * @param tourGuides the tour guides
	 */
	public static void cacheResult(List<TourGuide> tourGuides) {
		getPersistence().cacheResult(tourGuides);
	}

	/**
	 * Creates a new tour guide with the primary key. Does not add the tour guide to the database.
	 *
	 * @param guideId the primary key for the new tour guide
	 * @return the new tour guide
	 */
	public static TourGuide create(long guideId) {
		return getPersistence().create(guideId);
	}

	/**
	 * Removes the tour guide with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param guideId the primary key of the tour guide
	 * @return the tour guide that was removed
	 * @throws NoSuchTourGuideException if a tour guide with the primary key could not be found
	 */
	public static TourGuide remove(long guideId)
		throws com.freetours.guide.exception.NoSuchTourGuideException {

		return getPersistence().remove(guideId);
	}

	public static TourGuide updateImpl(TourGuide tourGuide) {
		return getPersistence().updateImpl(tourGuide);
	}

	/**
	 * Returns the tour guide with the primary key or throws a <code>NoSuchTourGuideException</code> if it could not be found.
	 *
	 * @param guideId the primary key of the tour guide
	 * @return the tour guide
	 * @throws NoSuchTourGuideException if a tour guide with the primary key could not be found
	 */
	public static TourGuide findByPrimaryKey(long guideId)
		throws com.freetours.guide.exception.NoSuchTourGuideException {

		return getPersistence().findByPrimaryKey(guideId);
	}

	/**
	 * Returns the tour guide with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param guideId the primary key of the tour guide
	 * @return the tour guide, or <code>null</code> if a tour guide with the primary key could not be found
	 */
	public static TourGuide fetchByPrimaryKey(long guideId) {
		return getPersistence().fetchByPrimaryKey(guideId);
	}

	/**
	 * Returns all the tour guides.
	 *
	 * @return the tour guides
	 */
	public static List<TourGuide> findAll() {
		return getPersistence().findAll();
	}

	/**
	 * Returns a range of all the tour guides.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>TourGuideModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of tour guides
	 * @param end the upper bound of the range of tour guides (not inclusive)
	 * @return the range of tour guides
	 */
	public static List<TourGuide> findAll(int start, int end) {
		return getPersistence().findAll(start, end);
	}

	/**
	 * Returns an ordered range of all the tour guides.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>TourGuideModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of tour guides
	 * @param end the upper bound of the range of tour guides (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @return the ordered range of tour guides
	 */
	public static List<TourGuide> findAll(
		int start, int end, OrderByComparator<TourGuide> orderByComparator) {

		return getPersistence().findAll(start, end, orderByComparator);
	}

	/**
	 * Returns an ordered range of all the tour guides.
	 *
	 * <p>
	 * Useful when paginating results. Returns a maximum of <code>end - start</code> instances. <code>start</code> and <code>end</code> are not primary keys, they are indexes in the result set. Thus, <code>0</code> refers to the first result in the set. Setting both <code>start</code> and <code>end</code> to <code>QueryUtil#ALL_POS</code> will return the full result set. If <code>orderByComparator</code> is specified, then the query will include the given ORDER BY logic. If <code>orderByComparator</code> is absent, then the query will include the default ORDER BY logic from <code>TourGuideModelImpl</code>.
	 * </p>
	 *
	 * @param start the lower bound of the range of tour guides
	 * @param end the upper bound of the range of tour guides (not inclusive)
	 * @param orderByComparator the comparator to order the results by (optionally <code>null</code>)
	 * @param useFinderCache whether to use the finder cache
	 * @return the ordered range of tour guides
	 */
	public static List<TourGuide> findAll(
		int start, int end, OrderByComparator<TourGuide> orderByComparator,
		boolean useFinderCache) {

		return getPersistence().findAll(
			start, end, orderByComparator, useFinderCache);
	}

	/**
	 * Removes all the tour guides from the database.
	 */
	public static void removeAll() {
		getPersistence().removeAll();
	}

	/**
	 * Returns the number of tour guides.
	 *
	 * @return the number of tour guides
	 */
	public static int countAll() {
		return getPersistence().countAll();
	}

	public static TourGuidePersistence getPersistence() {
		return _persistence;
	}

	public static void setPersistence(TourGuidePersistence persistence) {
		_persistence = persistence;
	}

	private static volatile TourGuidePersistence _persistence;

}