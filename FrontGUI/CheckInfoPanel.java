package FrontGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * CheckInfoPanel 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class CheckInfoPanel extends JPanel implements ActionListener
{
    private MyFrame frame;
    
    JTextArea onLoanTextArea = new JTextArea();
    JTextArea forLoanTextArea = new JTextArea();
    
    JButton updateButton = new JButton("새로고침");
    JButton backButton = new JButton("돌아가기");
    /**
     * CheckInfoPanel 클래스의 객체 생성자
     */
    public CheckInfoPanel(MyFrame frame)
    {   
        this.frame = frame;
        BorderLayout bl = new BorderLayout(5,5);
        this.setLayout(bl);

        //updatePanel
        JPanel updatePanel = new JPanel();
        updatePanel.setBackground(Color.GREEN);
        updatePanel.add(updateButton);

        //TextAreaPanel
        GridLayout gl = new GridLayout(1,2,10,10);

        JPanel textAreaPanel = new JPanel(gl);
        JLabel onLoanLabel = new JLabel("대출 중인 책");
        JLabel forLoanLabel = new JLabel("대출 가능한 책");
        
        
        JPanel gridLeftPanel = new JPanel(new BorderLayout(5,5));
        
        
        JPanel gridRightPanel = new JPanel(new BorderLayout(5,5));
        
        gridLeftPanel.add(onLoanLabel,BorderLayout.NORTH);
        gridLeftPanel.add(onLoanTextArea,BorderLayout.CENTER);
        
        gridRightPanel.add(forLoanLabel,BorderLayout.NORTH);
        gridRightPanel.add(forLoanTextArea,BorderLayout.CENTER);
        
        textAreaPanel.add(gridLeftPanel);
        textAreaPanel.add(gridRightPanel);
        

        //checkPanel
        JPanel checkPanel = new JPanel();
    
        
        checkPanel.add(backButton);
        
        //리스너 등록
        updateButton.addActionListener(this);
        backButton.addActionListener(new PanelChangeListener(frame, "main"));
        
        
        this.add(updatePanel,bl.NORTH);
        this.add(textAreaPanel,bl.CENTER);
        this.add(checkPanel,bl.SOUTH);
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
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
