/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.profile.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String DB_URL =
        "jdbc:derby://localhost:1527/StudentProfilesDB";

    private static final String DB_USER = "app";
    private static final String DB_PASS = "app";

    public static Connection getConnection()
            throws SQLException {

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("JDBC Driver not found.", e);
        }

        return DriverManager.getConnection(
                DB_URL, DB_USER, DB_PASS);
    }
}
