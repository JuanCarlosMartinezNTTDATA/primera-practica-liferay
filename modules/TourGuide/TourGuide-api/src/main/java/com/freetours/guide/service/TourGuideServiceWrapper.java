/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.freetours.guide.service;

import com.liferay.portal.kernel.service.ServiceWrapper;

/**
 * Provides a wrapper for {@link TourGuideService}.
 *
 * @author Brian Wing Shun Chan
 * @see TourGuideService
 * @generated
 */
public class TourGuideServiceWrapper
	implements ServiceWrapper<TourGuideService>, TourGuideService {

	public TourGuideServiceWrapper() {
		this(null);
	}

	public TourGuideServiceWrapper(TourGuideService tourGuideService) {
		_tourGuideService = tourGuideService;
	}

	/**
	 * Returns the OSGi service identifier.
	 *
	 * @return the OSGi service identifier
	 */
	@Override
	public String getOSGiServiceIdentifier() {
		return _tourGuideService.getOSGiServiceIdentifier();
	}

	@Override
	public TourGuideService getWrappedService() {
		return _tourGuideService;
	}

	@Override
	public void setWrappedService(TourGuideService tourGuideService) {
		_tourGuideService = tourGuideService;
	}

	private TourGuideService _tourGuideService;

}