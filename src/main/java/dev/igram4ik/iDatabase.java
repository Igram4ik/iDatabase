package dev.igram4ik;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import dev.igram4ik.enums.DatabaseType;
import dev.igram4ik.enums.Result;
import org.intellij.lang.annotations.Language;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class iDatabase {

    private final HikariDataSource dataSource;
    private final HikariConfig config;
    private final List<String> sqlListOfTables = new ArrayList<>();
    private final Logger logger;
    private final String[] tables;
    private boolean debug = false;

    public iDatabase(
            String PoolName,
            @Nullable DatabaseType Type,
            @Nullable String FilePath,
            @Nullable String Host,
            int Port,
            @Nullable String Username,
            @Nullable String Password,
            String DatabaseName,
            boolean isSSL,
            @Nullable String CustomDriverClass,
            @Nullable String[] ConnectionArgs,
            @Nullable Logger logger,
            boolean DebugMode,
            @Nullable @Language("SQL") String... SQLTablesArray
    ) throws Exception {
        this.logger = logger;
        this.config = new HikariConfig();
        this.tables = SQLTablesArray;
        this.debug = DebugMode;

        if (Type != DatabaseType.H2 && Type != DatabaseType.SQLite) {
            this.config.setUsername(Username);
            this.config.setPassword(Password);
        }

        config.setPoolName(PoolName);
        if (Type == null) Type = DatabaseType.MySQL;

        if (CustomDriverClass != null)
            config.setDriverClassName(CustomDriverClass);
        else config.setDriverClassName(Type.getDriver());

        if (Type == DatabaseType.MySQL)
            config.setJdbcUrl("jdbc:mysql://" + Host + ":" + Port + "/" + DatabaseName + "?"
                + "useSSL=" + isSSL + "&serverTimezone=UTC+3");// TODO: add and optimize + (ConnectionArgs == null ? "" : "&" + Arrays.toString(ConnectionArgs)));
        else if (Type == DatabaseType.H2 ||  Type == DatabaseType.SQLite) {
            config.setDataSourceClassName(Type.getDataSourceClassName());
            // TODO: add h2/sqlite datasource
            throw new Exception("temporary");
        }
        else {
            config.setDataSourceClassName(Type.getDataSourceClassName());

            config.addDataSourceProperty("serverName", Host);
            config.addDataSourceProperty("databaseName", DatabaseName);
            if (Type ==  DatabaseType.Mariadb)
                config.addDataSourceProperty("port", Port);
            else if (Type == DatabaseType.PostgresSQL)
                config.addDataSourceProperty("portNumber", Port);
        }

        this.dataSource = new HikariDataSource(config);
    }

    public Result init() {
        try (var connection = this.dataSource.getConnection()) {
            if (debug) logger.info("connection {} has been created.", connection.getMetaData().getURL());
            try (var statement = connection.createStatement()) {
                if (debug) logger.info("statement {} has been created.", statement.toString());
                int successTables = 0;
                for (@Language("SQL") String table : this.tables) {
                    try {
                        statement.execute(table);
                        if (debug) logger.warn("SQL Table {} has been created.", table);
                        successTables++;
                    }  catch (SQLException SQLE) {
                        logger.warn("SQL Table {} has been failed on creation.", table);
                    }
                }
                if (successTables != this.tables.length) {
                    return Result.FAILED.setReason("SQL Tables have been not created of all");
                }
            }
            return Result.SUCCESS;
        } catch (SQLException SQLE) {
            logger.error("Error on connection: {}", SQLE.getMessage());
            return Result.FAILED.setReason(SQLE.getMessage());
        }
    }

    /**
     * @param Request {@code SQL} string request
     * @param args object arguments for SQL request
     *
    * @return {@link Result} of SQL connection execution.
    * */
    public Result submitSQLQuery(@Language("SQL") String Request, Object... args) {
        try (var connection = dataSource.getConnection()) {
            try (var statement = connection.prepareStatement(Request)) {
                var index = 1;
                for (Object arg : args) {
                    statement.setObject(index, arg);
                    index++;
                }
                var resultSet = statement.executeQuery();
                return Result.SUCCESS.setSQLResultSet(resultSet);
            }
        } catch (SQLException SQLE) {
            logger.error("Error on submitting SQL request querying: {}", SQLE.getMessage());
            return Result.FAILED.setReason(SQLE.getMessage());
        }
    }

    /**
     * @param Request {@code SQL} string request
     * @param args object arguments for SQL request
     *
     * @return {@link Result} of SQL connection execution.
     * */
    public Result submitSQLUpdate(@Language("SQL") String Request, Object... args) {
        try (var connection = dataSource.getConnection()) {
            try (var statement = connection.prepareStatement(Request)) {
                var index = 1;
                for (Object arg : args) {
                    statement.setObject(index, arg);
                    index++;
                }
                statement.executeUpdate();
                return Result.SUCCESS;
            }
        } catch (SQLException SQLE) {
            logger.error("Error on submitting SQL request updating: {}", SQLE.getMessage());
            return Result.FAILED.setReason(SQLE.getMessage());
        }
    }

    public Result close() {
        this.dataSource.close();
        if (debug) logger.warn("iDatabase Datasource has been closed.");
        return Result.SUCCESS;
    }
}
