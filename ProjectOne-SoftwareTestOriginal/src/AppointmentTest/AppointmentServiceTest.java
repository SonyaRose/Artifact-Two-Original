package AppointmentTest;

import Appointment.AppointmentService;
import Appointment.Appointment;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Date;

class AppointmentServiceTest {
    private AppointmentService appointmentService;

    @BeforeEach
    void setUp() {
        appointmentService = new AppointmentService();
    }

    @Test
    void testAddAppointmentToList() {
        Date futureDate = new Date(System.currentTimeMillis() + 86400000);
        Appointment appointment = new Appointment("00001", futureDate, "Description");
        assertDoesNotThrow(() -> appointmentService.addAppointment(appointment));
        assertEquals("Description", appointmentService.getAppointment("00001").getDescription());
    }

    @Test
    void testAddDuplicateAppointment() {
        Date futureDate = new Date(System.currentTimeMillis() + 86400000);
        Appointment appointment = new Appointment("00001", futureDate, "Description");
        appointmentService.addAppointment(appointment);
        assertThrows(IllegalArgumentException.class, () -> appointmentService.addAppointment(appointment));
    }

    @Test
    void testDeleteAppointment() {
        Date futureDate = new Date(System.currentTimeMillis() + 86400000);
        Appointment appointment = new Appointment("00001", futureDate, "Description");
        appointmentService.addAppointment(appointment);
        assertDoesNotThrow(() -> appointmentService.deleteAppointment("00001"));
    }

    @Test
    void testDeleteNonExistentAppointment() {
        assertThrows(IllegalArgumentException.class, () -> appointmentService.deleteAppointment("00002"));
    }
}