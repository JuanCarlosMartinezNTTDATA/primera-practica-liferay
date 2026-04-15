/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.freetours.guide.service.persistence.impl;

import com.freetours.guide.exception.NoSuchTourGuideException;
import com.freetours.guide.model.TourGuide;
import com.freetours.guide.model.TourGuideTable;
import com.freetours.guide.model.impl.TourGuideImpl;
import com.freetours.guide.model.impl.TourGuideModelImpl;
import com.freetours.guide.service.persistence.TourGuidePersistence;
import com.freetours.guide.service.persistence.TourGuideUtil;
import com.freetours.guide.service.persistence.impl.constants.TGPersistenceConstants;

import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.configuration.Configuration;
import com.liferay.portal.kernel.dao.orm.EntityCache;
import com.liferay.portal.kernel.dao.orm.FinderCache;
import com.liferay.portal.kernel.dao.orm.FinderPath;
import com.liferay.portal.kernel.dao.orm.Query;
import com.liferay.portal.kernel.dao.orm.QueryPos;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.dao.orm.SessionFactory;
import com.liferay.portal.kernel.log.Log;
import com.liferay.portal.kernel.log.LogFactoryUtil;
import com.liferay.portal.kernel.security.auth.CompanyThreadLocal;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.service.ServiceContextThreadLocal;
import com.liferay.portal.kernel.service.persistence.impl.BasePersistenceImpl;
import com.liferay.portal.kernel.util.GetterUtil;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.PropsKeys;
import com.liferay.portal.kernel.util.PropsUtil;
import com.liferay.portal.kernel.util.ProxyUtil;
import com.liferay.portal.kernel.util.SetUtil;
import com.liferay.portal.kernel.util.Validator;
import com.liferay.portal.kernel.uuid.PortalUUIDUtil;

import java.io.Serializable;

import java.lang.reflect.InvocationHandler;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

import javax.sql.DataSource;

import org.osgi.service.component.annotations.Activate;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Deactivate;
import org.osgi.service.component.annotations.Reference;

