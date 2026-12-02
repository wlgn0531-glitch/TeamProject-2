import javax.swing.*;
import java.awt.*;

/**
 * LoanPanel 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class LoanPanel extends JPanel
{   
    private MyFrame frame;
    /**
     * LoanPanel 클래스의 객체 생성자
     */
    public LoanPanel(MyFrame frame)
    {   
        BorderLayout bl = new BorderLayout(5,5);
        this.setLayout(bl);
        
        // 입력 패널
        JPanel inputPanel = new JPanel();
        
        JLabel stID = new JLabel("학번");
        JTextField inputStID = new JTextField(20);
        JLabel bookID = new JLabel("책 등록번호");
        JTextField inputBookID = new JTextField(20);
        JButton button = new JButton("입력");
        
        inputPanel.setBackground(Color.GREEN);
        inputPanel.add(stID);
        inputPanel.add(inputStID);
        inputPanel.add(bookID);
        inputPanel.add(inputBookID);
        inputPanel.add(button);
        
        //책 정보 출력 패널
        JPanel bookInfoPanel = new JPanel();
        
        JLabel bookInfoLabel = new JLabel("책 정보");
        bookInfoPanel.add(bookInfoLabel);
        
        //대출 확인/취소 패널
        JPanel checkPanel = new JPanel();
        
        JButton loanButton = new JButton("대출");
        JButton cancelButton = new JButton("취소");
        
        cancelButton.addActionListener(new PanelChangeListener(frame, "main"));
        
        checkPanel.add(loanButton);
        checkPanel.add(cancelButton);
        
        this.add(checkPanel,bl.SOUTH);
        this.add(bookInfoPanel,bl.CENTER);
        this.add(inputPanel,bl.NORTH);
    }

}