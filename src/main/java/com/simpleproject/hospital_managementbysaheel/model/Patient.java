package com.simpleproject.hospital_managementbysaheel.model;

public class Patient {
    private int PatientId;
    private String disease;
    private String Symtoms;
    private String table;

    public int getPatientId() {
        return PatientId;
    }

    public void setPatientId(int patientId) {
        PatientId = patientId;
    }

    public String getDisease() {
        return disease;
    }

    public void setDisease(String disease) {
        this.disease = disease;
    }

    public String getSymtoms() {
        return Symtoms;
    }

    public void setSymtoms(String symtoms) {
        Symtoms = symtoms;
    }

    public String getTable() {
        return table;
    }

    public void setTable(String table) {
        this.table = table;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "PatientId=" + PatientId +
                ", disease='" + disease + '\'' +
                ", Symtoms='" + Symtoms + '\'' +
                ", table='" + table + '\'' +
                '}';
    }
}
