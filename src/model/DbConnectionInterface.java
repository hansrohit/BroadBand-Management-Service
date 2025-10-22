package model;

import java.sql.Connection;

public interface DbConnectionInterface {
    Connection getConnection();
}
