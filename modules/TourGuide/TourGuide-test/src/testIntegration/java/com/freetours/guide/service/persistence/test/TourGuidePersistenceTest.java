/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.freetours.guide.service.persistence.test;

import com.freetours.guide.exception.NoSuchTourGuideException;
import com.freetours.guide.model.TourGuide;
import com.freetours.guide.service.TourGuideLocalServiceUtil;
import com.freetours.guide.service.persistence.TourGuidePersistence;
import com.freetours.guide.service.persistence.TourGuideUtil;

import com.liferay.arquillian.extension.junit.bridge.junit.Arquillian;
import com.liferay.portal.kernel.dao.orm.ActionableDynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQuery;
import com.liferay.portal.kernel.dao.orm.DynamicQueryFactoryUtil;
import com.liferay.portal.kernel.dao.orm.ProjectionFactoryUtil;
import com.liferay.portal.kernel.dao.orm.QueryUtil;
import com.liferay.portal.kernel.dao.orm.RestrictionsFactoryUtil;
import com.liferay.portal.kernel.dao.orm.Session;
import com.liferay.portal.kernel.test.AssertUtils;
import com.liferay.portal.kernel.test.ReflectionTestUtil;
import com.liferay.portal.kernel.test.rule.AggregateTestRule;
import com.liferay.portal.kernel.test.util.RandomTestUtil;
import com.liferay.portal.kernel.transaction.Propagation;
import com.liferay.portal.kernel.util.IntegerWrapper;
import com.liferay.portal.kernel.util.OrderByComparator;
import com.liferay.portal.kernel.util.OrderByComparatorFactoryUtil;
import com.liferay.portal.kernel.util.Time;
import com.liferay.portal.test.rule.LiferayIntegrationTestRule;
import com.liferay.portal.test.rule.PersistenceTestRule;
import com.liferay.portal.test.rule.TransactionalTestRule;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.ClassRule;
import org.junit.Rule;
import org.junit.Test;
import org.junit.runner.RunWith;

/**
 * @generated
 */
@RunWith(Arquillian.class)
public class TourGuidePersistenceTest {

	@ClassRule
	@Rule
	public static final AggregateTestRule aggregateTestRule =
		new AggregateTestRule(
			new LiferayIntegrationTestRule(), PersistenceTestRule.INSTANCE,
			new TransactionalTestRule(
				Propagation.REQUIRED, "com.freetours.guide.service"));

	@Before
	public void setUp() {
		_persistence = TourGuideUtil.getPersistence();

		Class<?> clazz = _persistence.getClass();

		_dynamicQueryClassLoader = clazz.getClassLoader();
	}

	@After
	public void tearDown() throws Exception {
		Iterator<TourGuide> iterator = _tourGuides.iterator();

		while (iterator.hasNext()) {
			_persistence.remove(iterator.next());

			iterator.remove();
		}
	}

	@Test
	public void testCreate() throws Exception {
		long pk = RandomTestUtil.nextLong();

		TourGuide tourGuide = _persistence.create(pk);

		Assert.assertNotNull(tourGuide);

		Assert.assertEquals(tourGuide.getPrimaryKey(), pk);
	}

	@Test
	public void testRemove() throws Exception {
		TourGuide newTourGuide = addTourGuide();

		_persistence.remove(newTourGuide);

		TourGuide existingTourGuide = _persistence.fetchByPrimaryKey(
			newTourGuide.getPrimaryKey());

		Assert.assertNull(existingTourGuide);
	}

	@Test
	public void testUpdateNew() throws Exception {
		addTourGuide();
	}

