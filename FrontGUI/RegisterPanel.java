package FrontGUI;

import javax.swing.*;
import java.awt.*;
import javax.swing.JButton;
import java.awt.event.*;

/**
 * 이용자 또는 책 신규 등록 패널
 *
 * @author (202332029정지후,202332006정준영,2024320049박동규)
 * @version (2026/12/08)
 */
public class RegisterPanel extends JPanel implements ActionListener
{
    private MyFrame frame;
    
    private JButton registerBookButton = new JButton("신규 책 등록");
    private JButton registerUserButton = new JButton("신규 이용자 등록");
    private JButton cancelButton = new JButton("돌아가기");
    /**
     * RegisterPanel 클래스의 객체 생성자
     */
    public RegisterPanel(MyFrame frame)
    {   
        this.frame = frame;

        BorderLayout bl = new BorderLayout();
        this.setLayout(bl);
        GridLayout gl = new GridLayout(1,2,10,10);

        JPanel optionPanel = new JPanel(gl);

        registerBookButton.addActionListener(this);
        registerUserButton.addActionListener(this);

        optionPanel.add(registerBookButton);
        optionPanel.add(registerUserButton);

        JPanel cancelPanel = new JPanel();
        

        cancelPanel.add(cancelButton);
        cancelButton.addActionListener(this);

        this.add(cancelPanel,bl.SOUTH);
        this.add(optionPanel,bl.CENTER);
    }

    /**
     * 버튼 클릭 시 동작을 처리하는 메소드
     * 신규 이용자 등록 버튼은 신규 이용자 등록 패널로 교체하고,
     * 신규 책 등록 등록 버튼은 신규 책 등록 패널로 교체한다.
     * 
     *
     * @param e : 신규 이용자 등록 , 신규 책 등록 버튼 중 하나가 클릭되었을 때 발생하는
     *             이벤트
     */
    public void actionPerformed(ActionEvent e)
    {
        JButton button = (JButton)e.getSource();

        if(button == registerBookButton){
            frame.showPanel("registerBook");
        } else if(button == registerUserButton){
            frame.showPanel("registerUser");
        } else if(button == cancelButton){
            frame.showPanel("main");
        }
    }

}
