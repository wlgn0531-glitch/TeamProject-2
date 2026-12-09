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
    private Book returnedBook;
    private User returner;
    private LocalDate loanDate;
    private LocalDate returnDate;
    private boolean overdue;

    /**
     * Return 클래스의 객체 생성자
     * 
     * @param   loanData : 반납할 책에 링크 되어있는 대출객체
     */
    public Return(Loan loanData)
    {
        this.returnDate = LocalDate.now();
        this.returnedBook = loanData.borrowedBook;
        this.returner = loanData.borrower;
        this.loanDate = loanData.getLoanDate();
        if(loanData.checkOverdue()){
            this.overdue = loanData.checkOverdue();
        }
    } 

    /**
     * return객체를 출력하는 메소드
     *
     * @return return객체 정보
     */
    public String display()
    {
        String message = "";
        
        if(this.overdue != true){
            message = "정상반납";
        }
        else{
            message = "연체반납";
        }
        
        return returnedBook.display() +
        "\n대출일시 : " + loanDate + "\n" +
        "반납일시 : " + returnDate + "\n" +
        returner.display() + "\n" +
        "반납유형 : " + message + "\n" +
        "-----------------------------";
    }
}
