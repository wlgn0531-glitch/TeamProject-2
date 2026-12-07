package FrontGUI;

import javax.swing.*;
import java.awt.*;

/**
 * MainPanel 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class MainPanel extends JPanel
{   
    
    /**
     * MainPanel 클래스의 객체 생성자
     */
    public MainPanel(MyFrame frame)
    {   
        BorderLayout bl = new BorderLayout();
        this.setLayout(bl);
        JLabel label = new JLabel("자동 대출/반납기");
        
        JButton loanButton = new JButton("대출");
        JButton returnButton = new JButton("반납");
        JButton registerButton = new JButton("책/이용자 등록");
        JButton deleteButton = new JButton("책/이용자 삭제");
        JButton checkButton = new JButton("대출 현황 조회");
        
        loanButton.addActionListener(new PanelChangeListener(frame, "loan"));
        returnButton.addActionListener(new PanelChangeListener(frame, "return"));
        deleteButton.addActionListener(new PanelChangeListener(frame, "delete"));
        registerButton.addActionListener(new PanelChangeListener(frame, "register"));
        checkButton.addActionListener(new PanelChangeListener(frame, "check"));
        
        GridLayout gl = new GridLayout(1,5,10,10);
        JPanel buttonPanel = new JPanel(gl);
        
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));
        
        buttonPanel.add(loanButton);
        buttonPanel.add(returnButton);
        buttonPanel.add(registerButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(checkButton);
        
        this.add(label,bl.NORTH);
        this.add(buttonPanel,bl.CENTER);
    }
}
