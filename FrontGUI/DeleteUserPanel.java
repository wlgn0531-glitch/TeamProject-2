package FrontGUI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
/**
 * DeleteUserPanel 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 **/
 
public class DeleteUserPanel extends JPanel implements ActionListener
{
    private MyFrame frame;
    
    JTextField stIDTextField = new JTextField(20);
    JTextArea deleteInfoTextArea = new JTextArea(15,40);
    
    private JButton clearButton = new JButton("Clear");
    JButton deleteButton = new JButton("삭제");
    JButton cancelButton = new JButton("취소");
    /**
     * RegisterBookPanel 클래스의 객체 생성자
     */
    public DeleteUserPanel(MyFrame frame)
    {   
        this.frame = frame;
        
        BorderLayout bl = new BorderLayout(5,5);
        this.setLayout(bl);
        
        // 입력 패널
        JPanel inputPanel = new JPanel();
        
        JLabel stIDLabel = new JLabel("이용자 학번");
        
        inputPanel.setBackground(Color.GREEN);
        inputPanel.add(stIDLabel);
        inputPanel.add(stIDTextField);
        
        //등록 확인/취소 패널
        JPanel checkInfoPanel = new JPanel();
        
        checkInfoPanel.add(deleteButton);
        checkInfoPanel.add(cancelButton);
        
        //책 정보 출력 패널
        
        JPanel deleteInfoPanel = new JPanel();
        
        JLabel deleteInfoLabel = new JLabel("삭제 정보");
        deleteInfoPanel.add(deleteInfoLabel);
    
        deleteInfoPanel.add(deleteInfoTextArea);
        deleteInfoPanel.add(clearButton);
        
        //리스너 등록
        stIDTextField.addActionListener(this);
        deleteButton.addActionListener(this);
        cancelButton.addActionListener(new PanelChangeListener(frame, "delete"));
        clearButton.addActionListener(this);
        
        this.add(checkInfoPanel,bl.CENTER);
        this.add(deleteInfoPanel,bl.SOUTH);
        this.add(inputPanel,bl.NORTH);;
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
        
        String stID = stIDTextField.getText();
        
        if(button == cancelButton){
            frame.showPanel("main");
        } else if(button == deleteButton){
            frame.getLibrary().deleteUser(stID);
            deleteInfoTextArea.append(frame.getLibrary().getMessage());
        } else if(button == clearButton){
            deleteInfoTextArea.setText("");
        }
        
    }
}