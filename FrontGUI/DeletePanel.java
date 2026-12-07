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
public class DeletePanel extends JPanel
{
    private MyFrame frame;
    /**
     * DeletePanel 클래스의 객체 생성자
     */
    public DeletePanel(MyFrame frame)
    {
        this.frame = frame;
        
        BorderLayout bl = new BorderLayout();
        this.setLayout(bl);
        GridLayout gl = new GridLayout(1,2,10,10);
        
        //등록 버튼 패널
        JPanel registerPanel = new JPanel(gl);
        
        JButton registerBookButton = new JButton("책 삭제");
        JButton registerUserButton = new JButton("이용자 삭제");
        
        registerBookButton.addActionListener(new PanelChangeListener(frame, "deleteBook"));
        registerUserButton.addActionListener(new PanelChangeListener(frame, "deleteUser"));
        
        registerPanel.add(registerBookButton);
        registerPanel.add(registerUserButton);
        
        //취소 패널
        JPanel cancelPanel = new JPanel();
        JButton cancelButton = new JButton("취소");
        
        cancelPanel.add(cancelButton);
        cancelButton.addActionListener(new PanelChangeListener(frame, "main"));
        
        this.add(cancelPanel,bl.SOUTH);
        this.add(registerPanel,bl.CENTER);
    }


}