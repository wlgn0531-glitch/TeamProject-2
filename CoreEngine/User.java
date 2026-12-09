package CoreEngine;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * 사용자 객체의 속성과 메소드가 담겨있는 User클래스.
 *
 * @author (202332029정지후,202332006정준영,2024320049박동규)
 * @version (2026/12/08)
 */
public class User 
{
    private String name;
    private String stID;
    Loan loanData;
    private LocalDate banDate;
    private ArrayList<Loan> loanList;
    /**
     * User 클래스의 객체 생성자
     * 
     * @param   stID : 이용자 학번
     *          name : 이용자 이름
     */
    public User(String stID, String name)
    {
        this.stID = stID;
        this.name = name;
        this.loanList = new ArrayList<Loan>();
    }

    /**
     * user객체를 출력하는 메소드
     *
     * @return user객체 정보
     */
    public String display()
    {
        return "학번: " + stID +
        "\n이름: " + name;
    }

    /**
     * 이용자가 대출 가능한지 알려주는 메소드
     *
     * @return  이용자가 대출 가능하다면 true 그렇지 않다면 false
     */
    public boolean checkMaxLoan()
    {
        return this.loanList.size() < 3;
    }

    /**
     * 대출한 책이 없는지 확인하는 메소드
     *
     * @return  대출한 책이 없다면 true 있다면 false
     */
    public boolean emptyLoanCheck()
    {
        return this.loanList.isEmpty();
    }


    /**
     * 이용자의 학번을 반환하는 메소드
     *
     * @return  이용자의 학번
     */
    public String getStID()
    {
        return stID;
    }

    /**
     * 대출 객체와 링크하는 메소드
     *
     * @param  loanData : 링크할 대출 객체
     */
    public void connect(Loan loanData)
    {
        loanList.add(loanData);
    }

    /**
     * 이용자의 대출제한 일자를 설정하는 메소드
     *
     * @param  overdueDays : 대출 제한 일 수
     */
    public void setBan(long overdueDays)
    {
        LocalDate today = LocalDate.now();
        this.banDate = today.plusDays(overdueDays);
    }

    /**
     * 대출 객체와 링크를 끊는 메소드
     *
     * @param  loanData : 링크를 끊을 대출 객체
     */
    public void disconnect(Loan loanData)
    {
        loanList.remove(loanData);
    }

}
