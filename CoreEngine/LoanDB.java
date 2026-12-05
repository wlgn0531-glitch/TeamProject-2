package CoreEngine;
import java.util.HashMap;
/**
 * 대출 객체를 저장하는 클래스.
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/11/29)
 */
public class LoanDB
{   
    private HashMap<Integer,Loan> db;
    /**
     * LoanDB 클래스의 객체 생성자
     *
     */
    public LoanDB()
    {
        
    }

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
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void deleteLoan(int bookID)
    {
        db.remove(bookID);
    }

}