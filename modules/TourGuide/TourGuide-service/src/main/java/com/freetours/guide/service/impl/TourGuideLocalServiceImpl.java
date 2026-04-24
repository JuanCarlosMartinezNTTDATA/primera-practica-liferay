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

/**
 * Implementación de la capa de servicio local para la entidad {@link TourGuide}.
 *
 * <p>
 * Este servicio encapsula la lógica de negocio relacionada con la gestión de guías
 * turísticos en el dominio de free tours. Se encarga de:
 * </p>
 *
 * <ul>
 *     <li>Aplicar validaciones de negocio antes de crear o actualizar guías.</li>
 *     <li>Gestionar los campos de auditoría (usuario, compañía, grupo, fechas).</li>
 *     <li>Centralizar la creación y actualización de entidades {@link TourGuide} para
 *     evitar duplicar lógica en capas superiores (MVC, REST, etc.).</li>
 * </ul>
 *
 * <p>
 * Al tratarse de un servicio <strong>local</strong>, sólo es accesible dentro de la misma
 * JVM y no realiza comprobaciones de permisos. La seguridad y autorización deben
 * gestionarse en las capas superiores (service remoto, controllers, etc.).
 * </p>
 */
@Component(
        property = "model.class.name=com.freetours.guide.model.TourGuide",
        service = AopService.class
)
public class TourGuideLocalServiceImpl extends TourGuideLocalServiceBaseImpl {

