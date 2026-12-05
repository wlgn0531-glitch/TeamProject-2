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
        Book book = bookDB.search(bookID);
        User user = userDB.search(userID);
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
            loan.display();

            loan.connect(book,user);            
            book.connect(loan);
            user.connect(loan);

            loanDB.addLoan(loan);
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
        int bookID = bookDB.getNewID();
        Book book = new Book(bookID, title, author);
        bookDB.addBook(book);
        System.out.println("신규 책 등록이 완료되었습니다!");
    }

    /**
     * 이용자를 신규 등록하는 메소드 
     *
     * @param  stID : 이용자의 학번 , name : 이용자의 이름
     */
    public void registerNewBorrower(String stID, String name)
    {   
        boolean alreadyUser = userDB.contains(stID);
        if(alreadyUser == true){
            System.out.println("이미 등록된 이용자 입니다");
        } else {
            User user = new User(stID,name);
            userDB.addUser(user);
            System.out.println("신규 이용자 등록이 완료되었습니다.");
        }
    }

    /**
     * 책을 반납하는 메소드
     *
     * @param  bookID  반납할 책 등록번호
     */
    public void returnBook(int bookID)
    {
        Book book = bookDB.search(bookID);
        if(book.loanData == null){
            System.out.println("대출 중인 책이 아님!");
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

            System.out.println("반납이 완료되었습니다!");
        }
    }

    /**
     * DB에서 이용자를 삭제하는 메소드
     *
     * @param  stID : 삭제할 이용자의 학번
     */
    public void deleteUser(String stID)
    {
        User user = userDB. search(stID);
        if(user == null){
            System.out.println("등록된 이용자가 아님!");
            return;
        }

        boolean checkResult = user.check();
        if(checkResult == true){
            System.out.println("대출중인 책이 있으므로 삭제할 수 없습니다.");
            return;
        }
        else{
            userDB.deleteUser(stID);
        }
        System.out.println("이용자 삭제가 완료되었습니다.");
    }

    /**
     * DB에서 책을 삭제하는 메소드
     *
     * @param  bookID : 삭제할 책의 책 등록번호
     */
    public void deleteBook(int bookID)
    {
        Book book = bookDB.search(bookID);
        if(book == null){
            System.out.println("등록된 책이 아님!");
            return;
        }

        boolean checkResult = book.check();
        if(checkResult == false){
            System.out.println("대출중인 책 이므로 삭제할 수 없습니다!");
            return;
        }
        else{
            bookDB.deleteBook(bookID);
        }
        System.out.println("책 삭제가 완료되었습니다");
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void displayBooksOnLoan()
    {
        bookDB.displayOnLoanBook();
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void displayBooksForLoan()
    {
        Iterator<Book> it = bookDB.getDB().iterator();
        while(it.hasNext()){
            Book book = it.next();
            boolean checkResult = book.check();
            if(checkResult){
                book.display();
                bookDB.updateAllBooksOnLoan = false;
            }
        }
        if(bookDB.updateAllBooksOnLoan){
            System.out.print("대출 중인 책이 없습니다.");
        }
    }
    
    /**
     * 책을 빌리는 메소드
     *
     * @param  stID : 학생의 학번
     *         bookID : 책 등록번호
     */
    public void longTermBorrowBook(String stID, int bookID)
    {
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
            
            loan.display();
            loanDB.addLoan(loan);
        }
    }
}

