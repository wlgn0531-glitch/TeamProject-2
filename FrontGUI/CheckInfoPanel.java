package FrontGUI;

import javax.swing.*;
import java.awt.*;

/**
 * CheckInfoPanel 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class CheckInfoPanel extends JPanel
{
    private MyFrame frame;
    /**
     * CheckInfoPanel 클래스의 객체 생성자
     */
    public CheckInfoPanel(MyFrame frame)
    {
        BorderLayout bl = new BorderLayout(5,5);
        this.setLayout(bl);
        
        //입력 패널
        JPanel inputPanel = new JPanel();
        JLabel bookID = new JLabel("책 등록번호");
        JTextField inputBookID = new JTextField(20);
        JButton button = new JButton("입력");
        
        inputPanel.setBackground(Color.GREEN);
        inputPanel.add(bookID);
        inputPanel.add(inputBookID);
        inputPanel.add(button);
        
        //책 정보 출력 패널
        BorderLayout bookInfoBL = new BorderLayout(10,10);
        JPanel bookInfoPanel = new JPanel(bookInfoBL);
        JLabel bookInfoLabel = new JLabel("책 정보");
        
        bookInfoPanel.add(bookInfoLabel,bookInfoBL.NORTH);
        //내부에 TextAreaPanel 생성
        JPanel bookInfoTextAreaPanel = new JPanel();
        JTextArea bookInfoTextArea = new JTextArea(15,40);
        bookInfoTextAreaPanel.add(bookInfoTextArea);
        
        bookInfoPanel.add(bookInfoTextAreaPanel);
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
