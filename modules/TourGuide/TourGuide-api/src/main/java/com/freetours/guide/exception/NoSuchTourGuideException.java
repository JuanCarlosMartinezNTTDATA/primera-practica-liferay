/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */
package com.freetours.guide.exception;

import com.liferay.portal.kernel.exception.NoSuchModelException;

/**
 * @author Brian Wing Shun Chan
 */
public class NoSuchTourGuideException extends NoSuchModelException {

	public NoSuchTourGuideException() {
	}

	public NoSuchTourGuideException(String msg) {
		super(msg);
	}

	public NoSuchTourGuideException(String msg, Throwable throwable) {
		super(msg, throwable);
	}

	public NoSuchTourGuideException(Throwable throwable) {
		super(throwable);
	}

}