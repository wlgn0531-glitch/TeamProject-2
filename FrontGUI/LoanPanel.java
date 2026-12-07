package FrontGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * LoanPanel 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class LoanPanel extends JPanel implements ActionListener
{   
    private MyFrame frame;
    
    private JTextField inputStID = new JTextField(20);
    private JTextField inputBookID = new JTextField(20);
    private JTextArea loanInfoTextArea = new JTextArea(15,40);
    
    private JButton clearButton = new JButton("Clear");
    private JButton loanButton = new JButton("대출");
    private JButton cancelButton = new JButton("취소");
    /**
     * LoanPanel 클래스의 객체 생성자
     */
    public LoanPanel(MyFrame frame)
    {   
        this.frame = frame;
        BorderLayout bl = new BorderLayout(5,5);
        this.setLayout(bl);

        // 입력 패널
        JPanel inputPanel = new JPanel();

        JLabel stID = new JLabel("학번");
        JLabel bookID = new JLabel("책 등록번호");

        inputPanel.setBackground(Color.GREEN);
        inputPanel.add(stID);
        inputPanel.add(inputStID);
        inputPanel.add(bookID);
        inputPanel.add(inputBookID);

        //대출 확인/취소 패널
        JPanel checkInfoPanel = new JPanel();

        checkInfoPanel.add(loanButton);
        checkInfoPanel.add(cancelButton);

        //대출 정보 출력 패널
        JPanel loanInfoPanel = new JPanel();
        JLabel loanInfoLabel = new JLabel("대출 정보");
        loanInfoPanel.add(loanInfoLabel);
        
        loanInfoPanel.add(loanInfoTextArea);
        loanInfoPanel.add(clearButton);
        //리스너 등록
        inputStID.addActionListener(this);
        inputBookID.addActionListener(this);
        clearButton.addActionListener(this);
        loanButton.addActionListener(this);
        cancelButton.addActionListener(new PanelChangeListener(frame, "main"));
        
        this.add(checkInfoPanel,bl.CENTER);
        this.add(loanInfoPanel,bl.SOUTH);
        this.add(inputPanel,bl.NORTH);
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
        
        String stID = inputStID.getText();
        int bookID = Integer.parseInt(inputBookID.getText());
        
        if(button == cancelButton){
            frame.showPanel("main");
        } else if(button == loanButton){
            frame.getLibrary().borrowBook(stID,bookID);
            loanInfoTextArea.append(frame.getLibrary().getMessage());
        } else if(button == clearButton){
            loanInfoTextArea.setText("");
        }
        
    }


}
