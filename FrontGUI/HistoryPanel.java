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
     * 버튼 클릭 시 동작을 처리하는 메소드
     * 새로고침 버튼 클릭시 TextArea영역에 이전 대출 기록을 보여주고,
     * 돌아가기 버튼 클릭시 mainPanel로 돌아가고,
     * Clear버튼 클릭시 TextArea영역을 초기화 시킨다.
     *
     * @param e : 새로고침 , 돌아가기, Clear 버튼 중 하나가 클릭되었을 때 발생하는
     *             이벤트
     */
    public void actionPerformed(ActionEvent e)
    {
        JButton button = (JButton)e.getSource();
        
        if(button == cancelButton){
            frame.showPanel("main");
        } else if(button == updateButton){
            frame.getLibrary().usedHistory();
            historyTextArea.setText("");
            historyTextArea.append(frame.getLibrary().getMessage());
        } else if(button == clearButton){
            historyTextArea.setText("");
        }
    }
}