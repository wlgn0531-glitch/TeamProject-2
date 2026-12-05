package CoreEngine;
import java.time.LocalDate;
/**
 * 대출 정보가 담겨있는 클래스.
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/11/29)
 */
public class Loan
{
    Book borrowedBook;
    User borrower;
    private LocalDate dueDate;
    private LocalDate loanDate;

    /**
     * Loan 클래스의 객체 생성자
     */
    public Loan(User borrower, Book borrowedBook)
    {
        this.borrower = borrower;
        this.borrowedBook = borrowedBook;
        this.loanDate = loanDate.now();
        this.dueDate = loanDate.plusDays(15);
        borrowedBook.loanData = this;
    }

    /**
     * Loan객체를 출력하는 메소드
     *
     */
    public void display()
    {
        System.out.println("대출일: " + loanDate);
        System.out.println("반납 예정일: " + dueDate);
    }

    /**
     * 대출자와 대출한 책을 각각 링크시키는 메소드
     *
     * @param  borrowedBook 링크시킬 대출 객체
     *         borrower 링크시킬 이용자 객체
     */
    public void connect(Book book, User user)
    {
        this.borrower = user;
        this.borrowedBook = book;
    }

    /**
     * 반납의 연체여부를 확인하는 메서드
     *
     * @return    boolean 연체여부
     */
    public boolean checkOverdue()
    {
        LocalDate today = LocalDate.now();
        if(today.isAfter(this.dueDate)){
            return true;
        }
        else{
            return false;
        }
    }

    /**
     * 연체일수를 계산하는 메서드
     *
     * @return    int : 연체일수
     */
    public long getOverdueDays()
    {
        long today = LocalDate.now().toEpochDay();
        long dueDate = this.dueDate.toEpochDay();
        long overdueDays = (long) (today - dueDate);
        return overdueDays;
    }

    /**
     * 대출한 날짜를 반환하는 메소드
     *
     * @return    LocalDate : 대출한 날짜
     */
    public LocalDate getLoanDate()
    {
        return this.loanDate;
    }

    /**
     * 대출자와의 링크, 대출한 책과의 링크를 모두 끊는 메소드
     *
     */
    public void disconnect()
    {
        this.borrowedBook = null;
        this.borrower = null;
    }

    /**
     * 장기대출시 반납일을 재설정하는 메소드
     *
     */
    public void setLongTermBorrowBookDueDate()
    {
        this.dueDate = loanDate.plusDays(90);
    }
}
