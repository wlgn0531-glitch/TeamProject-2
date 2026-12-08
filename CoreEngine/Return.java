package CoreEngine;

import java.time.LocalDate;

/**
 * 반납객체의 속성이 담겨있는 클래스
 *
 * @author (202332029정지후,202332006정준영,2024320049박동규)
 * @version (2026/12/08)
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
    public Return(Loan loanData)
    {
        this.returnDate = LocalDate.now();
        this.returnBook = loanData.borrowedBook;
        this.returnUser = loanData.borrower;
        this.loanDate = loanData.getLoanDate();
        if(loanData.checkOverdue()){
            this.overdue = loanData.checkOverdue();
        }
    } 
}
