package Appointment;

import java.util.HashMap;
import java.util.Map;

public class AppointmentService {
    private final Map<String, Appointment> appointmentList = new HashMap<>();

    public void addAppointment(Appointment appointment) {
        if (appointmentList.containsKey(appointment.getAppointmentId())) {
            throw new IllegalArgumentException("Appointment ID already exists.");
        }
        appointmentList.put(appointment.getAppointmentId(), appointment);
    }

    public void deleteAppointment(String appointmentId) {
        if (!appointmentList.containsKey(appointmentId)) {
            throw new IllegalArgumentException("Appointment ID not found.");
        }
        appointmentList.remove(appointmentId);
    }

    public Appointment getAppointment(String appointmentId) {
        return appointmentList.get(appointmentId);
    }
}