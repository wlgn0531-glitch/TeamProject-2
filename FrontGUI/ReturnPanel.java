package FrontGUI;

import java.awt.*;
import javax.swing.*;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.event.*;
import javax.swing.JScrollPane;

/**
 * 반납 화면 패널
 *
 * @author (202332029정지후,202332006정준영,2024320049박동규)
 * @version (2026/12/08)
 */
public class ReturnPanel extends JPanel implements ActionListener
{
    private MyFrame frame;

    private JTextField inputBookID = new JTextField(20);
    private JTextArea returnInfoTextArea = new JTextArea(15,40);    

    private JButton clearButton = new JButton("Clear");
    private JButton returnButton = new JButton("반납");
    private JButton cancelButton = new JButton("돌아가기");
    /**
     * ReturnPanel 클래스의 객체 생성자
     */
    public ReturnPanel(MyFrame frame)
    {   
        this.frame = frame;
        BorderLayout bl = new BorderLayout(5,5);
        this.setLayout(bl);

        JPanel inputPanel = new JPanel();
        JLabel bookIDLabel = new JLabel("책 등록번호");

        inputPanel.setBackground(Color.GREEN);
        inputPanel.add(bookIDLabel);
        inputPanel.add(inputBookID);

        JPanel checkInfoPanel = new JPanel();

        checkInfoPanel.add(returnButton);
        checkInfoPanel.add(cancelButton);

        JPanel returnInfoPanel = new JPanel();
        JLabel returnInfoLabel = new JLabel("책 정보");

        returnInfoPanel.add(returnInfoLabel);

        returnInfoPanel.add(new JScrollPane(returnInfoTextArea));
        returnInfoPanel.add(clearButton);

        clearButton.addActionListener(this);
        returnButton.addActionListener(this);
        cancelButton.addActionListener(this);

        this.add(inputPanel,bl.NORTH);
        this.add(returnInfoPanel,bl.SOUTH);
        this.add(checkInfoPanel,bl.CENTER);
    }

    /**
     * 버튼 클릭 시 동작을 처리하는 메소드
     * 반납 버튼은 책을 반납하고 결과 메시지를 출력하며, Clear 버튼은 출력 영역을 비운다.
     *
     * @param e : 반납, 취소, Clear 버튼 중 하나가 클릭되었을 때 발생하는 이벤트
     */
    public void actionPerformed(ActionEvent e)
    {
        JButton button = (JButton)e.getSource();

        if(button == cancelButton){
            frame.showPanel("main");
        } else if(button == returnButton){
            String bookID = inputBookID.getText();
            int intBookID = Integer.parseInt(bookID);
            frame.getLibrary().returnBook(intBookID);
            returnInfoTextArea.append(frame.getLibrary().getMessage());
        } else if(button == clearButton){
            returnInfoTextArea.setText("");
        }
    }
}
