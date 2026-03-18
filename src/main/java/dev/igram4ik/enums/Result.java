package dev.igram4ik.enums;

import java.sql.ResultSet;

public enum Result {
    FAILED,
    SUCCESS;

    private String reason;
    private ResultSet sqlrset;

    public Result setSQLResultSet(ResultSet resultSet) {
        this.sqlrset = resultSet;
        return this;
    }

    public Result setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }
    public ResultSet getSQLResultSet() {
        return sqlrset;
    }
}
