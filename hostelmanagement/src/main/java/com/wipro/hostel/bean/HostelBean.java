package com.wipro.hostel.bean;

import java.util.Date;

public class HostelBean {

    private String recordId;
    private String studentName;
    private String roomNo;
    private Date joinDate;
    private double rentAmount;
    private String remarks;

    // Default Constructor
    public HostelBean() {
    }

    // Parameterized Constructor
    public HostelBean(String recordId, String studentName, String roomNo,
                      Date joinDate, double rentAmount, String remarks) {
        this.recordId = recordId;
        this.studentName = studentName;
        this.roomNo = roomNo;
        this.joinDate = joinDate;
        this.rentAmount = rentAmount;
        this.remarks = remarks;
    }

    // Getter and Setter for recordId
    public String getRecordId() {
        return recordId;
    }

    public void setRecordId(String recordId) {
        this.recordId = recordId;
    }

    // Getter and Setter for studentName
    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    // Getter and Setter for roomNo
    public String getRoomNo() {
        return roomNo;
    }

    public void setRoomNo(String roomNo) {
        this.roomNo = roomNo;
    }

    // Getter and Setter for joinDate
    public Date getJoinDate() {
        return joinDate;
    }

    public void setJoinDate(Date joinDate) {
        this.joinDate = joinDate;
    }

    // Getter and Setter for rentAmount
    public double getRentAmount() {
        return rentAmount;
    }

    public void setRentAmount(double rentAmount) {
        this.rentAmount = rentAmount;
    }

    // Getter and Setter for remarks
    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }
}
