package com.wipro.hostel.service;

import java.util.*;

import com.wipro.hostel.bean.HostelBean;
import com.wipro.hostel.dao.DAO;
import com.wipro.hostel.util.InvalidInputException;

public class Administrator {

    DAO dao = new DAO();

    public String addRecord(HostelBean bean) {

        try {
            if (bean == null || bean.getStudentName() == null ||
                bean.getRoomNo() == null || bean.getJoinDate() == null ||
                bean.getRentAmount() <= 0)
                throw new InvalidInputException();

            if (bean.getStudentName().length() < 2)
                return "INVALID STUDENT NAME";

            if (bean.getRoomNo().length() < 1)
                return "INVALID ROOM NUMBER";

            if (dao.recordExists(bean.getStudentName(), bean.getJoinDate()))
                return "ALREADY EXISTS";

            String id = dao.generateRecordID(bean.getStudentName(), bean.getJoinDate());
            bean.setRecordId(id);

            return dao.createRecord(bean);

        } catch (InvalidInputException e) {
            return "INVALID INPUT";
        }
    }

    public HostelBean viewRecord(String studentName, Date joinDate) {
        return dao.fetchRecord(studentName, joinDate);
    }

    public List<HostelBean> viewAllRecords() {
        return dao.fetchAllRecords();
    }
}
