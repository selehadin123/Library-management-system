import java.util.Date;
import java.util.List;

/**
 * @author pc
 * @version 1.0
 * @created 16-Dec-2026 10:43:02 PM
 */
public class Member extends Person {

  private MemberType memberType;
  private Date membershipStart;
  private Date membershipExpiry;
  public BorrowRecord m_BorrowRecord;
  public Reservation m_Reservation;
  public Notification m_Notification;

  public Member(){
  }

  public Member(MemberType memberType, Date membershipStart, Date membershipExpiry){
    this.memberType = memberType;
    this.membershipStart = membershipStart;
    this.membershipExpiry = membershipExpiry;
  }

  public MemberType getMemberType(){
    return memberType;
  }

  public void setMemberType(MemberType memberType){
    this.memberType = memberType;
  }

  public Date getMembershipStart(){
    return membershipStart;
  }

  public void setMembershipStart(Date membershipStart){
    this.membershipStart = membershipStart;
  }

  public Date getMembershipExpiry(){
    return membershipExpiry;
  }

  public void setMembershipExpiry(Date membershipExpiry){
    this.membershipExpiry = membershipExpiry;
  }

  public void finalize() throws Throwable {
    super.finalize();
  }

  public void registerMember(){
  }

  public void updateProfile(){
  }

  public void renewMembership(){
  }

  public List getBorrowHistory(){
    return null;
  }
}//end Member