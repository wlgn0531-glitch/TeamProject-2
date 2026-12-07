
package CoreEngine;
import java.util.TreeSet;
import java.util.Iterator;

/**
 * 책 객체를 저장하는 클래스.
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/11/29)
 */
public class BookDB
{      
    private int nextID = 0;
    TreeSet<Book> db;
    boolean updateAllBooksOnLoan;
    /**
     * BookDB 클래스의 객체 생성자
     *
     */
    public BookDB()
    {

    }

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
     * @return   찾은 책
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
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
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
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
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
                message += book.display() + 
                "\n";

                updateAllBooksOnLoan = true;
            }
        }
        
        if(updateAllBooksOnLoan == false){
            message += "대출 중인 책이 없습니다.";
        }
        return message+ "\n---------------------------";
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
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
                            "\n";

                updateAllBooksOnLoan = false;
            }
        }
        if(updateAllBooksOnLoan == true){
            message += "대출 가능한 책이 없습니다.";
        }
        return message + "\n---------------------------";
    }

    
}