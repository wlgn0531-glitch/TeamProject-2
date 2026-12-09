package FrontGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
/**
 * 책을 삭제하는 패널
 *
 * @author (202332029정지후,202332006정준영,2024320049박동규)
 * @version (2026/12/08)
 */
public class DeleteBookPanel extends JPanel implements ActionListener
{   
    private MyFrame frame;
    
    private JTextField bookIDTextField = new JTextField(20);
    private JTextArea deleteInfoTextArea = new JTextArea(15,40);
    
    private JButton clearButton = new JButton("Clear");
    private JButton deleteButton = new JButton("삭제");
    private JButton cancelButton = new JButton("돌아가기");
    /**
     * RegisterBookPanel 클래스의 객체 생성자
     */
    public DeleteBookPanel(MyFrame frame)
    {   
        this.frame = frame;
        
        BorderLayout bl = new BorderLayout(5,5);
        this.setLayout(bl);
        
        // 입력 패널
        JPanel inputPanel = new JPanel();
        
        JLabel bookIDLabel = new JLabel("책 등록번호");
        
        inputPanel.setBackground(Color.GREEN);
        inputPanel.add(bookIDLabel);
        inputPanel.add(bookIDTextField);
        
        //등록 확인/취소 패널
        JPanel checkInfoPanel = new JPanel();
        
        checkInfoPanel.add(deleteButton);
        checkInfoPanel.add(cancelButton);
        
        //삭제 정보 출력 패널
        
        JPanel deleteInfoPanel = new JPanel();
        
        JLabel deleteInfoLabel = new JLabel("삭제 정보");
        deleteInfoPanel.add(deleteInfoLabel);
    
        deleteInfoPanel.add(new JScrollPane(deleteInfoTextArea));
        deleteInfoPanel.add(clearButton);
        
        //리스너 등록
        deleteButton.addActionListener(this);
        cancelButton.addActionListener(this);
        clearButton.addActionListener(this);
        
        this.add(checkInfoPanel,bl.CENTER);
        this.add(deleteInfoPanel,bl.SOUTH);
        this.add(inputPanel,bl.NORTH);
    }
    
    /**
     * 버튼 클릭시 동작을 처리하는 메소드
     * 
     * @param e : 삭제, 취소, Clear 버튼 중 하나가 클릭되었을 때 발생하는 이벤트
     */
    public void actionPerformed(ActionEvent e)
    {
        JButton button = (JButton)e.getSource();
        
        if(button == cancelButton){
            frame.showPanel("delete");
        } else if(button == deleteButton){
            int bookID = Integer.parseInt(bookIDTextField.getText());
            frame.getLibrary().deleteBook(bookID);
            deleteInfoTextArea.append(frame.getLibrary().getMessage());
        } else if(button == clearButton){
            deleteInfoTextArea.setText("");
        }
        
    }
}