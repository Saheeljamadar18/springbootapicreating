package com.simpleproject.hospital_managementbysaheel.model;

public class Ward {
    private int wardNo;
    private int NoOfPatients;
    private int NoOfBeds;
    private int NoOfNurse;
    private String checkUpDoctorWard;

    public int getWardNo() {
        return wardNo;
    }

    public void setWardNo(int wardNo) {
        this.wardNo = wardNo;
    }

    public int getNoOfPatients() {
        return NoOfPatients;
    }

    public void setNoOfPatients(int noOfPatients) {
        NoOfPatients = noOfPatients;
    }

    public int getNoOfBeds() {
        return NoOfBeds;
    }

    public void setNoOfBeds(int noOfBeds) {
        NoOfBeds = noOfBeds;
    }

    public int getNoOfNurse() {
        return NoOfNurse;
    }

    public void setNoOfNurse(int noOfNurse) {
        NoOfNurse = noOfNurse;
    }

    public String getCheckUpDoctorWard() {
        return checkUpDoctorWard;
    }

    public void setCheckUpDoctorWard(String checkUpDoctorWard) {
        this.checkUpDoctorWard = checkUpDoctorWard;
    }

    @Override
    public String toString() {
        return "Ward{" +
                "wardNo=" + wardNo +
                ", NoOfPatients=" + NoOfPatients +
                ", NoOfBeds=" + NoOfBeds +
                ", NoOfNurse=" + NoOfNurse +
                ", checkUpDoctorWard='" + checkUpDoctorWard + '\'' +
                '}';
    }
}
