package CoreEngine;
import java.util.HashMap;
/**
 * 대출 객체를 저장하는 클래스.
 *
 * @author (202332029정지후,202332006정준영,2024320049박동규)
 * @version (2026/12/08)
 */
public class LoanDB
{   
    private HashMap<Integer,Loan> db;
    
    /**
     * 대출 객체를 저장할 데이터베이스를 초기화하는 메소드
     *
     */
    public void setLoanDB()
    {
        this.db = new HashMap<Integer,Loan>();
    }

    /**
     * 대출 객체를 loanDB에 추가하는 메소드
     *
     * @param  loan : LoanDB에 추가할 대출 객체
     */
    public void addLoan(Loan loan)
    {   
        db.put(loan.borrowedBook.getBookID(),loan);
    }

    /**
     * 책 등록번호로 링크된 대출객체를 찾음
     *
     * @param  bookID 대출된 도서의 책 등록번호
     * @return Loan   대출된 도서와 링크된 대출객체
     */
    public Loan search(int bookID)
    {
        return db.get(bookID);
    }

    /**
     * 대출DB에서 대출객체를 삭제하는 메소드
     *
     * @param  bookID : 삭제할 대출객체의 책 고유번호
     */
    public void deleteLoan(int bookID)
    {
        db.remove(bookID);
    }

}