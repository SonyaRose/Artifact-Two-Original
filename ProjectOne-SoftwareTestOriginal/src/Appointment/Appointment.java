package Appointment;

import java.util.Date;

public class Appointment { 
	private final String appointmentId;
	private final Date appointmentDate;
	private final String description;

	public Appointment(String appointmentId, Date appointmentDate, String description) {
		if (appointmentId == null || appointmentId.length() > 10) {
			throw new IllegalArgumentException("Appointment ID can not be more than 10 character or null.");
		}
		if (appointmentDate == null || appointmentDate.before(new Date())) {
			throw new IllegalArgumentException("Appointment Date cannot be in the past.");
		}
		if (description == null || description.length() > 50) {
			throw new IllegalArgumentException("Description is to long");
		}

        this.appointmentId = appointmentId;
        this.appointmentDate = appointmentDate;
        this.description = description;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public Date getAppointmentDate() {
        return appointmentDate;
    }

    public String getDescription() {
        return description;
    }
}
