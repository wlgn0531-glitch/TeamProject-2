package FrontGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * 기록을 저장하는 패널
 *
 * @author (202332029정지후,202332006정준영,2024320049박동규)
 * @version (2026/12/08)
 */
public class HistoryPanel extends JPanel implements ActionListener
{ 
    MyFrame frame;
    
    JTextArea historyTextArea = new JTextArea();
    
    JButton updateButton = new JButton("새로고침");
    /**
     * HistoryPanel 클래스의 객체 생성자
     */
    public HistoryPanel(MyFrame frame)
    {
        this.frame = frame;
        BorderLayout bl = new BorderLayout(5,5);
        this.setLayout(bl);
        
        
    }
    
    /**
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
     */
    public void actionPerformed(ActionEvent e)
    {
        
    }
}