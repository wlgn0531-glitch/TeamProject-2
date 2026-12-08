package CoreEngine;
import java.util.TreeSet;
import java.util.Iterator;

/**
 * 책 객체를 저장하는 클래스.
 *
 * @author (202332029정지후,202332006정준영,2024320049박동규)
 * @version (2026/12/08)
 */
public class BookDB
{      
    private int nextID = 0;
    TreeSet<Book> db;
    boolean updateAllBooksOnLoan;
    
    /**
     * 책을 저장할 데이터베이스를 초기화하는 메소드
     *
     */
    public void setBookDB()
    {
        this.db = new TreeSet<Book>();
    }

    /**
     * 책 찾는 메소드
     *
     * @param    bookID : 찾을 책 아이다
     * @return   찾은 책 객체
     */
    public Book search(int bookID)
    {   
        for(Book book : db){
            if(book.getBookID() == bookID){
                return book;
            }
        }
        return null;
    }

    /**
     * bookID를 할당하는 메소드
     *
     * @return    int : 등록할 책에 부여할 책 등록번호
     */
    public int getNewID()
    {
        this.nextID += 1;
        return nextID;
    }

    /**
     * 책을 bookDB에 추가하는 메소드
     *
     * @param  book : bookDB에 추가할 책
     */
    public void addBook(Book book)
    {
        db.add(book);
    }

    /**
     * 세팅된 bookDB를 반환하는 메소드
     *
     * @return    TreeSet<Book> : 세팅된 bookDB
     */
    public TreeSet<Book> getDB()
    {
        return db;
    }

    /**
     * 책 객체를 삭제하는 메소드
     *
     * @param  bookID : 삭제할 책의 책 등록번호
     */
    public void deleteBook(int bookID)
    {
        Book book = search(bookID);
        if(book != null){
            db.remove(book);
        }
    }

    /**
     * 대출중인 책 출력
     *
     * @return    대출중인 책 목록 또는 해당하는 책 없음 메시지
     */
    public String displayOnLoanBook()
    {   
        String message = "";
        Iterator<Book> it = db.iterator();
        updateAllBooksOnLoan = false;
        while(it.hasNext()){
            Book book = it.next();
            boolean checkResult = book.check();
            if(checkResult == false){
                message += book.display() + "\n" + book.loanData.borrower.display()+
                "\n-----------------------------\n";

                updateAllBooksOnLoan = true;
            }
        }
        
        if(updateAllBooksOnLoan == false){
            message += "대출 중인 책이 없습니다.";
        }
        return message;
    }

    /**
     * 대출 가능한 책 출력
     *
     * @return    대출 가능한 책 목록 또는 해당하는 책 없음 메시지
     */
    public String displayForLoanBook()
    {
        String message = "";
        Iterator<Book> it = db.iterator();
        updateAllBooksOnLoan = true;
        while(it.hasNext()){
            Book book = it.next();
            boolean checkResult = book.check();
            if(checkResult == true){
                message += book.display() + 
                            "\n-----------------------------\n";

                updateAllBooksOnLoan = false;
            }
        }
        if(updateAllBooksOnLoan == true){
            message += "대출 가능한 책이 없습니다.";
        }
        return message;
    }
}