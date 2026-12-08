package FrontGUI;
import java.awt.event.*;
import javax.swing.*;
import java.awt.*;

/**
 * DeletePanel 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class DeletePanel extends JPanel implements ActionListener
{
    private MyFrame frame;
    
    JButton registerBookButton = new JButton("책 삭제");
    JButton registerUserButton = new JButton("이용자 삭제");
    JButton cancelButton = new JButton("취소");
    /**
     * DeletePanel 클래스의 객체 생성자
     */
    public DeletePanel(MyFrame frame)
    {
        this.frame = frame;
        
        BorderLayout bl = new BorderLayout();
        this.setLayout(bl);
        GridLayout gl = new GridLayout(1,2,10,10);
        
        //삭제 버튼 패널
        JPanel optionPanel = new JPanel(gl);
        
        registerBookButton.addActionListener(this);
        registerUserButton.addActionListener(this);

        optionPanel.add(registerBookButton);
        optionPanel.add(registerUserButton);
        
        //취소 패널
        JPanel cancelPanel = new JPanel();
        JButton cancelButton = new JButton("취소");
        
        cancelPanel.add(cancelButton);
        cancelButton.addActionListener(this);
        
        this.add(cancelPanel,bl.SOUTH);
        this.add(optionPanel,bl.CENTER);
    }
    
    /**
     * 버튼 클릭 시 동작을 처리하는 메소드
     * 책 삭제 버튼은 신규 이용자 등록 패널로 교체하고,
     * 이용자 삭제 등록 버튼은 신규 책 등록 패널로 교체한다.
     * 
     *
     * @param e : 이용자 삭제 , 책 삭제 버튼 중 하나가 클릭되었을 때 발생하는 이벤트
     */
    public void actionPerformed(ActionEvent e)
    {
        JButton button = (JButton)e.getSource();

        if(button == registerBookButton){
            frame.showPanel("registerBook");
        } else if(button == registerUserButton){
            frame.showPanel("registerUser");
        } else if(button == cancelButton){
            frame.showPanel("main");
        }
    }
}