/**
 * The persistence implementation for the tour guide service.
 *
 * <p>
 * Caching information and settings can be found in <code>portal.properties</code>
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
@Component(service = TourGuidePersistence.class)
public class TourGuidePersistenceImpl
	extends BasePersistenceImpl<TourGuide> implements TourGuidePersistence {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify or reference this class directly. Always use <code>TourGuideUtil</code> to access the tour guide persistence. Modify <code>service.xml</code> and rerun ServiceBuilder to regenerate this class.
	 */
	public static final String FINDER_CLASS_NAME_ENTITY =
		TourGuideImpl.class.getName();

	public static final String FINDER_CLASS_NAME_LIST_WITH_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List1";

	public static final String FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION =
		FINDER_CLASS_NAME_ENTITY + ".List2";

	private FinderPath _finderPathWithPaginationFindAll;
	private FinderPath _finderPathWithoutPaginationFindAll;
	private FinderPath _finderPathCountAll;
	private FinderPath _finderPathWithPaginationFindByUuid;
	private FinderPath _finderPathWithoutPaginationFindByUuid;
	private FinderPath _finderPathCountByUuid;

	/**
	 * Returns all the tour guides where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the matching tour guides
	 */
	@Override
	public List<TourGuide> findByUuid(String uuid) {
		return findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
	@Override
	public List<TourGuide> findByUuid(String uuid, int start, int end) {
		return findByUuid(uuid, start, end, null);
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
	@Override
	public List<TourGuide> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<TourGuide> orderByComparator) {

		return findByUuid(uuid, start, end, orderByComparator, true);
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
	@Override
	public List<TourGuide> findByUuid(
		String uuid, int start, int end,
		OrderByComparator<TourGuide> orderByComparator,
		boolean useFinderCache) {

		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByUuid;
				finderArgs = new Object[] {uuid};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByUuid;
			finderArgs = new Object[] {uuid, start, end, orderByComparator};
		}

		List<TourGuide> list = null;

		if (useFinderCache) {
			list = (List<TourGuide>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (TourGuide tourGuide : list) {
					if (!uuid.equals(tourGuide.getUuid())) {
						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					3 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(3);
			}

			sb.append(_SQL_SELECT_TOURGUIDE_WHERE);

			boolean bindUuid = false;

			if (uuid.isEmpty()) {
				sb.append(_FINDER_COLUMN_UUID_UUID_3);
			}
			else {
				bindUuid = true;

				sb.append(_FINDER_COLUMN_UUID_UUID_2);
			}

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(TourGuideModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindUuid) {
					queryPos.add(uuid);
				}

				list = (List<TourGuide>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Returns the first tour guide in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching tour guide
	 * @throws NoSuchTourGuideException if a matching tour guide could not be found
	 */
	@Override
	public TourGuide findByUuid_First(
			String uuid, OrderByComparator<TourGuide> orderByComparator)
		throws NoSuchTourGuideException {

		TourGuide tourGuide = fetchByUuid_First(uuid, orderByComparator);

		if (tourGuide != null) {
			return tourGuide;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append("}");

		throw new NoSuchTourGuideException(sb.toString());
	}

	/**
	 * Returns the first tour guide in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching tour guide, or <code>null</code> if a matching tour guide could not be found
	 */
	@Override
	public TourGuide fetchByUuid_First(
		String uuid, OrderByComparator<TourGuide> orderByComparator) {

		List<TourGuide> list = findByUuid(uuid, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
	}

	/**
	 * Returns the last tour guide in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching tour guide
	 * @throws NoSuchTourGuideException if a matching tour guide could not be found
	 */
	@Override
	public TourGuide findByUuid_Last(
			String uuid, OrderByComparator<TourGuide> orderByComparator)
		throws NoSuchTourGuideException {

		TourGuide tourGuide = fetchByUuid_Last(uuid, orderByComparator);

		if (tourGuide != null) {
			return tourGuide;
		}

		StringBundler sb = new StringBundler(4);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append("}");

		throw new NoSuchTourGuideException(sb.toString());
	}

	/**
	 * Returns the last tour guide in the ordered set where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching tour guide, or <code>null</code> if a matching tour guide could not be found
	 */
	@Override
	public TourGuide fetchByUuid_Last(
		String uuid, OrderByComparator<TourGuide> orderByComparator) {

		int count = countByUuid(uuid);

		if (count == 0) {
			return null;
		}

		List<TourGuide> list = findByUuid(
			uuid, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public TourGuide[] findByUuid_PrevAndNext(
			long guideId, String uuid,
			OrderByComparator<TourGuide> orderByComparator)
		throws NoSuchTourGuideException {

		uuid = Objects.toString(uuid, "");

		TourGuide tourGuide = findByPrimaryKey(guideId);

		Session session = null;

		try {
			session = openSession();

			TourGuide[] array = new TourGuideImpl[3];

			array[0] = getByUuid_PrevAndNext(
				session, tourGuide, uuid, orderByComparator, true);

			array[1] = tourGuide;

			array[2] = getByUuid_PrevAndNext(
				session, tourGuide, uuid, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected TourGuide getByUuid_PrevAndNext(
		Session session, TourGuide tourGuide, String uuid,
		OrderByComparator<TourGuide> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				4 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(3);
		}

		sb.append(_SQL_SELECT_TOURGUIDE_WHERE);

		boolean bindUuid = false;

		if (uuid.isEmpty()) {
			sb.append(_FINDER_COLUMN_UUID_UUID_3);
		}
		else {
			bindUuid = true;

			sb.append(_FINDER_COLUMN_UUID_UUID_2);
		}

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(TourGuideModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindUuid) {
			queryPos.add(uuid);
		}

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(tourGuide)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<TourGuide> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the tour guides where uuid = &#63; from the database.
	 *
	 * @param uuid the uuid
	 */
	@Override
	public void removeByUuid(String uuid) {
		for (TourGuide tourGuide :
				findByUuid(uuid, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null)) {

			remove(tourGuide);
		}
	}

	/**
	 * Returns the number of tour guides where uuid = &#63;.
	 *
	 * @param uuid the uuid
	 * @return the number of matching tour guides
	 */
	@Override
	public int countByUuid(String uuid) {
		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = _finderPathCountByUuid;

		Object[] finderArgs = new Object[] {uuid};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(2);

			sb.append(_SQL_COUNT_TOURGUIDE_WHERE);

			boolean bindUuid = false;

			if (uuid.isEmpty()) {
				sb.append(_FINDER_COLUMN_UUID_UUID_3);
			}
			else {
				bindUuid = true;

				sb.append(_FINDER_COLUMN_UUID_UUID_2);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindUuid) {
					queryPos.add(uuid);
				}

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_UUID_UUID_2 =
		"tourGuide.uuid = ?";

	private static final String _FINDER_COLUMN_UUID_UUID_3 =
		"(tourGuide.uuid IS NULL OR tourGuide.uuid = '')";

	private FinderPath _finderPathFetchByUUID_G;

	/**
	 * Returns the tour guide where uuid = &#63; and groupId = &#63; or throws a <code>NoSuchTourGuideException</code> if it could not be found.
	 *
	 * @param uuid the uuid
	 * @param groupId the group ID
	 * @return the matching tour guide
	 * @throws NoSuchTourGuideException if a matching tour guide could not be found
	 */
	@Override
	public TourGuide findByUUID_G(String uuid, long groupId)
		throws NoSuchTourGuideException {

		TourGuide tourGuide = fetchByUUID_G(uuid, groupId);

		if (tourGuide == null) {
			StringBundler sb = new StringBundler(6);

			sb.append(_NO_SUCH_ENTITY_WITH_KEY);

			sb.append("uuid=");
			sb.append(uuid);

			sb.append(", groupId=");
			sb.append(groupId);

			sb.append("}");

			if (_log.isDebugEnabled()) {
				_log.debug(sb.toString());
			}

			throw new NoSuchTourGuideException(sb.toString());
		}

		return tourGuide;
	}

	/**
	 * Returns the tour guide where uuid = &#63; and groupId = &#63; or returns <code>null</code> if it could not be found. Uses the finder cache.
	 *
	 * @param uuid the uuid
	 * @param groupId the group ID
	 * @return the matching tour guide, or <code>null</code> if a matching tour guide could not be found
	 */
	@Override
	public TourGuide fetchByUUID_G(String uuid, long groupId) {
		return fetchByUUID_G(uuid, groupId, true);
	}

	/**
	 * Returns the tour guide where uuid = &#63; and groupId = &#63; or returns <code>null</code> if it could not be found, optionally using the finder cache.
	 *
	 * @param uuid the uuid
	 * @param groupId the group ID
	 * @param useFinderCache whether to use the finder cache
	 * @return the matching tour guide, or <code>null</code> if a matching tour guide could not be found
	 */
	@Override
	public TourGuide fetchByUUID_G(
		String uuid, long groupId, boolean useFinderCache) {

		uuid = Objects.toString(uuid, "");

		Object[] finderArgs = null;

		if (useFinderCache) {
			finderArgs = new Object[] {uuid, groupId};
		}

		Object result = null;

		if (useFinderCache) {
			result = finderCache.getResult(
				_finderPathFetchByUUID_G, finderArgs, this);
		}

		if (result instanceof TourGuide) {
			TourGuide tourGuide = (TourGuide)result;

			if (!Objects.equals(uuid, tourGuide.getUuid()) ||
				(groupId != tourGuide.getGroupId())) {

				result = null;
			}
		}

		if (result == null) {
			StringBundler sb = new StringBundler(4);

			sb.append(_SQL_SELECT_TOURGUIDE_WHERE);

			boolean bindUuid = false;

			if (uuid.isEmpty()) {
				sb.append(_FINDER_COLUMN_UUID_G_UUID_3);
			}
			else {
				bindUuid = true;

				sb.append(_FINDER_COLUMN_UUID_G_UUID_2);
			}

			sb.append(_FINDER_COLUMN_UUID_G_GROUPID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindUuid) {
					queryPos.add(uuid);
				}

				queryPos.add(groupId);

				List<TourGuide> list = query.list();

				if (list.isEmpty()) {
					if (useFinderCache) {
						finderCache.putResult(
							_finderPathFetchByUUID_G, finderArgs, list);
					}
				}
				else {
					TourGuide tourGuide = list.get(0);

					result = tourGuide;

					cacheResult(tourGuide);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		if (result instanceof List<?>) {
			return null;
		}
		else {
			return (TourGuide)result;
		}
	}

	/**
	 * Removes the tour guide where uuid = &#63; and groupId = &#63; from the database.
	 *
	 * @param uuid the uuid
	 * @param groupId the group ID
	 * @return the tour guide that was removed
	 */
	@Override
	public TourGuide removeByUUID_G(String uuid, long groupId)
		throws NoSuchTourGuideException {

		TourGuide tourGuide = findByUUID_G(uuid, groupId);

		return remove(tourGuide);
	}

	/**
	 * Returns the number of tour guides where uuid = &#63; and groupId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param groupId the group ID
	 * @return the number of matching tour guides
	 */
	@Override
	public int countByUUID_G(String uuid, long groupId) {
		TourGuide tourGuide = fetchByUUID_G(uuid, groupId);

		if (tourGuide == null) {
			return 0;
		}

		return 1;
	}

	private static final String _FINDER_COLUMN_UUID_G_UUID_2 =
		"tourGuide.uuid = ? AND ";

	private static final String _FINDER_COLUMN_UUID_G_UUID_3 =
		"(tourGuide.uuid IS NULL OR tourGuide.uuid = '') AND ";

	private static final String _FINDER_COLUMN_UUID_G_GROUPID_2 =
		"tourGuide.groupId = ?";

	private FinderPath _finderPathWithPaginationFindByUuid_C;
	private FinderPath _finderPathWithoutPaginationFindByUuid_C;
	private FinderPath _finderPathCountByUuid_C;

	/**
	 * Returns all the tour guides where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the matching tour guides
	 */
	@Override
	public List<TourGuide> findByUuid_C(String uuid, long companyId) {
		return findByUuid_C(
			uuid, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
	@Override
	public List<TourGuide> findByUuid_C(
		String uuid, long companyId, int start, int end) {

		return findByUuid_C(uuid, companyId, start, end, null);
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
	@Override
	public List<TourGuide> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<TourGuide> orderByComparator) {

		return findByUuid_C(
			uuid, companyId, start, end, orderByComparator, true);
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
	@Override
	public List<TourGuide> findByUuid_C(
		String uuid, long companyId, int start, int end,
		OrderByComparator<TourGuide> orderByComparator,
		boolean useFinderCache) {

		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindByUuid_C;
				finderArgs = new Object[] {uuid, companyId};
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindByUuid_C;
			finderArgs = new Object[] {
				uuid, companyId, start, end, orderByComparator
			};
		}

		List<TourGuide> list = null;

		if (useFinderCache) {
			list = (List<TourGuide>)finderCache.getResult(
				finderPath, finderArgs, this);

			if ((list != null) && !list.isEmpty()) {
				for (TourGuide tourGuide : list) {
					if (!uuid.equals(tourGuide.getUuid()) ||
						(companyId != tourGuide.getCompanyId())) {

						list = null;

						break;
					}
				}
			}
		}

		if (list == null) {
			StringBundler sb = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					4 + (orderByComparator.getOrderByFields().length * 2));
			}
			else {
				sb = new StringBundler(4);
			}

			sb.append(_SQL_SELECT_TOURGUIDE_WHERE);

			boolean bindUuid = false;

			if (uuid.isEmpty()) {
				sb.append(_FINDER_COLUMN_UUID_C_UUID_3);
			}
			else {
				bindUuid = true;

				sb.append(_FINDER_COLUMN_UUID_C_UUID_2);
			}

			sb.append(_FINDER_COLUMN_UUID_C_COMPANYID_2);

			if (orderByComparator != null) {
				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);
			}
			else {
				sb.append(TourGuideModelImpl.ORDER_BY_JPQL);
			}

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindUuid) {
					queryPos.add(uuid);
				}

				queryPos.add(companyId);

				list = (List<TourGuide>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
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
	@Override
	public TourGuide findByUuid_C_First(
			String uuid, long companyId,
			OrderByComparator<TourGuide> orderByComparator)
		throws NoSuchTourGuideException {

		TourGuide tourGuide = fetchByUuid_C_First(
			uuid, companyId, orderByComparator);

		if (tourGuide != null) {
			return tourGuide;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append(", companyId=");
		sb.append(companyId);

		sb.append("}");

		throw new NoSuchTourGuideException(sb.toString());
	}

	/**
	 * Returns the first tour guide in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the first matching tour guide, or <code>null</code> if a matching tour guide could not be found
	 */
	@Override
	public TourGuide fetchByUuid_C_First(
		String uuid, long companyId,
		OrderByComparator<TourGuide> orderByComparator) {

		List<TourGuide> list = findByUuid_C(
			uuid, companyId, 0, 1, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public TourGuide findByUuid_C_Last(
			String uuid, long companyId,
			OrderByComparator<TourGuide> orderByComparator)
		throws NoSuchTourGuideException {

		TourGuide tourGuide = fetchByUuid_C_Last(
			uuid, companyId, orderByComparator);

		if (tourGuide != null) {
			return tourGuide;
		}

		StringBundler sb = new StringBundler(6);

		sb.append(_NO_SUCH_ENTITY_WITH_KEY);

		sb.append("uuid=");
		sb.append(uuid);

		sb.append(", companyId=");
		sb.append(companyId);

		sb.append("}");

		throw new NoSuchTourGuideException(sb.toString());
	}

	/**
	 * Returns the last tour guide in the ordered set where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @param orderByComparator the comparator to order the set by (optionally <code>null</code>)
	 * @return the last matching tour guide, or <code>null</code> if a matching tour guide could not be found
	 */
	@Override
	public TourGuide fetchByUuid_C_Last(
		String uuid, long companyId,
		OrderByComparator<TourGuide> orderByComparator) {

		int count = countByUuid_C(uuid, companyId);

		if (count == 0) {
			return null;
		}

		List<TourGuide> list = findByUuid_C(
			uuid, companyId, count - 1, count, orderByComparator);

		if (!list.isEmpty()) {
			return list.get(0);
		}

		return null;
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
	@Override
	public TourGuide[] findByUuid_C_PrevAndNext(
			long guideId, String uuid, long companyId,
			OrderByComparator<TourGuide> orderByComparator)
		throws NoSuchTourGuideException {

		uuid = Objects.toString(uuid, "");

		TourGuide tourGuide = findByPrimaryKey(guideId);

		Session session = null;

		try {
			session = openSession();

			TourGuide[] array = new TourGuideImpl[3];

			array[0] = getByUuid_C_PrevAndNext(
				session, tourGuide, uuid, companyId, orderByComparator, true);

			array[1] = tourGuide;

			array[2] = getByUuid_C_PrevAndNext(
				session, tourGuide, uuid, companyId, orderByComparator, false);

			return array;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	protected TourGuide getByUuid_C_PrevAndNext(
		Session session, TourGuide tourGuide, String uuid, long companyId,
		OrderByComparator<TourGuide> orderByComparator, boolean previous) {

		StringBundler sb = null;

		if (orderByComparator != null) {
			sb = new StringBundler(
				5 + (orderByComparator.getOrderByConditionFields().length * 3) +
					(orderByComparator.getOrderByFields().length * 3));
		}
		else {
			sb = new StringBundler(4);
		}

		sb.append(_SQL_SELECT_TOURGUIDE_WHERE);

		boolean bindUuid = false;

		if (uuid.isEmpty()) {
			sb.append(_FINDER_COLUMN_UUID_C_UUID_3);
		}
		else {
			bindUuid = true;

			sb.append(_FINDER_COLUMN_UUID_C_UUID_2);
		}

		sb.append(_FINDER_COLUMN_UUID_C_COMPANYID_2);

		if (orderByComparator != null) {
			String[] orderByConditionFields =
				orderByComparator.getOrderByConditionFields();

			if (orderByConditionFields.length > 0) {
				sb.append(WHERE_AND);
			}

			for (int i = 0; i < orderByConditionFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByConditionFields[i]);

				if ((i + 1) < orderByConditionFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN_HAS_NEXT);
					}
					else {
						sb.append(WHERE_LESSER_THAN_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(WHERE_GREATER_THAN);
					}
					else {
						sb.append(WHERE_LESSER_THAN);
					}
				}
			}

			sb.append(ORDER_BY_CLAUSE);

			String[] orderByFields = orderByComparator.getOrderByFields();

			for (int i = 0; i < orderByFields.length; i++) {
				sb.append(_ORDER_BY_ENTITY_ALIAS);
				sb.append(orderByFields[i]);

				if ((i + 1) < orderByFields.length) {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC_HAS_NEXT);
					}
					else {
						sb.append(ORDER_BY_DESC_HAS_NEXT);
					}
				}
				else {
					if (orderByComparator.isAscending() ^ previous) {
						sb.append(ORDER_BY_ASC);
					}
					else {
						sb.append(ORDER_BY_DESC);
					}
				}
			}
		}
		else {
			sb.append(TourGuideModelImpl.ORDER_BY_JPQL);
		}

		String sql = sb.toString();

		Query query = session.createQuery(sql);

		query.setFirstResult(0);
		query.setMaxResults(2);

		QueryPos queryPos = QueryPos.getInstance(query);

		if (bindUuid) {
			queryPos.add(uuid);
		}

		queryPos.add(companyId);

		if (orderByComparator != null) {
			for (Object orderByConditionValue :
					orderByComparator.getOrderByConditionValues(tourGuide)) {

				queryPos.add(orderByConditionValue);
			}
		}

		List<TourGuide> list = query.list();

		if (list.size() == 2) {
			return list.get(1);
		}
		else {
			return null;
		}
	}

	/**
	 * Removes all the tour guides where uuid = &#63; and companyId = &#63; from the database.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 */
	@Override
	public void removeByUuid_C(String uuid, long companyId) {
		for (TourGuide tourGuide :
				findByUuid_C(
					uuid, companyId, QueryUtil.ALL_POS, QueryUtil.ALL_POS,
					null)) {

			remove(tourGuide);
		}
	}

	/**
	 * Returns the number of tour guides where uuid = &#63; and companyId = &#63;.
	 *
	 * @param uuid the uuid
	 * @param companyId the company ID
	 * @return the number of matching tour guides
	 */
	@Override
	public int countByUuid_C(String uuid, long companyId) {
		uuid = Objects.toString(uuid, "");

		FinderPath finderPath = _finderPathCountByUuid_C;

		Object[] finderArgs = new Object[] {uuid, companyId};

		Long count = (Long)finderCache.getResult(finderPath, finderArgs, this);

		if (count == null) {
			StringBundler sb = new StringBundler(3);

			sb.append(_SQL_COUNT_TOURGUIDE_WHERE);

			boolean bindUuid = false;

			if (uuid.isEmpty()) {
				sb.append(_FINDER_COLUMN_UUID_C_UUID_3);
			}
			else {
				bindUuid = true;

				sb.append(_FINDER_COLUMN_UUID_C_UUID_2);
			}

			sb.append(_FINDER_COLUMN_UUID_C_COMPANYID_2);

			String sql = sb.toString();

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				QueryPos queryPos = QueryPos.getInstance(query);

				if (bindUuid) {
					queryPos.add(uuid);
				}

				queryPos.add(companyId);

				count = (Long)query.uniqueResult();

				finderCache.putResult(finderPath, finderArgs, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	private static final String _FINDER_COLUMN_UUID_C_UUID_2 =
		"tourGuide.uuid = ? AND ";

	private static final String _FINDER_COLUMN_UUID_C_UUID_3 =
		"(tourGuide.uuid IS NULL OR tourGuide.uuid = '') AND ";

	private static final String _FINDER_COLUMN_UUID_C_COMPANYID_2 =
		"tourGuide.companyId = ?";

	public TourGuidePersistenceImpl() {
		Map<String, String> dbColumnNames = new HashMap<String, String>();

		dbColumnNames.put("uuid", "uuid_");

		setDBColumnNames(dbColumnNames);

		setModelClass(TourGuide.class);

		setModelImplClass(TourGuideImpl.class);
		setModelPKClass(long.class);

		setTable(TourGuideTable.INSTANCE);
	}

	/**
	 * Caches the tour guide in the entity cache if it is enabled.
	 *
	 * @param tourGuide the tour guide
	 */
	@Override
	public void cacheResult(TourGuide tourGuide) {
		entityCache.putResult(
			TourGuideImpl.class, tourGuide.getPrimaryKey(), tourGuide);

		finderCache.putResult(
			_finderPathFetchByUUID_G,
			new Object[] {tourGuide.getUuid(), tourGuide.getGroupId()},
			tourGuide);
	}

	private int _valueObjectFinderCacheListThreshold;

	/**
	 * Caches the tour guides in the entity cache if it is enabled.
	 *
	 * @param tourGuides the tour guides
	 */
	@Override
	public void cacheResult(List<TourGuide> tourGuides) {
		if ((_valueObjectFinderCacheListThreshold == 0) ||
			((_valueObjectFinderCacheListThreshold > 0) &&
			 (tourGuides.size() > _valueObjectFinderCacheListThreshold))) {

			return;
		}

		for (TourGuide tourGuide : tourGuides) {
			if (entityCache.getResult(
					TourGuideImpl.class, tourGuide.getPrimaryKey()) == null) {

				cacheResult(tourGuide);
			}
		}
	}

	/**
	 * Clears the cache for all tour guides.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache() {
		entityCache.clearCache(TourGuideImpl.class);

		finderCache.clearCache(TourGuideImpl.class);
	}

	/**
	 * Clears the cache for the tour guide.
	 *
	 * <p>
	 * The <code>EntityCache</code> and <code>FinderCache</code> are both cleared by this method.
	 * </p>
	 */
	@Override
	public void clearCache(TourGuide tourGuide) {
		entityCache.removeResult(TourGuideImpl.class, tourGuide);
	}

	@Override
	public void clearCache(List<TourGuide> tourGuides) {
		for (TourGuide tourGuide : tourGuides) {
			entityCache.removeResult(TourGuideImpl.class, tourGuide);
		}
	}

	@Override
	public void clearCache(Set<Serializable> primaryKeys) {
		finderCache.clearCache(TourGuideImpl.class);

		for (Serializable primaryKey : primaryKeys) {
			entityCache.removeResult(TourGuideImpl.class, primaryKey);
		}
	}

	protected void cacheUniqueFindersCache(
		TourGuideModelImpl tourGuideModelImpl) {

		Object[] args = new Object[] {
			tourGuideModelImpl.getUuid(), tourGuideModelImpl.getGroupId()
		};

		finderCache.putResult(
			_finderPathFetchByUUID_G, args, tourGuideModelImpl);
	}

	/**
	 * Creates a new tour guide with the primary key. Does not add the tour guide to the database.
	 *
	 * @param guideId the primary key for the new tour guide
	 * @return the new tour guide
	 */
	@Override
	public TourGuide create(long guideId) {
		TourGuide tourGuide = new TourGuideImpl();

		tourGuide.setNew(true);
		tourGuide.setPrimaryKey(guideId);

		String uuid = PortalUUIDUtil.generate();

		tourGuide.setUuid(uuid);

		tourGuide.setCompanyId(CompanyThreadLocal.getCompanyId());

		return tourGuide;
	}

	/**
	 * Removes the tour guide with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param guideId the primary key of the tour guide
	 * @return the tour guide that was removed
	 * @throws NoSuchTourGuideException if a tour guide with the primary key could not be found
	 */
	@Override
	public TourGuide remove(long guideId) throws NoSuchTourGuideException {
		return remove((Serializable)guideId);
	}

	/**
	 * Removes the tour guide with the primary key from the database. Also notifies the appropriate model listeners.
	 *
	 * @param primaryKey the primary key of the tour guide
	 * @return the tour guide that was removed
	 * @throws NoSuchTourGuideException if a tour guide with the primary key could not be found
	 */
	@Override
	public TourGuide remove(Serializable primaryKey)
		throws NoSuchTourGuideException {

		Session session = null;

		try {
			session = openSession();

			TourGuide tourGuide = (TourGuide)session.get(
				TourGuideImpl.class, primaryKey);

			if (tourGuide == null) {
				if (_log.isDebugEnabled()) {
					_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
				}

				throw new NoSuchTourGuideException(
					_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			return remove(tourGuide);
		}
		catch (NoSuchTourGuideException noSuchEntityException) {
			throw noSuchEntityException;
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}
	}

	@Override
	protected TourGuide removeImpl(TourGuide tourGuide) {
		Session session = null;

		try {
			session = openSession();

			if (!session.contains(tourGuide)) {
				tourGuide = (TourGuide)session.get(
					TourGuideImpl.class, tourGuide.getPrimaryKeyObj());
			}

			if (tourGuide != null) {
				session.delete(tourGuide);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		if (tourGuide != null) {
			clearCache(tourGuide);
		}

		return tourGuide;
	}

	@Override
	public TourGuide updateImpl(TourGuide tourGuide) {
		boolean isNew = tourGuide.isNew();

		if (!(tourGuide instanceof TourGuideModelImpl)) {
			InvocationHandler invocationHandler = null;

			if (ProxyUtil.isProxyClass(tourGuide.getClass())) {
				invocationHandler = ProxyUtil.getInvocationHandler(tourGuide);

				throw new IllegalArgumentException(
					"Implement ModelWrapper in tourGuide proxy " +
						invocationHandler.getClass());
			}

			throw new IllegalArgumentException(
				"Implement ModelWrapper in custom TourGuide implementation " +
					tourGuide.getClass());
		}

		TourGuideModelImpl tourGuideModelImpl = (TourGuideModelImpl)tourGuide;

		if (Validator.isNull(tourGuide.getUuid())) {
			String uuid = PortalUUIDUtil.generate();

			tourGuide.setUuid(uuid);
		}

		ServiceContext serviceContext =
			ServiceContextThreadLocal.getServiceContext();

		Date date = new Date();

		if (isNew && (tourGuide.getCreateDate() == null)) {
			if (serviceContext == null) {
				tourGuide.setCreateDate(date);
			}
			else {
				tourGuide.setCreateDate(serviceContext.getCreateDate(date));
			}
		}

		if (!tourGuideModelImpl.hasSetModifiedDate()) {
			if (serviceContext == null) {
				tourGuide.setModifiedDate(date);
			}
			else {
				tourGuide.setModifiedDate(serviceContext.getModifiedDate(date));
			}
		}

		Session session = null;

		try {
			session = openSession();

			if (isNew) {
				session.save(tourGuide);
			}
			else {
				tourGuide = (TourGuide)session.merge(tourGuide);
			}
		}
		catch (Exception exception) {
			throw processException(exception);
		}
		finally {
			closeSession(session);
		}

		entityCache.putResult(
			TourGuideImpl.class, tourGuideModelImpl, false, true);

		cacheUniqueFindersCache(tourGuideModelImpl);

		if (isNew) {
			tourGuide.setNew(false);
		}

		tourGuide.resetOriginalValues();

		return tourGuide;
	}

	/**
	 * Returns the tour guide with the primary key or throws a <code>com.liferay.portal.kernel.exception.NoSuchModelException</code> if it could not be found.
	 *
	 * @param primaryKey the primary key of the tour guide
	 * @return the tour guide
	 * @throws NoSuchTourGuideException if a tour guide with the primary key could not be found
	 */
	@Override
	public TourGuide findByPrimaryKey(Serializable primaryKey)
		throws NoSuchTourGuideException {

		TourGuide tourGuide = fetchByPrimaryKey(primaryKey);

		if (tourGuide == null) {
			if (_log.isDebugEnabled()) {
				_log.debug(_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
			}

			throw new NoSuchTourGuideException(
				_NO_SUCH_ENTITY_WITH_PRIMARY_KEY + primaryKey);
		}

		return tourGuide;
	}

	/**
	 * Returns the tour guide with the primary key or throws a <code>NoSuchTourGuideException</code> if it could not be found.
	 *
	 * @param guideId the primary key of the tour guide
	 * @return the tour guide
	 * @throws NoSuchTourGuideException if a tour guide with the primary key could not be found
	 */
	@Override
	public TourGuide findByPrimaryKey(long guideId)
		throws NoSuchTourGuideException {

		return findByPrimaryKey((Serializable)guideId);
	}

	/**
	 * Returns the tour guide with the primary key or returns <code>null</code> if it could not be found.
	 *
	 * @param guideId the primary key of the tour guide
	 * @return the tour guide, or <code>null</code> if a tour guide with the primary key could not be found
	 */
	@Override
	public TourGuide fetchByPrimaryKey(long guideId) {
		return fetchByPrimaryKey((Serializable)guideId);
	}

	/**
	 * Returns all the tour guides.
	 *
	 * @return the tour guides
	 */
	@Override
	public List<TourGuide> findAll() {
		return findAll(QueryUtil.ALL_POS, QueryUtil.ALL_POS, null);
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
	@Override
	public List<TourGuide> findAll(int start, int end) {
		return findAll(start, end, null);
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
	@Override
	public List<TourGuide> findAll(
		int start, int end, OrderByComparator<TourGuide> orderByComparator) {

		return findAll(start, end, orderByComparator, true);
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
	@Override
	public List<TourGuide> findAll(
		int start, int end, OrderByComparator<TourGuide> orderByComparator,
		boolean useFinderCache) {

		FinderPath finderPath = null;
		Object[] finderArgs = null;

		if ((start == QueryUtil.ALL_POS) && (end == QueryUtil.ALL_POS) &&
			(orderByComparator == null)) {

			if (useFinderCache) {
				finderPath = _finderPathWithoutPaginationFindAll;
				finderArgs = FINDER_ARGS_EMPTY;
			}
		}
		else if (useFinderCache) {
			finderPath = _finderPathWithPaginationFindAll;
			finderArgs = new Object[] {start, end, orderByComparator};
		}

		List<TourGuide> list = null;

		if (useFinderCache) {
			list = (List<TourGuide>)finderCache.getResult(
				finderPath, finderArgs, this);
		}

		if (list == null) {
			StringBundler sb = null;
			String sql = null;

			if (orderByComparator != null) {
				sb = new StringBundler(
					2 + (orderByComparator.getOrderByFields().length * 2));

				sb.append(_SQL_SELECT_TOURGUIDE);

				appendOrderByComparator(
					sb, _ORDER_BY_ENTITY_ALIAS, orderByComparator);

				sql = sb.toString();
			}
			else {
				sql = _SQL_SELECT_TOURGUIDE;

				sql = sql.concat(TourGuideModelImpl.ORDER_BY_JPQL);
			}

			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(sql);

				list = (List<TourGuide>)QueryUtil.list(
					query, getDialect(), start, end);

				cacheResult(list);

				if (useFinderCache) {
					finderCache.putResult(finderPath, finderArgs, list);
				}
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return list;
	}

	/**
	 * Removes all the tour guides from the database.
	 *
	 */
	@Override
	public void removeAll() {
		for (TourGuide tourGuide : findAll()) {
			remove(tourGuide);
		}
	}

	/**
	 * Returns the number of tour guides.
	 *
	 * @return the number of tour guides
	 */
	@Override
	public int countAll() {
		Long count = (Long)finderCache.getResult(
			_finderPathCountAll, FINDER_ARGS_EMPTY, this);

		if (count == null) {
			Session session = null;

			try {
				session = openSession();

				Query query = session.createQuery(_SQL_COUNT_TOURGUIDE);

				count = (Long)query.uniqueResult();

				finderCache.putResult(
					_finderPathCountAll, FINDER_ARGS_EMPTY, count);
			}
			catch (Exception exception) {
				throw processException(exception);
			}
			finally {
				closeSession(session);
			}
		}

		return count.intValue();
	}

	@Override
	public Set<String> getBadColumnNames() {
		return _badColumnNames;
	}

	@Override
	protected EntityCache getEntityCache() {
		return entityCache;
	}

	@Override
	protected String getPKDBName() {
		return "guideId";
	}

	@Override
	protected String getSelectSQL() {
		return _SQL_SELECT_TOURGUIDE;
	}

	@Override
	protected Map<String, Integer> getTableColumnsMap() {
		return TourGuideModelImpl.TABLE_COLUMNS_MAP;
	}

	/**
	 * Initializes the tour guide persistence.
	 */
	@Activate
	public void activate() {
		_valueObjectFinderCacheListThreshold = GetterUtil.getInteger(
			PropsUtil.get(PropsKeys.VALUE_OBJECT_FINDER_CACHE_LIST_THRESHOLD));

		_finderPathWithPaginationFindAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathWithoutPaginationFindAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findAll", new String[0],
			new String[0], true);

		_finderPathCountAll = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countAll",
			new String[0], new String[0], false);

		_finderPathWithPaginationFindByUuid = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByUuid",
			new String[] {
				String.class.getName(), Integer.class.getName(),
				Integer.class.getName(), OrderByComparator.class.getName()
			},
			new String[] {"uuid_"}, true);

		_finderPathWithoutPaginationFindByUuid = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByUuid",
			new String[] {String.class.getName()}, new String[] {"uuid_"},
			true);

		_finderPathCountByUuid = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByUuid",
			new String[] {String.class.getName()}, new String[] {"uuid_"},
			false);

		_finderPathFetchByUUID_G = new FinderPath(
			FINDER_CLASS_NAME_ENTITY, "fetchByUUID_G",
			new String[] {String.class.getName(), Long.class.getName()},
			new String[] {"uuid_", "groupId"}, true);

		_finderPathWithPaginationFindByUuid_C = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITH_PAGINATION, "findByUuid_C",
			new String[] {
				String.class.getName(), Long.class.getName(),
				Integer.class.getName(), Integer.class.getName(),
				OrderByComparator.class.getName()
			},
			new String[] {"uuid_", "companyId"}, true);

		_finderPathWithoutPaginationFindByUuid_C = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "findByUuid_C",
			new String[] {String.class.getName(), Long.class.getName()},
			new String[] {"uuid_", "companyId"}, true);

		_finderPathCountByUuid_C = new FinderPath(
			FINDER_CLASS_NAME_LIST_WITHOUT_PAGINATION, "countByUuid_C",
			new String[] {String.class.getName(), Long.class.getName()},
			new String[] {"uuid_", "companyId"}, false);

		TourGuideUtil.setPersistence(this);
	}

	@Deactivate
	public void deactivate() {
		TourGuideUtil.setPersistence(null);

		entityCache.removeCache(TourGuideImpl.class.getName());
	}

	@Override
	@Reference(
		target = TGPersistenceConstants.SERVICE_CONFIGURATION_FILTER,
		unbind = "-"
	)
	public void setConfiguration(Configuration configuration) {
	}

	@Override
	@Reference(
		target = TGPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setDataSource(DataSource dataSource) {
		super.setDataSource(dataSource);
	}

	@Override
	@Reference(
		target = TGPersistenceConstants.ORIGIN_BUNDLE_SYMBOLIC_NAME_FILTER,
		unbind = "-"
	)
	public void setSessionFactory(SessionFactory sessionFactory) {
		super.setSessionFactory(sessionFactory);
	}

	@Reference
	protected EntityCache entityCache;

	@Reference
	protected FinderCache finderCache;

	private static final String _SQL_SELECT_TOURGUIDE =
		"SELECT tourGuide FROM TourGuide tourGuide";

	private static final String _SQL_SELECT_TOURGUIDE_WHERE =
		"SELECT tourGuide FROM TourGuide tourGuide WHERE ";

	private static final String _SQL_COUNT_TOURGUIDE =
		"SELECT COUNT(tourGuide) FROM TourGuide tourGuide";

	private static final String _SQL_COUNT_TOURGUIDE_WHERE =
		"SELECT COUNT(tourGuide) FROM TourGuide tourGuide WHERE ";

	private static final String _ORDER_BY_ENTITY_ALIAS = "tourGuide.";

	private static final String _NO_SUCH_ENTITY_WITH_PRIMARY_KEY =
		"No TourGuide exists with the primary key ";

	private static final String _NO_SUCH_ENTITY_WITH_KEY =
		"No TourGuide exists with the key {";

	private static final Log _log = LogFactoryUtil.getLog(
		TourGuidePersistenceImpl.class);

	private static final Set<String> _badColumnNames = SetUtil.fromArray(
		new String[] {"uuid"});

	@Override
	protected FinderCache getFinderCache() {
		return finderCache;
	}

}