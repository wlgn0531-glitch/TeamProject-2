package FrontGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * 신규 책을 등록하는 패널
 *
 * @author (202332029정지후,202332006정준영,2024320049박동규)
 * @version (2026/12/08)
 */
public class RegisterBookPanel extends JPanel implements ActionListener
{
    private MyFrame frame;
    
    private JTextField bookNameTextField = new JTextField(20);
    private JTextField authorTextField = new JTextField(20);
    private JTextArea registerInfoTextArea = new JTextArea(15,40);
    
    private JButton clearButton = new JButton("Clear");
    private JButton registerButton = new JButton("등록");
    private JButton cancelButton = new JButton("취소");
    /**
     * RegisterBookPanel 클래스의 객체 생성자
     */
    public RegisterBookPanel(MyFrame frame)
    {   
        this.frame = frame;
        
        BorderLayout bl = new BorderLayout(5,5);
        this.setLayout(bl);
        
        // 입력 패널
        JPanel inputPanel = new JPanel();
        
        JLabel bookNameLabel = new JLabel("책 제목");
        JLabel authorLabel = new JLabel("책 저자");
        
        inputPanel.setBackground(Color.GREEN);
        inputPanel.add(bookNameLabel);
        inputPanel.add(bookNameTextField);
        inputPanel.add(authorLabel);
        inputPanel.add(authorTextField);
        
        //등록 확인/취소 패널
        JPanel checkInfoPanel = new JPanel();
        
        checkInfoPanel.add(registerButton);
        checkInfoPanel.add(cancelButton);
        
        //책 정보 출력 패널
        
        JPanel registerInfoPanel = new JPanel();
        
        JLabel registerInfoLabel = new JLabel("등록 정보");
        registerInfoPanel.add(registerInfoLabel);
    
        registerInfoPanel.add(new JScrollPane(registerInfoTextArea));
        registerInfoPanel.add(clearButton);
        
        //리스너 등록
        registerButton.addActionListener(this);
        cancelButton.addActionListener(this);
        clearButton.addActionListener(this);
        
        this.add(checkInfoPanel,bl.CENTER);
        this.add(registerInfoPanel,bl.SOUTH);
        this.add(inputPanel,bl.NORTH);
    }
    
    /**
     * 버튼 클릭시 동작을 처리하는 메소드
     * 
     * @param e : 등록, 취소, Clear 버튼 중 하나가 클릭되었을 때 발생하는 이벤트
     */
    public void actionPerformed(ActionEvent e)
    {
        JButton button = (JButton)e.getSource();
        
        String bookName = bookNameTextField.getText();
        String bookAuthor = authorTextField.getText();
        
        if(button == cancelButton){
            frame.showPanel("main");
        } else if(button == registerButton){
            frame.getLibrary().registerNewBook(bookName, bookAuthor);
            registerInfoTextArea.append(frame.getLibrary().getMessage());
        } else if(button == clearButton){
            registerInfoTextArea.setText("");
        }
        
    }
}
