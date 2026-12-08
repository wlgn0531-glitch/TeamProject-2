package FrontGUI;

import CoreEngine.*;
import javax.swing.*;
import java.awt.*;

/**
 * GUI 메인 프레임
 *
 * @author (202332029정지후,202332006정준영,2024320049박동규)
 * @version (2026/12/08)
 */
public class MyFrame extends JFrame
{   
    private NewLibMS newLibMS = new NewLibMS();
    private CardLayout cardLayout = new CardLayout();
    private JPanel space = new JPanel(cardLayout);
    /**
     * MyFrame 클래스의 객체 생성자
     */
    public MyFrame()
    {       
        this.setTitle("자동 대출／반납기");
        this.setSize(750,400);

        BorderLayout bl = new BorderLayout(10,50);
        this.setLayout(bl);

        MainPanel mainPanel = new MainPanel(this);
        LoanPanel loanPanel = new LoanPanel(this);
        ReturnPanel returnPanel = new ReturnPanel(this);
        DeletePanel deletePanel = new DeletePanel(this);
        DeleteBookPanel deleteBookPanel = new DeleteBookPanel(this);
        DeleteUserPanel deleteUserPanel = new DeleteUserPanel(this);
        RegisterPanel registerPanel = new RegisterPanel(this);
        RegisterBookPanel rbPanel = new RegisterBookPanel(this);
        RegisterUserPanel ruPanel = new RegisterUserPanel(this);
        CheckInfoPanel checkInfoPanel = new CheckInfoPanel(this);
        HistoryPanel historyPanel = new HistoryPanel(this);

        space.add(mainPanel, "main");
        space.add(loanPanel, "loan");
        space.add(returnPanel, "return");
        space.add(deletePanel,"delete");
        space.add(deleteBookPanel,"deleteBook");
        space.add(deleteUserPanel,"deleteUser");
        space.add(registerPanel, "register");
        space.add(rbPanel, "registerBook");
        space.add(ruPanel, "registerUser");
        space.add(checkInfoPanel, "check");
        space.add(historyPanel, "history");

        this.add(space);
        this.setVisible(true);
    }

    /**
     * GUI에 연결되어 있는 newLibMS를 반환하는 메소드
     *
     * @return    NewLibMS : 연결되어 있는 newLibMS
     */
    public NewLibMS getLibrary()
    {
        return newLibMS;
    }
    
    /**
     * 지정한 이름의 패널로 화면을 전환하는 메소드
     *
     * @param   name : space에 등록한 패널의 이름
     */
    public void showPanel(String name)
    {
        cardLayout.show(space, name);
    }
}
