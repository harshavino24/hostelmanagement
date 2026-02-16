package com.wipro.hostel.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.wipro.hostel.bean.HostelBean;
import com.wipro.hostel.util.DBUtil;

public class DAO {
	public String createRecord(HostelBean bean) {

	    try (Connection con = DBUtil.getDBConnection()) {

	        String sql = "INSERT INTO HOSTEL_TB VALUES(?,?,?,?,?,?)";
	        PreparedStatement ps = con.prepareStatement(sql);

	        ps.setString(1, bean.getRecordId());
	        ps.setString(2, bean.getStudentName());
	        ps.setString(3, bean.getRoomNo());
	        ps.setDate(4, new java.sql.Date(bean.getJoinDate().getTime()));
	        ps.setDouble(5, bean.getRentAmount());
	        ps.setString(6, bean.getRemarks());

	        int result = ps.executeUpdate();

	        if (result > 0)
	            return bean.getRecordId();
	        else
	            return "FAIL";

	    } catch (Exception e) {
	        return "FAIL";
	    }
	}
	public String generateRecordID(String studentName, java.util.Date date) {

	    String id = "";
	    try (Connection con = DBUtil.getDBConnection()) {

	        DateFormat f = new SimpleDateFormat("yyyyMMdd");
	        String datePart = f.format(date);

	        Statement st = con.createStatement();
	        ResultSet rs = st.executeQuery("SELECT HOSTEL_SEQ.NEXTVAL FROM DUAL");

	        int seq = 0;
	        if (rs.next())
	            seq = rs.getInt(1);

	        id = datePart +
	                studentName.substring(0, 2).toUpperCase() +
	                seq;

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return id;
	}
	public boolean recordExists(String studentName, java.util.Date date) {

	    boolean exists = false;

	    try (Connection con = DBUtil.getDBConnection()) {

	        String sql = "SELECT * FROM HOSTEL_TB WHERE STUDENTNAME=? AND JOINDATE=?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, studentName);
	        ps.setDate(2, new java.sql.Date(date.getTime()));

	        ResultSet rs = ps.executeQuery();
	        exists = rs.next();

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return exists;
	}
	public HostelBean fetchRecord(String studentName, java.util.Date joinDate) {

	    HostelBean bean = null;

	    try (Connection con = DBUtil.getDBConnection()) {

	        String sql = "SELECT * FROM HOSTEL_TB WHERE STUDENTNAME=? AND JOINDATE=?";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, studentName);
	        ps.setDate(2, new java.sql.Date(joinDate.getTime()));

	        ResultSet rs = ps.executeQuery();

	        if (rs.next()) {
	            bean = new HostelBean();
	            bean.setRecordId(rs.getString(1));
	            bean.setStudentName(rs.getString(2));
	            bean.setRoomNo(rs.getString(3));
	            bean.setJoinDate(rs.getDate(4));
	            bean.setRentAmount(rs.getDouble(5));
	            bean.setRemarks(rs.getString(6));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return bean;
	}
	public List<HostelBean> fetchAllRecords() {

	    List<HostelBean> list = new ArrayList<>();

	    try (Connection con = DBUtil.getDBConnection()) {

	        String sql = "SELECT * FROM HOSTEL_TB";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            HostelBean bean = new HostelBean();
	            bean.setRecordId(rs.getString(1));
	            bean.setStudentName(rs.getString(2));
	            bean.setRoomNo(rs.getString(3));
	            bean.setJoinDate(rs.getDate(4));
	            bean.setRentAmount(rs.getDouble(5));
	            bean.setRemarks(rs.getString(6));

	            list.add(bean);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return list;
	}


}
