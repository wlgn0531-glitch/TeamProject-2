import java.awt.*;
import javax.swing.*;
import javax.swing.JTextField;

/**
 * ReturnPanel 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class ReturnPanel extends JPanel
{
    private MyFrame frame;
    /**
     * ReturnPanel 클래스의 객체 생성자
     */
    public ReturnPanel(MyFrame frame)
    {
        BorderLayout bl = new BorderLayout(5,5);
        this.setLayout(bl);
        
        //입력 패널
        JPanel inputPanel = new JPanel();
        JLabel bookID = new JLabel("책 등록번호");
        JTextField inputBookID = new JTextField(20);
        JButton button = new JButton("입력");
        
        inputPanel.add(bookID);
        inputPanel.add(inputBookID);
        inputPanel.add(button);
        
        //책 정보 출력 패널
        JPanel bookInfoPanel = new JPanel();
        JLabel bookInfo = new JLabel("책 정보");
        
        bookInfoPanel.add(bookInfo);
        
        //반납 확인/취소 패널
        JPanel checkPanel = new JPanel();
        JButton returnButton = new JButton("반납");
        JButton cancelButton = new JButton("취소");
        
        cancelButton.addActionListener(new PanelChangeListener(frame, "main"));
        
        checkPanel.add(returnButton);
        checkPanel.add(cancelButton);
        
        
        this.add(inputPanel,bl.NORTH);
        this.add(bookInfoPanel,bl.CENTER);
        this.add(checkPanel,bl.SOUTH);
    }

}