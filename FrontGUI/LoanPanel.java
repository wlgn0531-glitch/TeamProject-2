package FrontGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * 대출 화면 패널
 *
 * @author (202332029정지후,202332006정준영,2024320049박동규)
 * @version (2026/12/08)
 */
public class LoanPanel extends JPanel implements ActionListener
{   
    private MyFrame frame;

    private JTextField inputStID = new JTextField(20);
    private JTextField inputBookID = new JTextField(20);
    private JTextArea loanInfoTextArea = new JTextArea(15,40);

    private JButton clearButton = new JButton("Clear");
    private JButton longLoanButton = new JButton("장기대출");
    private JButton loanButton = new JButton("대출");
    private JButton cancelButton = new JButton("돌아가기");
    /**
     * LoanPanel 클래스의 객체 생성자
     */
    public LoanPanel(MyFrame frame)
    {   
        this.frame = frame;
        BorderLayout bl = new BorderLayout(5,5);
        this.setLayout(bl);

        JPanel inputPanel = new JPanel();

        JLabel stIDLabel = new JLabel("학번");
        JLabel bookIDLabel = new JLabel("책 등록번호");

        inputPanel.setBackground(Color.GREEN);
        inputPanel.add(stIDLabel);
        inputPanel.add(inputStID);
        inputPanel.add(bookIDLabel);
        inputPanel.add(inputBookID);

        JPanel checkInfoPanel = new JPanel();
        
        checkInfoPanel.add(longLoanButton);
        checkInfoPanel.add(loanButton);
        checkInfoPanel.add(cancelButton);

        JPanel loanInfoPanel = new JPanel();
        JLabel loanInfoLabel = new JLabel("대출 정보");
        loanInfoPanel.add(loanInfoLabel);
        
        loanInfoPanel.add(new JScrollPane(loanInfoTextArea));
        loanInfoPanel.add(clearButton);
        
        longLoanButton.addActionListener(this);
        clearButton.addActionListener(this);
        loanButton.addActionListener(this);
        cancelButton.addActionListener(this);
        
        this.add(checkInfoPanel,bl.CENTER);
        this.add(loanInfoPanel,bl.SOUTH);
        this.add(inputPanel,bl.NORTH);
    }

    /**
     * 버튼 클릭 시 동작을 처리하는 메소드
     * 대출 버튼은 책을 대출하고 결과 메시지를 출력하며, Clear 버튼은 출력 영역을 비운다.
     *
     * @param e : 대출, 취소, Clear 버튼 중 하나가 클릭되었을 때 발생하는 이벤트
     */
    public void actionPerformed(ActionEvent e)
    {
        JButton button = (JButton)e.getSource();

        if(button == cancelButton){
            frame.showPanel("main");
        }
        else if(button == longLoanButton){
            String stID = inputStID.getText();
            int bookID = Integer.parseInt(inputBookID.getText());
            frame.getLibrary().longTermBorrowBook(stID,bookID);
            loanInfoTextArea.append(frame.getLibrary().getMessage());
        } else if(button == loanButton){
            String stID = inputStID.getText();
            int bookID = Integer.parseInt(inputBookID.getText());
            frame.getLibrary().borrowBook(stID,bookID);
            loanInfoTextArea.append(frame.getLibrary().getMessage());
        } else if(button == clearButton){
            loanInfoTextArea.setText("");
        }
    }
}
