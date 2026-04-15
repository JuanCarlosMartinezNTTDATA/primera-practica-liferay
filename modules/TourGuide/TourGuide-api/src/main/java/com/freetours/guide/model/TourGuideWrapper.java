/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.freetours.guide.model;

import com.liferay.exportimport.kernel.lar.StagedModelType;
import com.liferay.portal.kernel.model.ModelWrapper;
import com.liferay.portal.kernel.model.wrapper.BaseModelWrapper;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * <p>
 * This class is a wrapper for {@link TourGuide}.
 * </p>
 *
 * @author Brian Wing Shun Chan
 * @see TourGuide
 * @generated
 */
public class TourGuideWrapper
	extends BaseModelWrapper<TourGuide>
	implements ModelWrapper<TourGuide>, TourGuide {

	public TourGuideWrapper(TourGuide tourGuide) {
		super(tourGuide);
	}

	@Override
	public Map<String, Object> getModelAttributes() {
		Map<String, Object> attributes = new HashMap<String, Object>();

		attributes.put("uuid", getUuid());
		attributes.put("guideId", getGuideId());
		attributes.put("groupId", getGroupId());
		attributes.put("companyId", getCompanyId());
		attributes.put("userId", getUserId());
		attributes.put("userName", getUserName());
		attributes.put("createDate", getCreateDate());
		attributes.put("modifiedDate", getModifiedDate());
		attributes.put("name", getName());
		attributes.put("email", getEmail());
		attributes.put("phoneNumber", getPhoneNumber());
		attributes.put("languages", getLanguages());
		attributes.put("biography", getBiography());
		attributes.put("rating", getRating());
		attributes.put("hireDate", getHireDate());
		attributes.put("isActive", isIsActive());

		return attributes;
	}

	@Override
	public void setModelAttributes(Map<String, Object> attributes) {
		String uuid = (String)attributes.get("uuid");

		if (uuid != null) {
			setUuid(uuid);
		}

		Long guideId = (Long)attributes.get("guideId");

		if (guideId != null) {
			setGuideId(guideId);
		}

		Long groupId = (Long)attributes.get("groupId");

		if (groupId != null) {
			setGroupId(groupId);
		}

		Long companyId = (Long)attributes.get("companyId");

		if (companyId != null) {
			setCompanyId(companyId);
		}

		Long userId = (Long)attributes.get("userId");

		if (userId != null) {
			setUserId(userId);
		}

		String userName = (String)attributes.get("userName");

		if (userName != null) {
			setUserName(userName);
		}

		Date createDate = (Date)attributes.get("createDate");

		if (createDate != null) {
			setCreateDate(createDate);
		}

		Date modifiedDate = (Date)attributes.get("modifiedDate");

		if (modifiedDate != null) {
			setModifiedDate(modifiedDate);
		}

		String name = (String)attributes.get("name");

		if (name != null) {
			setName(name);
		}

		String email = (String)attributes.get("email");

		if (email != null) {
			setEmail(email);
		}

		String phoneNumber = (String)attributes.get("phoneNumber");

		if (phoneNumber != null) {
			setPhoneNumber(phoneNumber);
		}

		String languages = (String)attributes.get("languages");

		if (languages != null) {
			setLanguages(languages);
		}

		String biography = (String)attributes.get("biography");

		if (biography != null) {
			setBiography(biography);
		}

		Double rating = (Double)attributes.get("rating");

		if (rating != null) {
			setRating(rating);
		}

		Date hireDate = (Date)attributes.get("hireDate");

		if (hireDate != null) {
			setHireDate(hireDate);
		}

		Boolean isActive = (Boolean)attributes.get("isActive");

		if (isActive != null) {
			setIsActive(isActive);
		}
	}

	@Override
	public TourGuide cloneWithOriginalValues() {
		return wrap(model.cloneWithOriginalValues());
	}

	/**
	 * Returns the biography of this tour guide.
	 *
	 * @return the biography of this tour guide
	 */
	@Override
	public String getBiography() {
		return model.getBiography();
	}

	/**
	 * Returns the company ID of this tour guide.
	 *
	 * @return the company ID of this tour guide
	 */
	@Override
	public long getCompanyId() {
		return model.getCompanyId();
	}

	/**
	 * Returns the create date of this tour guide.
	 *
	 * @return the create date of this tour guide
	 */
	@Override
	public Date getCreateDate() {
		return model.getCreateDate();
	}

	/**
	 * Returns the email of this tour guide.
	 *
	 * @return the email of this tour guide
	 */
	@Override
	public String getEmail() {
		return model.getEmail();
	}

	/**
	 * Returns the group ID of this tour guide.
	 *
	 * @return the group ID of this tour guide
	 */
	@Override
	public long getGroupId() {
		return model.getGroupId();
	}

	/**
	 * Returns the guide ID of this tour guide.
	 *
	 * @return the guide ID of this tour guide
	 */
	@Override
	public long getGuideId() {
		return model.getGuideId();
	}

	/**
	 * Returns the hire date of this tour guide.
	 *
	 * @return the hire date of this tour guide
	 */
	@Override
	public Date getHireDate() {
		return model.getHireDate();
	}

	/**
	 * Returns the is active of this tour guide.
	 *
	 * @return the is active of this tour guide
	 */
	@Override
	public boolean getIsActive() {
		return model.getIsActive();
	}

	/**
	 * Returns the languages of this tour guide.
	 *
	 * @return the languages of this tour guide
	 */
	@Override
	public String getLanguages() {
		return model.getLanguages();
	}

	/**
	 * Returns the modified date of this tour guide.
	 *
	 * @return the modified date of this tour guide
	 */
	@Override
	public Date getModifiedDate() {
		return model.getModifiedDate();
	}

	/**
	 * Returns the name of this tour guide.
	 *
	 * @return the name of this tour guide
	 */
	@Override
	public String getName() {
		return model.getName();
	}

	/**
	 * Returns the phone number of this tour guide.
	 *
	 * @return the phone number of this tour guide
	 */
	@Override
	public String getPhoneNumber() {
		return model.getPhoneNumber();
	}

	/**
	 * Returns the primary key of this tour guide.
	 *
	 * @return the primary key of this tour guide
	 */
	@Override
	public long getPrimaryKey() {
		return model.getPrimaryKey();
	}

	/**
	 * Returns the rating of this tour guide.
	 *
	 * @return the rating of this tour guide
	 */
	@Override
	public double getRating() {
		return model.getRating();
	}

	/**
	 * Returns the user ID of this tour guide.
	 *
	 * @return the user ID of this tour guide
	 */
	@Override
	public long getUserId() {
		return model.getUserId();
	}

	/**
	 * Returns the user name of this tour guide.
	 *
	 * @return the user name of this tour guide
	 */
	@Override
	public String getUserName() {
		return model.getUserName();
	}

	/**
	 * Returns the user uuid of this tour guide.
	 *
	 * @return the user uuid of this tour guide
	 */
	@Override
	public String getUserUuid() {
		return model.getUserUuid();
	}

	/**
	 * Returns the uuid of this tour guide.
	 *
	 * @return the uuid of this tour guide
	 */
	@Override
	public String getUuid() {
		return model.getUuid();
	}

	/**
	 * Returns <code>true</code> if this tour guide is is active.
	 *
	 * @return <code>true</code> if this tour guide is is active; <code>false</code> otherwise
	 */
	@Override
	public boolean isIsActive() {
		return model.isIsActive();
	}

	@Override
	public void persist() {
		model.persist();
	}

	/**
	 * Sets the biography of this tour guide.
	 *
	 * @param biography the biography of this tour guide
	 */
	@Override
	public void setBiography(String biography) {
		model.setBiography(biography);
	}

	/**
	 * Sets the company ID of this tour guide.
	 *
	 * @param companyId the company ID of this tour guide
	 */
	@Override
	public void setCompanyId(long companyId) {
		model.setCompanyId(companyId);
	}

	/**
	 * Sets the create date of this tour guide.
	 *
	 * @param createDate the create date of this tour guide
	 */
	@Override
	public void setCreateDate(Date createDate) {
		model.setCreateDate(createDate);
	}

	/**
	 * Sets the email of this tour guide.
	 *
	 * @param email the email of this tour guide
	 */
	@Override
	public void setEmail(String email) {
		model.setEmail(email);
	}

	/**
	 * Sets the group ID of this tour guide.
	 *
	 * @param groupId the group ID of this tour guide
	 */
	@Override
	public void setGroupId(long groupId) {
		model.setGroupId(groupId);
	}

	/**
	 * Sets the guide ID of this tour guide.
	 *
	 * @param guideId the guide ID of this tour guide
	 */
	@Override
	public void setGuideId(long guideId) {
		model.setGuideId(guideId);
	}

	/**
	 * Sets the hire date of this tour guide.
	 *
	 * @param hireDate the hire date of this tour guide
	 */
	@Override
	public void setHireDate(Date hireDate) {
		model.setHireDate(hireDate);
	}

	/**
	 * Sets whether this tour guide is is active.
	 *
	 * @param isActive the is active of this tour guide
	 */
	@Override
	public void setIsActive(boolean isActive) {
		model.setIsActive(isActive);
	}

	/**
	 * Sets the languages of this tour guide.
	 *
	 * @param languages the languages of this tour guide
	 */
	@Override
	public void setLanguages(String languages) {
		model.setLanguages(languages);
	}

	/**
	 * Sets the modified date of this tour guide.
	 *
	 * @param modifiedDate the modified date of this tour guide
	 */
	@Override
	public void setModifiedDate(Date modifiedDate) {
		model.setModifiedDate(modifiedDate);
	}

	/**
	 * Sets the name of this tour guide.
	 *
	 * @param name the name of this tour guide
	 */
	@Override
	public void setName(String name) {
		model.setName(name);
	}

	/**
	 * Sets the phone number of this tour guide.
	 *
	 * @param phoneNumber the phone number of this tour guide
	 */
	@Override
	public void setPhoneNumber(String phoneNumber) {
		model.setPhoneNumber(phoneNumber);
	}

	/**
	 * Sets the primary key of this tour guide.
	 *
	 * @param primaryKey the primary key of this tour guide
	 */
	@Override
	public void setPrimaryKey(long primaryKey) {
		model.setPrimaryKey(primaryKey);
	}

	/**
	 * Sets the rating of this tour guide.
	 *
	 * @param rating the rating of this tour guide
	 */
	@Override
	public void setRating(double rating) {
		model.setRating(rating);
	}

	/**
	 * Sets the user ID of this tour guide.
	 *
	 * @param userId the user ID of this tour guide
	 */
	@Override
	public void setUserId(long userId) {
		model.setUserId(userId);
	}

	/**
	 * Sets the user name of this tour guide.
	 *
	 * @param userName the user name of this tour guide
	 */
	@Override
	public void setUserName(String userName) {
		model.setUserName(userName);
	}

	/**
	 * Sets the user uuid of this tour guide.
	 *
	 * @param userUuid the user uuid of this tour guide
	 */
	@Override
	public void setUserUuid(String userUuid) {
		model.setUserUuid(userUuid);
	}

	/**
	 * Sets the uuid of this tour guide.
	 *
	 * @param uuid the uuid of this tour guide
	 */
	@Override
	public void setUuid(String uuid) {
		model.setUuid(uuid);
	}

	@Override
	public String toXmlString() {
		return model.toXmlString();
	}

	@Override
	public StagedModelType getStagedModelType() {
		return model.getStagedModelType();
	}

	@Override
	protected TourGuideWrapper wrap(TourGuide tourGuide) {
		return new TourGuideWrapper(tourGuide);
	}

}