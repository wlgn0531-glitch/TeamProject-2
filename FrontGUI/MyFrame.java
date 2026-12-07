package FrontGUI;

import CoreEngine.*;
import javax.swing.*;
import java.awt.*;

/**
 * MyFrame 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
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

        this.add(space);
        this.setVisible(true);
    }

    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public NewLibMS getLibrary()
    {
        return newLibMS;
    }
    
    /**
     * 메소드 예제 - 사용자에 맞게 주석을 바꾸십시오.
     *
     * @param  y  메소드의 샘플 파라미터
     * @return    x 와 y의 합
     */
    public void showPanel(String name)
    {
        cardLayout.show(space, name);
    }

}
