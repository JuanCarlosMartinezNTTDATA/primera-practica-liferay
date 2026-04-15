create table TG_TourGuide (
	uuid_ VARCHAR(75) null,
	guideId LONG not null primary key,
	groupId LONG,
	companyId LONG,
	userId LONG,
	userName VARCHAR(75) null,
	createDate DATE null,
	modifiedDate DATE null,
	name VARCHAR(75) null,
	email VARCHAR(75) null,
	phoneNumber VARCHAR(75) null,
	languages VARCHAR(75) null,
	biography VARCHAR(75) null,
	rating DOUBLE,
	hireDate DATE null,
	isActive BOOLEAN
);