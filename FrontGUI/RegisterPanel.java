package FrontGUI;

import javax.swing.*;
import java.awt.*;
import javax.swing.JButton;

/**
 * RegisterPanel 클래스의 설명을 작성하세요.
 *
 * @author (202332029정지후,202332006정준영)
 * @version (2026/12/08)
 */
public class RegisterPanel extends JPanel
{
    private MyFrame frame;
    /**
     * RegisterPanel 클래스의 객체 생성자
     */
    public RegisterPanel(MyFrame frame)
    {   
        this.frame = frame;
        
        BorderLayout bl = new BorderLayout();
        this.setLayout(bl);
        GridLayout gl = new GridLayout(1,2,10,10);
        
        //등록 버튼 패널
        JPanel registerPanel = new JPanel(gl);
        
        JButton registerBookButton = new JButton("신규 책 등록");
        JButton registerUserButton = new JButton("신규 이용자 등록");
        
        registerBookButton.addActionListener(new PanelChangeListener(frame, "registerBook"));
        registerUserButton.addActionListener(new PanelChangeListener(frame, "registerUser"));
        
        registerPanel.add(registerBookButton);
        registerPanel.add(registerUserButton);
        
        //취소 패널
        JPanel cancelPanel = new JPanel();
        JButton cancelButton = new JButton("취소");
        
        cancelPanel.add(cancelButton);
        cancelButton.addActionListener(new PanelChangeListener(frame, "main"));
        
        this.add(cancelPanel,bl.SOUTH);
        this.add(registerPanel,bl.CENTER);
    }
}
