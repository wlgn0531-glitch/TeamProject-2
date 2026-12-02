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
    private CardLayout cardLayout = new CardLayout();
    private JPanel space = new JPanel(cardLayout);
    /**
     * MyFrame 클래스의 객체 생성자
     */
    public MyFrame()
    {       
        this.setTitle("");
        this.setSize(800,500);

        BorderLayout bl = new BorderLayout(10,50);
        this.setLayout(bl);

        MainPanel mp = new MainPanel(this);
        LoanPanel lp = new LoanPanel(this);
        ReturnPanel rp = new ReturnPanel(this);
        CheckInfoPanel cp = new CheckInfoPanel(this);
        
        
        space.add(mp, "main");
        space.add(lp, "loan");
        space.add(rp, "return");
        
        this.add(space);
        this.setVisible(true);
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