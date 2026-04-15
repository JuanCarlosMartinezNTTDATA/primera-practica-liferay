/**
 * SPDX-FileCopyrightText: (c) 2026 Liferay, Inc. https://liferay.com
 * SPDX-License-Identifier: LGPL-2.1-or-later OR LicenseRef-Liferay-DXP-EULA-2.0.0-2023-06
 */

package com.freetours.guide.model;

import com.liferay.portal.kernel.annotation.ImplementationClassName;
import com.liferay.portal.kernel.model.PersistedModel;
import com.liferay.portal.kernel.util.Accessor;

import org.osgi.annotation.versioning.ProviderType;

/**
 * The extended model interface for the TourGuide service. Represents a row in the &quot;TG_TourGuide&quot; database table, with each column mapped to a property of this class.
 *
 * @author Brian Wing Shun Chan
 * @see TourGuideModel
 * @generated
 */
@ImplementationClassName("com.freetours.guide.model.impl.TourGuideImpl")
@ProviderType
public interface TourGuide extends PersistedModel, TourGuideModel {

	/*
	 * NOTE FOR DEVELOPERS:
	 *
	 * Never modify this interface directly. Add methods to <code>com.freetours.guide.model.impl.TourGuideImpl</code> and rerun ServiceBuilder to automatically copy the method declarations to this interface.
	 */
	public static final Accessor<TourGuide, Long> GUIDE_ID_ACCESSOR =
		new Accessor<TourGuide, Long>() {

			@Override
			public Long get(TourGuide tourGuide) {
				return tourGuide.getGuideId();
			}

			@Override
			public Class<Long> getAttributeClass() {
				return Long.class;
			}

			@Override
			public Class<TourGuide> getTypeClass() {
				return TourGuide.class;
			}

		};

}