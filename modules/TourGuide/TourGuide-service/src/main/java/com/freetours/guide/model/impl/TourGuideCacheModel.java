/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.freetours.guide.model.impl;

import com.freetours.guide.model.TourGuide;

import com.liferay.petra.lang.HashUtil;
import com.liferay.petra.string.StringBundler;
import com.liferay.portal.kernel.model.CacheModel;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

import java.util.Date;

/**
 * The cache model class for representing TourGuide in entity cache.
 *
 * @author Brian Wing Shun Chan
 * @generated
 */
public class TourGuideCacheModel
	implements CacheModel<TourGuide>, Externalizable {

	@Override
	public boolean equals(Object object) {
		if (this == object) {
			return true;
		}

		if (!(object instanceof TourGuideCacheModel)) {
			return false;
		}

		TourGuideCacheModel tourGuideCacheModel = (TourGuideCacheModel)object;

		if (guideId == tourGuideCacheModel.guideId) {
			return true;
		}

		return false;
	}

	@Override
	public int hashCode() {
		return HashUtil.hash(0, guideId);
	}

	@Override
	public String toString() {
		StringBundler sb = new StringBundler(33);

		sb.append("{uuid=");
		sb.append(uuid);
		sb.append(", guideId=");
		sb.append(guideId);
		sb.append(", groupId=");
		sb.append(groupId);
		sb.append(", companyId=");
		sb.append(companyId);
		sb.append(", userId=");
		sb.append(userId);
		sb.append(", userName=");
		sb.append(userName);
		sb.append(", createDate=");
		sb.append(createDate);
		sb.append(", modifiedDate=");
		sb.append(modifiedDate);
		sb.append(", name=");
		sb.append(name);
		sb.append(", email=");
		sb.append(email);
		sb.append(", phoneNumber=");
		sb.append(phoneNumber);
		sb.append(", languages=");
		sb.append(languages);
		sb.append(", biography=");
		sb.append(biography);
		sb.append(", rating=");
		sb.append(rating);
		sb.append(", hireDate=");
		sb.append(hireDate);
		sb.append(", isActive=");
		sb.append(isActive);
		sb.append("}");

		return sb.toString();
	}

	@Override
	public TourGuide toEntityModel() {
		TourGuideImpl tourGuideImpl = new TourGuideImpl();

		if (uuid == null) {
			tourGuideImpl.setUuid("");
		}
		else {
			tourGuideImpl.setUuid(uuid);
		}

		tourGuideImpl.setGuideId(guideId);
		tourGuideImpl.setGroupId(groupId);
		tourGuideImpl.setCompanyId(companyId);
		tourGuideImpl.setUserId(userId);

		if (userName == null) {
			tourGuideImpl.setUserName("");
		}
		else {
			tourGuideImpl.setUserName(userName);
		}

		if (createDate == Long.MIN_VALUE) {
			tourGuideImpl.setCreateDate(null);
		}
		else {
			tourGuideImpl.setCreateDate(new Date(createDate));
		}

		if (modifiedDate == Long.MIN_VALUE) {
			tourGuideImpl.setModifiedDate(null);
		}
		else {
			tourGuideImpl.setModifiedDate(new Date(modifiedDate));
		}

		if (name == null) {
			tourGuideImpl.setName("");
		}
		else {
			tourGuideImpl.setName(name);
		}

		if (email == null) {
			tourGuideImpl.setEmail("");
		}
		else {
			tourGuideImpl.setEmail(email);
		}

		if (phoneNumber == null) {
			tourGuideImpl.setPhoneNumber("");
		}
		else {
			tourGuideImpl.setPhoneNumber(phoneNumber);
		}

		if (languages == null) {
			tourGuideImpl.setLanguages("");
		}
		else {
			tourGuideImpl.setLanguages(languages);
		}

		if (biography == null) {
			tourGuideImpl.setBiography("");
		}
		else {
			tourGuideImpl.setBiography(biography);
		}

		tourGuideImpl.setRating(rating);

		if (hireDate == Long.MIN_VALUE) {
			tourGuideImpl.setHireDate(null);
		}
		else {
			tourGuideImpl.setHireDate(new Date(hireDate));
		}

		tourGuideImpl.setIsActive(isActive);

		tourGuideImpl.resetOriginalValues();

		return tourGuideImpl;
	}

	@Override
	public void readExternal(ObjectInput objectInput) throws IOException {
		uuid = objectInput.readUTF();

		guideId = objectInput.readLong();

		groupId = objectInput.readLong();

		companyId = objectInput.readLong();

		userId = objectInput.readLong();
		userName = objectInput.readUTF();
		createDate = objectInput.readLong();
		modifiedDate = objectInput.readLong();
		name = objectInput.readUTF();
		email = objectInput.readUTF();
		phoneNumber = objectInput.readUTF();
		languages = objectInput.readUTF();
		biography = objectInput.readUTF();

		rating = objectInput.readDouble();
		hireDate = objectInput.readLong();

		isActive = objectInput.readBoolean();
	}

	@Override
	public void writeExternal(ObjectOutput objectOutput) throws IOException {
		if (uuid == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(uuid);
		}

		objectOutput.writeLong(guideId);

		objectOutput.writeLong(groupId);

		objectOutput.writeLong(companyId);

		objectOutput.writeLong(userId);

		if (userName == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(userName);
		}

		objectOutput.writeLong(createDate);
		objectOutput.writeLong(modifiedDate);

		if (name == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(name);
		}

		if (email == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(email);
		}

		if (phoneNumber == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(phoneNumber);
		}

		if (languages == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(languages);
		}

		if (biography == null) {
			objectOutput.writeUTF("");
		}
		else {
			objectOutput.writeUTF(biography);
		}

		objectOutput.writeDouble(rating);
		objectOutput.writeLong(hireDate);

		objectOutput.writeBoolean(isActive);
	}

	public String uuid;
	public long guideId;
	public long groupId;
	public long companyId;
	public long userId;
	public String userName;
	public long createDate;
	public long modifiedDate;
	public String name;
	public String email;
	public String phoneNumber;
	public String languages;
	public String biography;
	public double rating;
	public long hireDate;
	public boolean isActive;

}