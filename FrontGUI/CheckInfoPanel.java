package FrontGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * 대출 현황 조회 화면 패널 클래스
 * 대출 중인 책과 대출 가능한 책의 목록을 나란히 보여주고, 새로고침 버튼으로 최신 상태를 갱신한다.
 *
 * @author (202332029정지후,202332006정준영,2024320049박동규)
 * @version (2026/12/08)
 */
public class CheckInfoPanel extends JPanel implements ActionListener
{
    private MyFrame frame;

    private JTextArea onLoanTextArea = new JTextArea();
    private JTextArea forLoanTextArea = new JTextArea();

    private JButton updateButton = new JButton("새로고침");
    private JButton backButton = new JButton("돌아가기");
    /**
     * CheckInfoPanel 클래스의 객체 생성자
     */
    public CheckInfoPanel(MyFrame frame)
    {   
        this.frame = frame;
        BorderLayout bl = new BorderLayout(5,5);
        this.setLayout(bl);

        JPanel updatePanel = new JPanel();
        updatePanel.setBackground(Color.GREEN);
        updatePanel.add(updateButton);

        GridLayout gl = new GridLayout(1,2,10,10);

        JPanel textAreaPanel = new JPanel(gl);
        JLabel onLoanLabel = new JLabel("대출 중인 책");
        JLabel forLoanLabel = new JLabel("대출 가능한 책");

        JPanel gridLeftPanel = new JPanel(new BorderLayout(5,5));
        
        JPanel gridRightPanel = new JPanel(new BorderLayout(5,5));

        gridLeftPanel.add(onLoanLabel,BorderLayout.NORTH);
        gridLeftPanel.add(new JScrollPane(onLoanTextArea),BorderLayout.CENTER);

        gridRightPanel.add(forLoanLabel,BorderLayout.NORTH);
        gridRightPanel.add(new JScrollPane(forLoanTextArea),BorderLayout.CENTER);

        textAreaPanel.add(gridLeftPanel);
        textAreaPanel.add(gridRightPanel);

        
        JPanel checkPanel = new JPanel();

        checkPanel.add(backButton);
        
        updateButton.addActionListener(this);
        backButton.addActionListener(this);

        this.add(updatePanel,bl.NORTH);
        this.add(textAreaPanel,bl.CENTER);
        this.add(checkPanel,bl.SOUTH);
    }

    /**
     * 버튼 클릭 시 동작을 처리하는 메소드
     * 새로고침 버튼은 대출 가능한 책과 대출 중인 책 목록을 각각 출력 영역에 갱신한다.
     * 
     * @param e : 새로고침 버튼이 클릭되었을 때 발생한 이벤트
     */
    public void actionPerformed(ActionEvent e)
    {
        JButton button = (JButton)e.getSource(); 

        if(button == updateButton){
            frame.getLibrary().displayBooksForLoan();
            forLoanTextArea.setText(frame.getLibrary().getMessage());

            frame.getLibrary().displayBooksOnLoan();
            onLoanTextArea.setText(frame.getLibrary().getMessage());

        } else if(button == backButton){
            frame.showPanel("main");
        }
    }

}