	@Test
	public void testUpdateExisting() throws Exception {
		long pk = RandomTestUtil.nextLong();

		TourGuide newTourGuide = _persistence.create(pk);

		newTourGuide.setUuid(RandomTestUtil.randomString());

		newTourGuide.setGroupId(RandomTestUtil.nextLong());

		newTourGuide.setCompanyId(RandomTestUtil.nextLong());

		newTourGuide.setUserId(RandomTestUtil.nextLong());

		newTourGuide.setUserName(RandomTestUtil.randomString());

		newTourGuide.setCreateDate(RandomTestUtil.nextDate());

		newTourGuide.setModifiedDate(RandomTestUtil.nextDate());

		newTourGuide.setName(RandomTestUtil.randomString());

		newTourGuide.setEmail(RandomTestUtil.randomString());

		newTourGuide.setPhoneNumber(RandomTestUtil.randomString());

		newTourGuide.setLanguages(RandomTestUtil.randomString());

		newTourGuide.setBiography(RandomTestUtil.randomString());

		newTourGuide.setRating(RandomTestUtil.nextDouble());

		newTourGuide.setHireDate(RandomTestUtil.nextDate());

		newTourGuide.setIsActive(RandomTestUtil.randomBoolean());

		_tourGuides.add(_persistence.update(newTourGuide));

		TourGuide existingTourGuide = _persistence.findByPrimaryKey(
			newTourGuide.getPrimaryKey());

		Assert.assertEquals(
			existingTourGuide.getUuid(), newTourGuide.getUuid());
		Assert.assertEquals(
			existingTourGuide.getGuideId(), newTourGuide.getGuideId());
		Assert.assertEquals(
			existingTourGuide.getGroupId(), newTourGuide.getGroupId());
		Assert.assertEquals(
			existingTourGuide.getCompanyId(), newTourGuide.getCompanyId());
		Assert.assertEquals(
			existingTourGuide.getUserId(), newTourGuide.getUserId());
		Assert.assertEquals(
			existingTourGuide.getUserName(), newTourGuide.getUserName());
		Assert.assertEquals(
			Time.getShortTimestamp(existingTourGuide.getCreateDate()),
			Time.getShortTimestamp(newTourGuide.getCreateDate()));
		Assert.assertEquals(
			Time.getShortTimestamp(existingTourGuide.getModifiedDate()),
			Time.getShortTimestamp(newTourGuide.getModifiedDate()));
		Assert.assertEquals(
			existingTourGuide.getName(), newTourGuide.getName());
		Assert.assertEquals(
			existingTourGuide.getEmail(), newTourGuide.getEmail());
		Assert.assertEquals(
			existingTourGuide.getPhoneNumber(), newTourGuide.getPhoneNumber());
		Assert.assertEquals(
			existingTourGuide.getLanguages(), newTourGuide.getLanguages());
		Assert.assertEquals(
			existingTourGuide.getBiography(), newTourGuide.getBiography());
		AssertUtils.assertEquals(
			existingTourGuide.getRating(), newTourGuide.getRating());
		Assert.assertEquals(
			Time.getShortTimestamp(existingTourGuide.getHireDate()),
			Time.getShortTimestamp(newTourGuide.getHireDate()));
		Assert.assertEquals(
			existingTourGuide.isIsActive(), newTourGuide.isIsActive());
	}

	@Test
	public void testCountByUuid() throws Exception {
		_persistence.countByUuid("");

		_persistence.countByUuid("null");

		_persistence.countByUuid((String)null);
	}

	@Test
	public void testCountByUUID_G() throws Exception {
		_persistence.countByUUID_G("", RandomTestUtil.nextLong());

		_persistence.countByUUID_G("null", 0L);

		_persistence.countByUUID_G((String)null, 0L);
	}

	@Test
	public void testCountByUuid_C() throws Exception {
		_persistence.countByUuid_C("", RandomTestUtil.nextLong());

		_persistence.countByUuid_C("null", 0L);

		_persistence.countByUuid_C((String)null, 0L);
	}

	@Test
	public void testFindByPrimaryKeyExisting() throws Exception {
		TourGuide newTourGuide = addTourGuide();

		TourGuide existingTourGuide = _persistence.findByPrimaryKey(
			newTourGuide.getPrimaryKey());

		Assert.assertEquals(existingTourGuide, newTourGuide);
	}

	@Test(expected = NoSuchTourGuideException.class)
	public void testFindByPrimaryKeyMissing() throws Exception {
		long pk = RandomTestUtil.nextLong();

		_persistence.findByPrimaryKey(pk);
	}

	@Test
	public void testFindAll() throws Exception {
		_persistence.findAll(
			QueryUtil.ALL_POS, QueryUtil.ALL_POS, getOrderByComparator());
	}

	protected OrderByComparator<TourGuide> getOrderByComparator() {
		return OrderByComparatorFactoryUtil.create(
			"TG_TourGuide", "uuid", true, "guideId", true, "groupId", true,
			"companyId", true, "userId", true, "userName", true, "createDate",
			true, "modifiedDate", true, "name", true, "email", true,
			"phoneNumber", true, "languages", true, "biography", true, "rating",
			true, "hireDate", true, "isActive", true);
	}

	@Test
	public void testFetchByPrimaryKeyExisting() throws Exception {
		TourGuide newTourGuide = addTourGuide();

		TourGuide existingTourGuide = _persistence.fetchByPrimaryKey(
			newTourGuide.getPrimaryKey());

		Assert.assertEquals(existingTourGuide, newTourGuide);
	}

