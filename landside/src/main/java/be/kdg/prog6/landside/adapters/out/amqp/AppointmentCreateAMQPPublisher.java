//package be.kdg.prog6.landside.adapters.out.amqp;
//
//import be.kdg.prog6.common.events.EventCatalog;
//import be.kdg.prog6.common.events.EventHeader;
//import be.kdg.prog6.common.events.EventMessage;
//import be.kdg.prog6.landside.adapters.config.RabbitMQTopology;
//import be.kdg.prog6.landside.domain.Appointment;
//import be.kdg.prog6.landside.events.AppointmentReceivedEvent;
//import be.kdg.prog6.landside.ports.out.AppointmentCreatedPort;
//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.amqp.rabbit.core.RabbitTemplate;
//import org.springframework.stereotype.Component;
//
//import java.util.UUID;
//
//@Component
//public class AppointmentCreateAMQPPublisher implements AppointmentCreatedPort {
//
//    public static final Logger LOGGER = LoggerFactory.getLogger(AppointmentCreateAMQPPublisher.class);
//
//    private final RabbitTemplate rabbitTemplate;
//    private final ObjectMapper objectMapper;
//
//    public AppointmentCreateAMQPPublisher(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper) {
//        this.rabbitTemplate = rabbitTemplate;
//        this.objectMapper = objectMapper;
//    }
//
//    @Override
//    public void appointmentCreated(Appointment appointment) {
//    var eventHeader = EventHeader.builder().eventID(UUID.randomUUID()).eventCatalog(EventCatalog.APPOINTMENT_CREATED).build();
//    var eventBody = new AppointmentReceivedEvent(appointment);
//    try {
//        rabbitTemplate.convertAndSend(RabbitMQTopology.APPOINTMENT_EVENTS_FAN_OUT, "appointment.created", EventMessage.builder().eventHeader(eventHeader).eventBody(objectMapper.writeValueAsString(eventBody)).build());
//        LOGGER.info("Appointment created!");
//    } catch (JsonProcessingException e) {
//        throw new RuntimeException(e);
//    }
//}
//}