    /**
     * Crea un nuevo guía turístico aplicando validaciones de negocio y
     * estableciendo correctamente los metadatos de auditoría.
     *
     * <p>
     * Este método debe utilizarse como punto único de creación de guías, ya que:
     * </p>
     *
     * <ul>
     *     <li>Valida que el nombre y el email cumplan las reglas mínimas.</li>
     *     <li>Asocia el registro a la compañía, grupo y usuario que realiza la operación.</li>
     *     <li>Inicializa las fechas de creación y modificación de forma coherente.</li>
     * </ul>
     *
     * @param userId         identificador del usuario que crea el guía. Se utiliza para
     *                       poblar los campos de auditoría (companyId, userId, userName).
     * @param name           nombre completo del guía. Es obligatorio.
     * @param email          email de contacto del guía. Debe tener formato válido.
     * @param phoneNumber    teléfono de contacto. No se valida aquí para permitir
     *                       diferentes formatos internacionales.
     * @param languages      lista de idiomas que habla el guía, normalmente en formato
     *                       de texto plano o separado por comas.
     * @param biography      descripción libre del perfil del guía. Puede utilizarse en
     *                       la ficha pública del free tour.
     * @param rating         valoración media del guía. No se valida en este punto para
     *                       permitir que se inicialice a 0 o se gestione desde otro flujo.
     * @param hireDate       fecha de incorporación del guía al sistema o a la empresa.
     * @param isActive       indica si el guía está disponible para asignarse a nuevos tours.
     * @param serviceContext contexto de servicio utilizado para obtener el scope group y
     *                       otros metadatos de la petición.
     * @return el {@link TourGuide} creado y persistido en base de datos.
     * @throws PortalException si los datos de entrada no son válidos o si el usuario
     *                         asociado no existe.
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

        // Validaciones de negocio mínimas para garantizar consistencia de datos
        validate(name, email);

        // Recuperamos el usuario para poblar campos de auditoría con datos consistentes
        User user = userLocalService.getUser(userId);

        // Generamos una nueva clave primaria utilizando el contador global de Liferay
        long guideId = counterLocalService.increment(TourGuide.class.getName());

        // Creamos la instancia en memoria asociada al nuevo identificador
        TourGuide tourGuide = tourGuidePersistence.create(guideId);

        // Metadatos de auditoría y contexto multi-tenant (compañía y grupo)
        tourGuide.setCompanyId(user.getCompanyId());
        tourGuide.setGroupId(serviceContext.getScopeGroupId());
        tourGuide.setUserId(user.getUserId());
        tourGuide.setUserName(user.getFullName());
        tourGuide.setCreateDate(new Date());
        tourGuide.setModifiedDate(new Date());

        // Campos específicos del dominio de negocio para el guía turístico
        tourGuide.setName(name);
        tourGuide.setEmail(email);
        tourGuide.setPhoneNumber(phoneNumber);
        tourGuide.setLanguages(languages);
        tourGuide.setBiography(biography);
        tourGuide.setRating(rating);
        tourGuide.setHireDate(hireDate);
        tourGuide.setIsActive(isActive);

        // Persistimos el nuevo registro en base de datos
        tourGuide = tourGuidePersistence.update(tourGuide);

        return tourGuide;
    }

    /**
     * Actualiza los datos principales de un guía turístico existente.
     *
     * <p>
     * Este método asume que la lógica de permisos se ha gestionado antes de invocarlo.
     * Su responsabilidad se centra en:
     * </p>
     *
     * <ul>
     *     <li>Revalidar los campos críticos (nombre y email) para evitar datos inconsistentes.</li>
     *     <li>Actualizar las propiedades del dominio del guía.</li>
     *     <li>Refrescar la fecha de modificación para mantener un histórico coherente.</li>
     * </ul>
     *
     * @param guideId     identificador del guía a actualizar.
     * @param name        nuevo nombre del guía. No puede ser nulo o vacío.
     * @param email       nuevo email del guía. Debe mantener un formato válido.
     * @param phoneNumber nuevo teléfono de contacto.
     * @param languages   idiomas actualizados que habla el guía.
     * @param biography   biografía o descripción actualizada.
     * @param rating      nueva valoración media del guía.
     * @param hireDate    nueva fecha de incorporación o referencia contractual.
     * @param isActive    estado de actividad del guía tras la actualización.
     * @return el {@link TourGuide} actualizado y persistido.
     * @throws PortalException si el guía no existe o si los datos validados no son correctos.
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

        // Validamos de nuevo los campos críticos antes de modificar datos existentes
        validate(name, email);

        // Recuperamos la entidad existente para asegurar que se actualiza un registro válido
        TourGuide tourGuide = tourGuidePersistence.findByPrimaryKey(guideId);

        // Actualizamos la marca temporal de última modificación y los campos de negocio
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
     * Elimina un guía turístico a partir de su identificador.
     *
     * <p>
     * Este método centraliza la eliminación para permitir que, en el futuro, se pueda
     * extender la lógica (por ejemplo, limpieza de relaciones, auditoría adicional,
     * comprobación de reservas activas, etc.) sin cambiar las capas superiores.
     * </p>
     *
     * @param guideId identificador del guía que se desea eliminar.
     * @return la entidad {@link TourGuide} que ha sido eliminada.
     * @throws PortalException si el guía no existe en la base de datos.
     */
    public TourGuide deleteTourGuide(long guideId) throws PortalException {
        TourGuide tourGuide = tourGuidePersistence.findByPrimaryKey(guideId);

        // Delegamos en la sobrecarga que acepta la entidad para reutilizar lógica de base
        return deleteTourGuide(tourGuide);
    }

    /**
     * Valida los datos de entrada mínimos requeridos para operar con un guía turístico.
     *
     * <p>
     * Esta validación es deliberadamente sencilla y se centra en:
     * </p>
     *
     * <ul>
     *     <li>Evitar nombres vacíos o nulos.</li>
     *     <li>Garantizar que el email tenga un formato básico válido.</li>
     * </ul>
     *
     * <p>
     * Validaciones adicionales (como unicidad del email o reglas de negocio más
     * específicas) pueden añadirse aquí en el futuro para mantener un único punto
     * de control de consistencia.
     * </p>
     *
     * @param name  nombre del guía a validar.
     * @param email email del guía a validar.
     * @throws PortalException si alguno de los campos obligatorios no cumple las reglas.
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
