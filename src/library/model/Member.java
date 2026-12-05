package library.model;

public abstract class Member {
    private String memberId;
    private String memberName;
    private String memberFines;

    public Member(String memberId, String memberName) {
        if (memberId == null||memberId.isBlank()) {
            throw new IllegalArgumentException("Member ID cannot be empty");
        }
        this.memberId = memberId;
        if (memberName == null||memberName.isBlank()) {
            throw new IllegalArgumentException("Member name cannot be empty");
        }
        this.memberName = memberName;
    }
    public void setMemberFines(String memberFines) {
        this.memberFines = memberFines;
    }
    public String getMemberId() {
        return memberId;
    }
    public String getMemberName() {
        return memberName;
    }
    public String getMemberFines() {
        return memberFines;
    }

    public abstract int getBorrowLimit(); //n* of books borrowed limit
    public abstract int getLoanDuration(); //n* of days a book can be borrowed limit
}
