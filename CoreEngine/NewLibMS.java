package CoreEngine;

import java.util.*;

/**
 * 도서관 관리 시스템 클래스
 *
 * @author (202332029정지후,202332006정준영,2024320049박동규)
 * @version (2026/12/08)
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

        if(borrower != null && borrowedBook != null){
            borrowedBook.display();
            borrower.display();

            boolean resultBook = borrowedBook.check();
            boolean resultUser = borrower.checkMaxLoan();

            if(resultBook == false && resultUser==false){
                message += "책과 이용자 모두 대출 불가능한 상태입니다!\n";
            }
            else if(resultBook == true && resultUser == false){
                message += "이용자가 대출 불가능한 상태입니다!\n";
            }
            else if(resultBook == false && resultUser == true){
                message += "책이 대출 불가능한 상태입니다!\n";
            }
            else{
                Loan loan = new Loan(borrower, borrowedBook);

                borrowedBook.connect(loan);
                loan.connect(borrowedBook,borrower);            
                borrower.connect(loan);

                message += borrowedBook.display() + 
                "\n" + borrower.display() +
                "\n" + loan.display() + 
                "\n<<대출이 완료되었습니다>>\n----------------------------\n";

                loanDB.addLoan(loan);
            }
        }
        else if(borrower == null && borrowedBook != null){
            message += "이용자를 찾을 수 없음!\n";
        }
        else if(borrower != null && borrowedBook == null){
            message += "책을 찾을 수 없음!\n";
        }
        else if(borrower == null && borrowedBook == null){
            message += "이용자와 책을 찾을 수 없음!\n";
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
        Book returnedBook = bookDB.search(bookID);
        if(returnedBook.loanData == null){
            message += "대출 중인 책이 아님!\n";
        }else{
            Loan loanData = returnedBook.loanData;
            User returner = loanData.borrower;
            boolean overdue = loanData.checkOverdue();

            if(overdue == true){
                long overdueDays = loanData.getOverdueDays();
                returner.setBan(overdueDays);
            }
            Return returnData = new Return(loanData);

            returnDB.addReturn(returnData);

            returner.disconnect(loanData);
            returnedBook.disconnect();
            loanData.disconnect();

            loanDB.deleteLoan(bookID);

            message += returnedBook.display() + 
            "\n" + returner.display() + 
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

        boolean emptyLoanResult = user.emptyLoanCheck();
        if(emptyLoanResult == false){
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
     * 대출중인 책 출력
     *
     */
    public void displayBooksOnLoan()
    {   
        message = bookDB.displayOnLoanBook();
    }

    /**
     * 대출 가능한 책 출력
     */
    public void displayBooksForLoan()
    {   
        message = bookDB.displayForLoanBook();
    }

    /**
     * 책을 장기대출하는 메소드
     *
     * @param  stID : 학생의 학번
     *         bookID : 책 등록번호
     */
    public void longTermBorrowBook(String stID, int bookID)
    {   
        message = "";

        Book borrowedBook = bookDB.search(bookID);
        User borrower = userDB.search(stID);

        borrowedBook.display();
        borrower.display();

        if(borrower != null && borrowedBook != null){
            borrowedBook.display();
            borrower.display();

            boolean resultBook = borrowedBook.check();
            boolean resultUser = borrower.checkMaxLoan();

            if(resultBook == false && resultUser==false){
                message += "책과 이용자 모두 대출 불가능한 상태입니다!\n";
            }
            else if(resultBook == true && resultUser == false){
                message += "이용자가 대출 불가능한 상태입니다!\n";
            }
            else if(resultBook == false && resultUser == true){
                message += "책이 대출 불가능한 상태입니다!\n";
            }
            else{
                Loan loan = new Loan(borrower, borrowedBook);

                borrowedBook.connect(loan);
                loan.connect(borrowedBook,borrower);

                borrower.connect(loan);

                loan.setLongTermBorrowBookDueDate();

                message += borrowedBook.display() + 
                "\n" + borrower.display() +
                "\n" + loan.display() + 
                "\n<<장기대출이 완료되었습니다>>\n----------------\n";

                loanDB.addLoan(loan);
            }
        }
        else if(borrower == null && borrowedBook != null){
            message += "이용자를 찾을 수 없음!\n";
        }
        else if(borrower != null && borrowedBook == null){
            message += "책을 찾을 수 없음!\n";
        }
        else if(borrower == null && borrowedBook == null){
            message += "이용자와 책을 찾을 수 없음!\n";
        }
    }

    /**
     * 대출과 반납의 기록을 출력하는 메소드
     */
    public String usedHistory()
    {
        return message = returnDB.usedHistory();
    }


    /**
     * GUI에 표시할 메시지를 반환하는 메소드
     *
     * @return  GUI에 표시할 메시지
     */
    public String getMessage()
    {
        return message;
    }
}
