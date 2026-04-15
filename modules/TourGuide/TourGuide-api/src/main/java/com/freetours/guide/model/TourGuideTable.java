/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.freetours.guide.model;

import com.liferay.petra.sql.dsl.Column;
import com.liferay.petra.sql.dsl.base.BaseTable;

import java.sql.Types;

import java.util.Date;

/**
 * The table class for the &quot;TG_TourGuide&quot; database table.
 *
 * @author Brian Wing Shun Chan
 * @see TourGuide
 * @generated
 */
public class TourGuideTable extends BaseTable<TourGuideTable> {

	public static final TourGuideTable INSTANCE = new TourGuideTable();

	public final Column<TourGuideTable, String> uuid = createColumn(
		"uuid_", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<TourGuideTable, Long> guideId = createColumn(
		"guideId", Long.class, Types.BIGINT, Column.FLAG_PRIMARY);
	public final Column<TourGuideTable, Long> groupId = createColumn(
		"groupId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<TourGuideTable, Long> companyId = createColumn(
		"companyId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<TourGuideTable, Long> userId = createColumn(
		"userId", Long.class, Types.BIGINT, Column.FLAG_DEFAULT);
	public final Column<TourGuideTable, String> userName = createColumn(
		"userName", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<TourGuideTable, Date> createDate = createColumn(
		"createDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<TourGuideTable, Date> modifiedDate = createColumn(
		"modifiedDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<TourGuideTable, String> name = createColumn(
		"name", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<TourGuideTable, String> email = createColumn(
		"email", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<TourGuideTable, String> phoneNumber = createColumn(
		"phoneNumber", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<TourGuideTable, String> languages = createColumn(
		"languages", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<TourGuideTable, String> biography = createColumn(
		"biography", String.class, Types.VARCHAR, Column.FLAG_DEFAULT);
	public final Column<TourGuideTable, Double> rating = createColumn(
		"rating", Double.class, Types.DOUBLE, Column.FLAG_DEFAULT);
	public final Column<TourGuideTable, Date> hireDate = createColumn(
		"hireDate", Date.class, Types.TIMESTAMP, Column.FLAG_DEFAULT);
	public final Column<TourGuideTable, Boolean> isActive = createColumn(
		"isActive", Boolean.class, Types.BOOLEAN, Column.FLAG_DEFAULT);

	private TourGuideTable() {
		super("TG_TourGuide", TourGuideTable::new);
	}

}