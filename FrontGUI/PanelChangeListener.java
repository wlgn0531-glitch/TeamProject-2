package FrontGUI;

import java.awt.event.*;

/**
 * PanelChangeListener 클래스의 설명을 작성하세요.
 *
 * @author (작성자 이름)
 * @version (버전 번호 또는 작성한 날짜)
 */
public class PanelChangeListener implements ActionListener
{
    private MyFrame frame;
    private String panelName;

    public PanelChangeListener(MyFrame frame, String panelName)
    {
        this.frame = frame;
        this.panelName = panelName;
    }

    
    public void actionPerformed(ActionEvent e)
    {
        frame.showPanel(panelName);
    }
}
