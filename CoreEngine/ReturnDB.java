package CoreEngine;

import java.util.ArrayList;

/**
 * 반납객체를 저장하는 클래스
 *
 * @author (202332029정지후,202332006정준영,2024320049박동규)
 * @version (2026/12/08)
 */
public class ReturnDB
{   
    private ArrayList<Return> db;

    /**
     * 반남 객체를 저장할 데이터베이스를 초기화하는 메소드
     *
     */
    public void setReturnDB()
    {
        this.db = new ArrayList<Return>();
    }

    /**
     * 반납객체를 returnDB에 추가하는 메소드
     *
     * @param  returnData : DB에 추가할 반납객체
     */
    public void addReturn(Return returnData)
    {
        db.add(returnData);
    }

    /**
     * 대출과 반납의 기록을 출력하는 메소드
     *
     * @return    과거 대출했던 기록과 반납했던 기록
     */
    public String usedHistory()
    {
        String message = "";
        for(Return returnData : db){
            message += returnData.display() + "\n" +
                        "----------------------------\n";
        }
        return message;
    }
}