package com.freetours.guide.web.portlet.action;

import com.freetours.guide.model.TourGuide;
import com.freetours.guide.service.TourGuideLocalService;
import com.freetours.guide.web.constants.TourGuidePortletKeys;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.servlet.SessionMessages;
import com.liferay.portal.kernel.util.ParamUtil;
import java.util.Date;
import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

@Component(
	immediate = true,
	property = {
		"javax.portlet.name=" + TourGuidePortletKeys.TOUR_GUIDE,
		"mvc.command.name=/tourguide/update"
	},
	service = MVCActionCommand.class
)
public class UpdateTourGuideMVCActionCommand extends BaseMVCActionCommand {

	@Override
	protected void doProcessAction(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws Exception {

		long guideId = ParamUtil.getLong(actionRequest, "guideId");
        String name = ParamUtil.getString(actionRequest, "name");
        String email = ParamUtil.getString(actionRequest, "email");
        String phoneNumber = ParamUtil.getString(actionRequest, "phoneNumber");
        String languages = ParamUtil.getString(actionRequest, "languages");
        String biography = ParamUtil.getString(actionRequest, "biography");
        double rating = ParamUtil.getDouble(actionRequest, "rating", 0.0);
        boolean isActive = ParamUtil.getBoolean(actionRequest, "isActive", true);

		_tourGuideLocalService.updateTourGuide(guideId, name, email, phoneNumber, languages, biography, rating, new Date(), isActive);

		SessionMessages.add(actionRequest, "tourGuideUpdated");
	}

	@Reference
	private TourGuideLocalService _tourGuideLocalService;

}
