package dev.igram4ik.enums;

public enum DatabaseType {
    MySQL("com.mysql.cj.jdbc.Driver", null),
    Mariadb("org.mariadb.jdbc.Driver", "org.mariadb.jdbc.MariaDbDataSource"),
    PostgresSQL("org.postgresql.Driver", "org.postgresql.ds.PGSimpleDataSource"),
    SQLite("org.sqlite.JDBC", "org.postgresql.ds.PGSimpleDataSource"),
    H2("org.h2.Driver", "org.h2.jdbcx.JdbcDataSource");

    private final String Driver;
    private final String DataSource;

    DatabaseType(String Driver, String Datasource) {
        this.DataSource = Datasource;
        this.Driver = Driver;
    }

    public String getDriver() {
        return this.Driver;
    }
    public String getDataSourceClassName() {
        return this.DataSource;
    }
}