	@Test
	public void testFetchByPrimaryKeyMissing() throws Exception {
		long pk = RandomTestUtil.nextLong();

		TourGuide missingTourGuide = _persistence.fetchByPrimaryKey(pk);

		Assert.assertNull(missingTourGuide);
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereAllPrimaryKeysExist()
		throws Exception {

		TourGuide newTourGuide1 = addTourGuide();
		TourGuide newTourGuide2 = addTourGuide();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newTourGuide1.getPrimaryKey());
		primaryKeys.add(newTourGuide2.getPrimaryKey());

		Map<Serializable, TourGuide> tourGuides =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertEquals(2, tourGuides.size());
		Assert.assertEquals(
			newTourGuide1, tourGuides.get(newTourGuide1.getPrimaryKey()));
		Assert.assertEquals(
			newTourGuide2, tourGuides.get(newTourGuide2.getPrimaryKey()));
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereNoPrimaryKeysExist()
		throws Exception {

		long pk1 = RandomTestUtil.nextLong();

		long pk2 = RandomTestUtil.nextLong();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(pk1);
		primaryKeys.add(pk2);

		Map<Serializable, TourGuide> tourGuides =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertTrue(tourGuides.isEmpty());
	}

	@Test
	public void testFetchByPrimaryKeysWithMultiplePrimaryKeysWhereSomePrimaryKeysExist()
		throws Exception {

		TourGuide newTourGuide = addTourGuide();

		long pk = RandomTestUtil.nextLong();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newTourGuide.getPrimaryKey());
		primaryKeys.add(pk);

		Map<Serializable, TourGuide> tourGuides =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertEquals(1, tourGuides.size());
		Assert.assertEquals(
			newTourGuide, tourGuides.get(newTourGuide.getPrimaryKey()));
	}

	@Test
	public void testFetchByPrimaryKeysWithNoPrimaryKeys() throws Exception {
		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		Map<Serializable, TourGuide> tourGuides =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertTrue(tourGuides.isEmpty());
	}

	@Test
	public void testFetchByPrimaryKeysWithOnePrimaryKey() throws Exception {
		TourGuide newTourGuide = addTourGuide();

		Set<Serializable> primaryKeys = new HashSet<Serializable>();

		primaryKeys.add(newTourGuide.getPrimaryKey());

		Map<Serializable, TourGuide> tourGuides =
			_persistence.fetchByPrimaryKeys(primaryKeys);

		Assert.assertEquals(1, tourGuides.size());
		Assert.assertEquals(
			newTourGuide, tourGuides.get(newTourGuide.getPrimaryKey()));
	}

	@Test
	public void testActionableDynamicQuery() throws Exception {
		final IntegerWrapper count = new IntegerWrapper();

		ActionableDynamicQuery actionableDynamicQuery =
			TourGuideLocalServiceUtil.getActionableDynamicQuery();

		actionableDynamicQuery.setPerformActionMethod(
			new ActionableDynamicQuery.PerformActionMethod<TourGuide>() {

				@Override
				public void performAction(TourGuide tourGuide) {
					Assert.assertNotNull(tourGuide);

					count.increment();
				}

			});

		actionableDynamicQuery.performActions();

		Assert.assertEquals(count.getValue(), _persistence.countAll());
	}

	@Test
	public void testDynamicQueryByPrimaryKeyExisting() throws Exception {
		TourGuide newTourGuide = addTourGuide();

		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			TourGuide.class, _dynamicQueryClassLoader);

		dynamicQuery.add(
			RestrictionsFactoryUtil.eq("guideId", newTourGuide.getGuideId()));

		List<TourGuide> result = _persistence.findWithDynamicQuery(
			dynamicQuery);

		Assert.assertEquals(1, result.size());

		TourGuide existingTourGuide = result.get(0);

