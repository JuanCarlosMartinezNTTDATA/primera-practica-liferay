package com.freetours.guide.service.impl;

import com.freetours.guide.model.TourGuide;
import com.freetours.guide.service.base.TourGuideLocalServiceBaseImpl;

import com.liferay.portal.aop.AopService;
import com.liferay.portal.kernel.exception.PortalException;
import com.liferay.portal.kernel.model.User;
import com.liferay.portal.kernel.service.ServiceContext;
import com.liferay.portal.kernel.util.Validator;

import org.osgi.service.component.annotations.Component;

import java.util.Date;

@Component(
        property = "model.class.name=com.freetours.guide.model.TourGuide",
        service = AopService.class
)
public class TourGuideLocalServiceImpl extends TourGuideLocalServiceBaseImpl {

    /**
     * Crea un nuevo guía turístico con todos los campos
     */
    public TourGuide addTourGuide(
            long userId,
            String name,
            String email,
            String phoneNumber,
            String languages,
            String biography,
            double rating,
            Date hireDate,
            boolean isActive,
            ServiceContext serviceContext
    ) throws PortalException {

        // Validaciones
        validate(name, email);

        // Obtener usuario actual
        User user = userLocalService.getUser(userId);

        // Generar PK
        long guideId = counterLocalService.increment(TourGuide.class.getName());

        // Crear entidad
        TourGuide tourGuide = tourGuidePersistence.create(guideId);

        // Campos de auditoría
        tourGuide.setCompanyId(user.getCompanyId());
        tourGuide.setGroupId(serviceContext.getScopeGroupId());
        tourGuide.setUserId(user.getUserId());
        tourGuide.setUserName(user.getFullName());
        tourGuide.setCreateDate(new Date());
        tourGuide.setModifiedDate(new Date());

        // Campos de dominio
        tourGuide.setName(name);
        tourGuide.setEmail(email);
        tourGuide.setPhoneNumber(phoneNumber);
        tourGuide.setLanguages(languages);
        tourGuide.setBiography(biography);
        tourGuide.setRating(rating);
        tourGuide.setHireDate(hireDate);
        tourGuide.setIsActive(isActive);

        // Persistir
        tourGuide = tourGuidePersistence.update(tourGuide);

        return tourGuide;
    }

    /**
     * Actualiza un guía existente
     */
    public TourGuide updateTourGuide(
            long guideId,
            String name,
            String email,
            String phoneNumber,
            String languages,
            String biography,
            double rating,
            Date hireDate,
            boolean isActive
    ) throws PortalException {

        // Validaciones
        validate(name, email);

        // Obtener entidad
        TourGuide tourGuide = tourGuidePersistence.findByPrimaryKey(guideId);

        // Actualizar campos
        tourGuide.setModifiedDate(new Date());
        tourGuide.setName(name);
        tourGuide.setEmail(email);
        tourGuide.setPhoneNumber(phoneNumber);
        tourGuide.setLanguages(languages);
        tourGuide.setBiography(biography);
        tourGuide.setRating(rating);
        tourGuide.setHireDate(hireDate);
        tourGuide.setIsActive(isActive);

        return tourGuidePersistence.update(tourGuide);
    }

    /**
     * Elimina un guía turístico
     */
    public TourGuide deleteTourGuide(long guideId) throws PortalException {
        TourGuide tourGuide = tourGuidePersistence.findByPrimaryKey(guideId);
        return deleteTourGuide(tourGuide);
    }

    /**
     * Valida los datos de entrada
     */
    private void validate(String name, String email) throws PortalException {
        if (Validator.isNull(name)) {
            throw new PortalException("El nombre es obligatorio");
        }
        if (Validator.isNull(email) || !Validator.isEmailAddress(email)) {
            throw new PortalException("El email no es válido");
        }
    }
}
