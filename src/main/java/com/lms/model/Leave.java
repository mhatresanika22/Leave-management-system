package com.lms.model;

public class Leave {
    private int userId;
    private String reason, fromDate, toDate;

    public Leave(int userId, String reason, String fromDate, String toDate) {
        this.userId = userId;
        this.reason = reason;
        this.fromDate = fromDate;
        this.toDate = toDate;
    }

    public int getUserId() { return userId; }
    public String getReason() { return reason; }
    public String getFromDate() { return fromDate; }
    public String getToDate() { return toDate; }
}