		Assert.assertEquals(existingTourGuide, newTourGuide);
	}

	@Test
	public void testDynamicQueryByPrimaryKeyMissing() throws Exception {
		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			TourGuide.class, _dynamicQueryClassLoader);

		dynamicQuery.add(
			RestrictionsFactoryUtil.eq("guideId", RandomTestUtil.nextLong()));

		List<TourGuide> result = _persistence.findWithDynamicQuery(
			dynamicQuery);

		Assert.assertEquals(0, result.size());
	}

	@Test
	public void testDynamicQueryByProjectionExisting() throws Exception {
		TourGuide newTourGuide = addTourGuide();

		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			TourGuide.class, _dynamicQueryClassLoader);

		dynamicQuery.setProjection(ProjectionFactoryUtil.property("guideId"));

		Object newGuideId = newTourGuide.getGuideId();

		dynamicQuery.add(
			RestrictionsFactoryUtil.in("guideId", new Object[] {newGuideId}));

		List<Object> result = _persistence.findWithDynamicQuery(dynamicQuery);

		Assert.assertEquals(1, result.size());

		Object existingGuideId = result.get(0);

		Assert.assertEquals(existingGuideId, newGuideId);
	}

	@Test
	public void testDynamicQueryByProjectionMissing() throws Exception {
		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			TourGuide.class, _dynamicQueryClassLoader);

		dynamicQuery.setProjection(ProjectionFactoryUtil.property("guideId"));

		dynamicQuery.add(
			RestrictionsFactoryUtil.in(
				"guideId", new Object[] {RandomTestUtil.nextLong()}));

		List<Object> result = _persistence.findWithDynamicQuery(dynamicQuery);

		Assert.assertEquals(0, result.size());
	}

	@Test
	public void testResetOriginalValues() throws Exception {
		TourGuide newTourGuide = addTourGuide();

		_persistence.clearCache();

		_assertOriginalValues(
			_persistence.findByPrimaryKey(newTourGuide.getPrimaryKey()));
	}

	@Test
	public void testResetOriginalValuesWithDynamicQueryLoadFromDatabase()
		throws Exception {

		_testResetOriginalValuesWithDynamicQuery(true);
	}

	@Test
	public void testResetOriginalValuesWithDynamicQueryLoadFromSession()
		throws Exception {

		_testResetOriginalValuesWithDynamicQuery(false);
	}

	private void _testResetOriginalValuesWithDynamicQuery(boolean clearSession)
		throws Exception {

		TourGuide newTourGuide = addTourGuide();

		if (clearSession) {
			Session session = _persistence.openSession();

			session.flush();

			session.clear();
		}

		DynamicQuery dynamicQuery = DynamicQueryFactoryUtil.forClass(
			TourGuide.class, _dynamicQueryClassLoader);

		dynamicQuery.add(
			RestrictionsFactoryUtil.eq("guideId", newTourGuide.getGuideId()));

		List<TourGuide> result = _persistence.findWithDynamicQuery(
			dynamicQuery);

		_assertOriginalValues(result.get(0));
	}

	private void _assertOriginalValues(TourGuide tourGuide) {
		Assert.assertEquals(
			tourGuide.getUuid(),
			ReflectionTestUtil.invoke(
				tourGuide, "getColumnOriginalValue",
				new Class<?>[] {String.class}, "uuid_"));
		Assert.assertEquals(
			Long.valueOf(tourGuide.getGroupId()),
			ReflectionTestUtil.<Long>invoke(
				tourGuide, "getColumnOriginalValue",
				new Class<?>[] {String.class}, "groupId"));
	}

	protected TourGuide addTourGuide() throws Exception {
		long pk = RandomTestUtil.nextLong();

		TourGuide tourGuide = _persistence.create(pk);

		tourGuide.setUuid(RandomTestUtil.randomString());

		tourGuide.setGroupId(RandomTestUtil.nextLong());

		tourGuide.setCompanyId(RandomTestUtil.nextLong());

		tourGuide.setUserId(RandomTestUtil.nextLong());

		tourGuide.setUserName(RandomTestUtil.randomString());

		tourGuide.setCreateDate(RandomTestUtil.nextDate());

		tourGuide.setModifiedDate(RandomTestUtil.nextDate());

		tourGuide.setName(RandomTestUtil.randomString());

		tourGuide.setEmail(RandomTestUtil.randomString());

		tourGuide.setPhoneNumber(RandomTestUtil.randomString());

		tourGuide.setLanguages(RandomTestUtil.randomString());

		tourGuide.setBiography(RandomTestUtil.randomString());

		tourGuide.setRating(RandomTestUtil.nextDouble());

		tourGuide.setHireDate(RandomTestUtil.nextDate());

		tourGuide.setIsActive(RandomTestUtil.randomBoolean());

		_tourGuides.add(_persistence.update(tourGuide));

		return tourGuide;
	}

	private List<TourGuide> _tourGuides = new ArrayList<TourGuide>();
	private TourGuidePersistence _persistence;
	private ClassLoader _dynamicQueryClassLoader;

}