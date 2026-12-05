package CoreEngine;


/**
 * 책 객체의 속성과 메소드가 담겨있는 Book 클래스.
 *
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/11/29)
 */
public class Book implements Comparable
{
    private String author;
    private int bookID;
    private String title;
    Loan loanData;
    /**
     * Book 클래스의 객체 생성자
     */
    public Book(int bookID, String title, String author)
    {
        this.bookID = bookID;
        this.title = title;
        this.author = author;

    }

    /**
     * Book 객체를 출력하는 메소드
     *
     */
    public void display()
    {
        System.out.println("책 등록번호: " + bookID);
        System.out.println("책 제목: " + title);
        System.out.println("저자: " + author);
    }

    /**
     * 책이 대출 가능한지 알려주는 메소드
     *
     * @return  boolean : 책이 대출 가능하다면 true 그렇지 않다면 false
     */
    public boolean check()
    {
        if(this.loanData == null){
            return true;
        }
        return false;
    }

    /**
     * 책의 등록번호를 반환하는 메소드
     *
     * @return    int : 책 등록번호
     */
    public int getBookID()
    {
        return bookID;
    }

    /**
     * 대출객체와 링크를 연결하는 메소드
     *
     * @param  loan : 링크시킬 대출객체
     */
    public void connect(Loan loan)
    {
        this.loanData = loan;
    }

    /**
     * 대출객체와 링크를 끊는 메소드
     *
     */
    public void disconnect()
    {
        this.loanData = null;
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public int compareTo(Object obj)
    {
        Book book = (Book)obj;
        if(book.bookID == this.bookID){
            return 0;
        } else if(book.bookID < this.bookID){
            return 1;
        } else{
            return -1;
        }
    }  
    

}