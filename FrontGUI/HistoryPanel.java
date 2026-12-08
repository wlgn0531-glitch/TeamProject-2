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
    
    JTextArea historyTextArea = new JTextArea(15,40);
    
    JButton updateButton = new JButton("새로고침");
    JButton cancelButton = new JButton("돌아가기");
    JButton clearButton = new JButton("Clear");
    /**
     * HistoryPanel 클래스의 객체 생성자
     */
    public HistoryPanel(MyFrame frame)
    {
        this.frame = frame;
        BorderLayout bl = new BorderLayout(5,5);
        this.setLayout(bl);
        
        JPanel updatePanel = new JPanel();
        updatePanel.add(updateButton);
        
        JPanel textAreaPanel = new JPanel();
        textAreaPanel.add(new JScrollPane(historyTextArea));
        
        JPanel checkPanel = new JPanel();
        checkPanel.add(cancelButton,bl.SOUTH);
        checkPanel.add(clearButton,bl.SOUTH);
        
        updateButton.addActionListener(this);
        cancelButton.addActionListener(this);
        clearButton.addActionListener(this);
        
        this.add(updatePanel,bl.NORTH);
        this.add(textAreaPanel,bl.CENTER);
        this.add(checkPanel,bl.SOUTH);
    }
    
    /**
     * 예제 메소드 - 이 주석을 사용자에 맞게 바꾸십시오
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 더하기 y의 결과값을 반환
     */
    public void actionPerformed(ActionEvent e)
    {
        JButton button = (JButton)e.getSource();
        
        if(button == cancelButton){
            frame.showPanel("main");
        } else if(button == updateButton){
            frame.getLibrary().usedHistory();
            historyTextArea.append(frame.getLibrary().getMessage());
        } else if(button == clearButton){
            historyTextArea.setText("");
        }
    }
}