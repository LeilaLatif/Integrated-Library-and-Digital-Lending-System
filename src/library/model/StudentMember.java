package library.model;

public class StudentMember extends Member{
    public StudentMember(String memberId, String memberName){
        super(memberId, memberName);
    }

    @Override
    public int getBorrowLimit() {
        return 3; //3 books at a time
    }
    @Override
    public int getLoanDuration() {
        return 30; //30 days per book
    }

}
