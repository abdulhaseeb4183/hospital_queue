package com.hospital.queue;

import com.hospital.model.Patient;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;

public class HospitalQueueManager {

    private final PriorityQueue<Patient> triageQueue;
    private final Queue<Patient> routineQueue;
    private final Map<String, Patient> patientRecords;
    private String currentCallingToken;

    public HospitalQueueManager() {
        Comparator<Patient> triageComparator = (p1, p2) -> {
            if (p1.getSeverityLevel() != p2.getSeverityLevel()) {
                return Integer.compare(p1.getSeverityLevel(), p2.getSeverityLevel());
            }
            return p1.getArrivalTime().compareTo(p2.getArrivalTime());
        };

        this.triageQueue = new PriorityQueue<>(triageComparator);
        this.routineQueue = new LinkedList<>();
        this.patientRecords = new HashMap<>();
    }

    public void addPatient(Patient patient) {
        patientRecords.put(patient.getTokenNumber(), patient);
        if (patient.getSeverityLevel() <= 2) {
            triageQueue.offer(patient);
        } else {
            routineQueue.offer(patient);
        }
    }

    public Patient getPatientByToken(String token) {
        return patientRecords.get(token);
    }

    public Patient callNextPatient() {
        Patient nextPatient = null;

        if (!triageQueue.isEmpty()) {
            nextPatient = triageQueue.poll();
        } else if (!routineQueue.isEmpty()) {
            nextPatient = routineQueue.poll();
        }

        if (nextPatient != null) {
            this.currentCallingToken = nextPatient.getTokenNumber();
        } else {
            this.currentCallingToken = null;
        }
        
        return nextPatient;
    }

    public int getTriageSize() { return triageQueue.size(); }
    public int getRoutineSize() { return routineQueue.size(); }
    public String getCurrentCallingToken() { return currentCallingToken; }
}
