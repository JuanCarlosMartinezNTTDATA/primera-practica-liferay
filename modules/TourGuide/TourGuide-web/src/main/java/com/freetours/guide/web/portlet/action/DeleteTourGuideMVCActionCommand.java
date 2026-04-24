package com.freetours.guide.web.portlet.action;

import com.freetours.guide.service.TourGuideLocalService;
import com.freetours.guide.web.constants.TourGuidePortletKeys;
import com.liferay.portal.kernel.portlet.bridges.mvc.BaseMVCActionCommand;
import com.liferay.portal.kernel.portlet.bridges.mvc.MVCActionCommand;
import com.liferay.portal.kernel.servlet.SessionMessages;
import com.liferay.portal.kernel.util.ParamUtil;
import javax.portlet.ActionRequest;
import javax.portlet.ActionResponse;
import org.osgi.service.component.annotations.Component;
import org.osgi.service.component.annotations.Reference;

@Component(
	immediate = true,
	property = {
		"javax.portlet.name=" + TourGuidePortletKeys.TOUR_GUIDE,
		"mvc.command.name=/tourguide/delete"
	},
	service = MVCActionCommand.class
)
public class DeleteTourGuideMVCActionCommand extends BaseMVCActionCommand {

	@Override
	protected void doProcessAction(
			ActionRequest actionRequest, ActionResponse actionResponse)
		throws Exception {

		long guideId = ParamUtil.getLong(actionRequest, "guideId");

		_tourGuideLocalService.deleteTourGuide(guideId);

		SessionMessages.add(actionRequest, "tourGuideDeleted");
	}

	@Reference
	private TourGuideLocalService _tourGuideLocalService;

}
