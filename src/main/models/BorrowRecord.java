package main.models;

import java.text.SimpleDateFormat;
import java.util.Date;

public class BorrowRecord {
    private String bookId;
    private String memberId;
    private Date issueDate;
    private Date dueDate;

    public BorrowRecord(String bookId, String memberId, Date issueDate, Date dueDate) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.issueDate = issueDate;
        this.dueDate = dueDate;
    }

    // Getters
    public String getBookId() {
        return bookId;
    }

    public String getMemberId() {
        return memberId;
    }

    public Date getIssueDate() {
        return issueDate;
    }

    public Date getDueDate() {
        return dueDate;
    }

    // Setters
    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    @Override
    public String toString() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return "BorrowRecord{" +
                "bookId='" + bookId + '\'' +
                ", memberId='" + memberId + '\'' +
                ", issueDate=" + dateFormat.format(issueDate) +
                ", dueDate=" + dateFormat.format(dueDate) +
                '}';
    }
}
