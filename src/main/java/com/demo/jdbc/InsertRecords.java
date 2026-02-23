package com.demo.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class InsertRecords {
    static void main(String[] args) {
        String insertStu="insert into Student(stuId,stuName,marks) values (?,?,?)";
        try(
                Connection con= DriverManager.getConnection("jdbc:mysql://localhost:3307/trainingsql","root","root");
                PreparedStatement pst=con.prepareStatement(insertStu);
                ){

            pst.setInt(1,123);
            pst.setString(2,"ram");
            pst.setInt(3,95);
            pst.addBatch();

            pst.setInt(1,124);
            pst.setString(2,"suriya");
            pst.setInt(3,75);
            pst.addBatch();

            pst.setInt(1,125);
            pst.setString(2,"priya");
            pst.setInt(3,80);
            pst.addBatch();

            pst.setInt(1,126);
            pst.setString(2,"dhilip");
            pst.setInt(3,92);
            pst.addBatch();

            pst.setInt(1,127);
            pst.setString(2,"rohini");
            pst.setInt(3,88);
            pst.addBatch();


            con.setAutoCommit(false);
            try{
                pst.executeBatch();
                con.commit();
            }catch (SQLException s){
                con.rollback();
                con.setAutoCommit(true);
                s.printStackTrace();
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
