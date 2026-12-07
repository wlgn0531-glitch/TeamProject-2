package FrontGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * RegisterBookPanel 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class RegisterBookPanel extends JPanel implements ActionListener
{
    private MyFrame frame;
    
    JTextField bookNameTextField = new JTextField(20);
    JTextField authorTextField = new JTextField(20);
    JTextArea registerInfoTextArea = new JTextArea(15,40);
    
    private JButton clearButton = new JButton("Clear");
    JButton registerButton = new JButton("등록");
    JButton cancelButton = new JButton("취소");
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
    
        registerInfoPanel.add(registerInfoTextArea);
        registerInfoPanel.add(clearButton);
        
        //리스너 등록
        bookNameTextField.addActionListener(this);
        authorTextField.addActionListener(this);
        registerButton.addActionListener(this);
        cancelButton.addActionListener(this);
        clearButton.addActionListener(this);
        
        this.add(checkInfoPanel,bl.CENTER);
        this.add(registerInfoPanel,bl.SOUTH);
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
