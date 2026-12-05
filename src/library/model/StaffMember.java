package library.model;

public class StaffMember extends Member {
    public StaffMember(String memberId, String memberName){
        super(memberId, memberName);
    }

    @Override
    public int getBorrowLimit() {
        return 7; //7 books at a time
    }
    @Override
    public int getLoanDuration() {
        return 60; //6o days per book
    }
}
