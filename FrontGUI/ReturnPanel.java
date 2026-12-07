package FrontGUI;

import java.awt.*;
import javax.swing.*;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.event.*;

/**
 * ReturnPanel 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class ReturnPanel extends JPanel implements ActionListener
{
    private MyFrame frame;
    
    JTextField inputBookID = new JTextField(20);
    JTextArea returnInfoTextArea = new JTextArea(15,40);    
    
    JButton clearButton = new JButton("Clear");
    JButton returnButton = new JButton("반납");
    JButton cancelButton = new JButton("취소");
    /**
     * ReturnPanel 클래스의 객체 생성자
     */
    public ReturnPanel(MyFrame frame)
    {   
        this.frame = frame;
        BorderLayout bl = new BorderLayout(5,5);
        this.setLayout(bl);
        
        //입력 패널
        JPanel inputPanel = new JPanel();
        JLabel bookID = new JLabel("책 등록번호");
        
        inputPanel.setBackground(Color.GREEN);
        inputPanel.add(bookID);
        inputPanel.add(inputBookID);
        
        //반납 확인/취소 패널
        JPanel checkInfoPanel = new JPanel();
        
        checkInfoPanel.add(returnButton);
        checkInfoPanel.add(cancelButton);
        
        //책 정보 출력 패널
        
        JPanel returnInfoPanel = new JPanel();
        JLabel returnInfoLabel = new JLabel("책 정보");
        
        returnInfoPanel.add(returnInfoLabel);
        
        returnInfoPanel.add(returnInfoTextArea);
        returnInfoPanel.add(clearButton);
        //리스너 등록
        inputBookID.addActionListener(this);
        clearButton.addActionListener(this);
        returnButton.addActionListener(this);
        cancelButton.addActionListener(new PanelChangeListener(frame, "main"));
        
        this.add(inputPanel,bl.NORTH);
        this.add(returnInfoPanel,bl.SOUTH);
        this.add(checkInfoPanel,bl.CENTER);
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
        
        String bookID = inputBookID.getText();
        int bookid = Integer.parseInt(bookID);
        
        if(button == cancelButton){
            frame.showPanel("main");
        } else if(button == returnButton){
            frame.getLibrary().returnBook(bookid);
            returnInfoTextArea.append(frame.getLibrary().getMessage());
        } else if(button == clearButton){
            returnInfoTextArea.setText("");
        }
        
    }

}
