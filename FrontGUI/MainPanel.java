package FrontGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * 메인 화면 패널
 *
 * @author (202332029정지후,202332006정준영,2024320049박동규)
 * @version (2026/12/08)
 */
public class MainPanel extends JPanel implements ActionListener
{   
    private MyFrame frame;
    private JButton loanButton = new JButton("대출");
    private JButton returnButton = new JButton("반납");
    private JButton registerButton = new JButton("책/이용자 등록");
    private JButton deleteButton = new JButton("책/이용자 삭제");
    private JButton checkButton = new JButton("대출 현황 조회");
    private JButton historyButton = new JButton("이전 대출 기록 조회");
    /**
     * MainPanel 클래스의 객체 생성자
     */
    public MainPanel(MyFrame frame)
    {   
        this.frame = frame;
        JLabel label = new JLabel("");


        loanButton.addActionListener(this);
        returnButton.addActionListener(this);
        deleteButton.addActionListener(this);
        registerButton.addActionListener(this);
        checkButton.addActionListener(this);
        historyButton.addActionListener(this);

        GridLayout gl = new GridLayout(2,3,20,20);
        this.setLayout(gl);


        this.add(loanButton);
        this.add(returnButton);
        this.add(registerButton);
        this.add(deleteButton);
        this.add(checkButton);
        this.add(historyButton);

    }

    /**
     * 버튼 클릭 시 동작을 처리하는 메소드
     *
     * @param e : 대출, 반납, 책/이용자 삭제, 책/이용자 등록, 현황 조회 버튼 중
     * 하나가 클릭되었을 때 발생하는 이벤트
     * 
     */
    public void actionPerformed(ActionEvent e)
    {
        JButton button = (JButton)e.getSource();
        
        if(button == loanButton){
            frame.showPanel("loan");
        } else if(button == returnButton){
            frame.showPanel("return");
        } else if(button == deleteButton){
            frame.showPanel("delete");
        } else if(button == registerButton){
            frame.showPanel("register");
        } else if(button == checkButton){
            frame.showPanel("check");
        } else if(button == historyButton){
            frame.showPanel("history");
        }
        
    }
}
