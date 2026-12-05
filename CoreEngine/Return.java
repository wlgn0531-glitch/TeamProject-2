package CoreEngine;

import java.time.LocalDate;

/**
 * 반납객체의 속성이 담겨있는 클래스
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/11/29)
 */
public class Return
{
    private Book returnBook;
    private User returnUser;
    private LocalDate loanDate;
    private LocalDate returnDate;
    private boolean overdue;

    /**
     * Return 클래스의 객체 생성자
     */
    public Return(Loan loan)
    {
        this.returnDate = LocalDate.now();
        this.returnBook = loan.borrowedBook;
        this.returnUser = loan.borrower;
        this.loanDate = loan.getLoanDate();
        if(loan.checkOverdue()){
            this.overdue = loan.checkOverdue();
        }
    } 

}
