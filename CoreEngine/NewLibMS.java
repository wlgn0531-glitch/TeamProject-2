package CoreEngine;

import java.util.*;

/**
 * 도서관 관리 시스템 클래스
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/11/29)
 */
public class NewLibMS
{
    private String libName;
    private BookDB bookDB;
    private LoanDB loanDB;
    private UserDB userDB;
    private ReturnDB returnDB;
    private String message;

    /**
     * NewLibMS 클래스의 객체 생성자
     *
     */
    public NewLibMS(){
        this.libName = "";
        this.bookDB = new BookDB();
        bookDB.setBookDB();
        this.loanDB = new LoanDB();
        loanDB.setLoanDB();
        this.userDB = new UserDB();
        userDB.setUserDB();
        this.returnDB = new ReturnDB();
        returnDB.setReturnDB();
    }

    /**
     * 책을 빌리는 메소드
     *
     * @param  userID : 학생의 학번
     *         bookID : 책 번호
     * 
     */
    public void borrowBook(String userID,int bookID)
    {   
        message = "";
        Book borrowedBook = bookDB.search(bookID);
        User borrower = userDB.search(userID);

        boolean resultBook = borrowedBook.check();
        boolean resultUser = borrower.checkMaxLoan();

        if(resultBook == false && resultUser==false){
            System.out.println("책과 이용자 모두 대출 불가능한 상태입니다!\n");
        }
        else if(resultBook == true && resultUser == false){
            System.out.println("이용자가 대출 불가능한 상태입니다!\n");
        }
        else if(resultBook == false && resultUser == true){
            System.out.println("책이 대출 불가능한 상태입니다!\n");
        }
        else{
            Loan loan = new Loan(borrower, borrowedBook);

            loan.connect(borrowedBook,borrower);            
            borrowedBook.connect(loan);
            borrower.connect(loan);

            loanDB.addLoan(loan);

            message += borrowedBook.display() + 
            "\n" + borrower.display() +
            "\n" + loan.display() + 
            "\n<<대출이 완료되었습니다>>\n----------------------------\n";
        }
    }

    /**
     * 책을 등록하는 메소드
     *
     * @param  title : 책의 제목
     *         author : 책의 저자
     * 
     */
    public void registerNewBook(String title, String author)
    {   
        message = "";
        int bookID = bookDB.getNewID();
        Book book = new Book(bookID, title, author);
        bookDB.addBook(book);
        message += "신규 책 등록이 완료되었습니다!\n";
    }

    /**
     * 이용자를 신규 등록하는 메소드 
     *
     * @param  stID : 이용자의 학번 , name : 이용자의 이름
     */
    public void registerNewBorrower(String stID, String name)
    {   
        message = "";
        boolean alreadyUser = userDB.contains(stID);
        if(alreadyUser == true){
            message += "이미 등록된 이용자 입니다\n";
        } else {
            User user = new User(stID,name);
            userDB.addUser(user);
            message += "신규 이용자 등록이 완료되었습니다.\n";
        }
    }

    /**
     * 책을 반납하는 메소드
     *
     * @param  bookID  반납할 책 등록번호
     */
    public void returnBook(int bookID)
    {   
        message = "";
        Book book = bookDB.search(bookID);
        if(book.loanData == null){
            System.out.println("대출 중인 책이 아님!\n");
        }else{
            Loan loanData = book.loanData;
            User borrower = loanData.borrower;
            boolean overdue = loanData.checkOverdue();

            if(overdue){
                long overdueDays = loanData.getOverdueDays();
                borrower.setBan(overdueDays);
            }
            Return returnData = new Return(loanData);

            returnDB.addReturn(returnData);

            borrower.disconnect(loanData);
            book.disconnect();
            loanData.disconnect();

            loanDB.deleteLoan(bookID);

            message += book.display() + 
            "\n" + borrower.display() + 
            "\n<<반납이 완료되었습니다>>\n----------------------------\n";
        }
    }

    /**
     * DB에서 이용자를 삭제하는 메소드
     *
     * @param  stID : 삭제할 이용자의 학번
     */
    public void deleteUser(String stID)
    {   
        message = "";
        User user = userDB. search(stID);
        if(user == null){
            message += "등록된 이용자가 아님!\n";
            return;
        }

        boolean checkResult = user.check();
        if(checkResult == false){
            message += "대출중인 책이 있으므로 삭제할 수 없습니다.\n";
            return;
        }
        else{
            userDB.deleteUser(stID);
        }
        message += "이용자 삭제가 완료되었습니다.\n";
    }

    /**
     * DB에서 책을 삭제하는 메소드
     *
     * @param  bookID : 삭제할 책의 책 등록번호
     */
    public void deleteBook(int bookID)
    {   
        message = "";
        Book book = bookDB.search(bookID);
        if(book == null){
            message += "등록된 책이 아님!\n";
            return;
        }

        boolean checkResult = book.check();
        if(checkResult == false){
            message += "대출중인 책 이므로 삭제할 수 없습니다!\n";
            return;
        }
        else{
            bookDB.deleteBook(bookID);
        }
        message += "책 삭제가 완료되었습니다\n";
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void displayBooksOnLoan()
    {   
        message = bookDB.displayOnLoanBook();
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void displayBooksForLoan()
    {   
        message = bookDB.displayForLoanBook();
    }

    /**
     * 책을 빌리는 메소드
     *
     * @param  stID : 학생의 학번
     *         bookID : 책 등록번호
     */
    public void longTermBorrowBook(String stID, int bookID)
    {   
        message = "";
        Book book = bookDB.search(bookID);
        User user = userDB.search(stID);
        book.display();
        user.display();
        boolean resultBook = book.check();
        boolean resultUser = user.check();

        if(resultBook == false && resultUser==false){
            System.out.println("책과 이용자 모두 대출 불가능한 상태입니다!");
        }
        else if(resultBook == true && resultUser == false){
            System.out.println("이용자가 대출 불가능한 상태입니다!");
        }
        else if(resultBook == false && resultUser == true){
            System.out.println("책이 대출 불가능한 상태입니다!");
        }
        else{
            Loan loan = new Loan(user, book);

            book.connect(loan);
            loan.connect(book,user);            
            user.connect(loan);

            loan.setLongTermBorrowBookDueDate();

            message += book.display() + 
            "\n" + user.display() +
            "\n" + loan.display() + 
            "\n<<대출이 완료되었습니다>>\n----------------\n";
            
            loanDB.addLoan(loan);
        }
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public String getMessage()
    {
        return message;
    }

}
