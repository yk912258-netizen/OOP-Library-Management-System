package org.example;


public class Magazine extends LibraryItem {

    private int issueNumber;

    // Constructor
    public Magazine(String title, int issueNumber) {
        super(title);

        this.issueNumber = issueNumber;
    }

    // Getter
    public int getIssueNumber() {
        return issueNumber;
    }

    // Setter
    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    // Overriding Abstract Methods
    @Override
    public int getLoanPeriodDays() {
        return 7;
    }

    @Override
    public String getType() {
        return "Magazine";
    }
}

