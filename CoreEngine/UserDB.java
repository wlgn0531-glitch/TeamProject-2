package CoreEngine;

import java.util.HashMap;

/**
 * 이용자 객체를 저장하는 클래스
 *
 * @author (2023320012 강성하,202332010박성준,202332029정지후,202332006정준영)
 * @version (2026/11/29)
 */
public class UserDB
{
    private HashMap<String, User> db;
    /**
     * UserDB 클래스의 객체 생성자
     *
     */
    public UserDB()
    {
                       
    }

    /**
     * 이용자를 저장할 데이터베이스를 초기화하는 메소드
     *
     */
    public void setUserDB()
    {
        this.db = new HashMap<String, User>();          
    }

    /**
     * 이용자를 찾는 메소드
     *
     * @param  stID : 찾을 이용자의 학번
     * @return User : 찾은 이용자
     */
    public User search(String stID)
    {
        return db.get(stID);
    }
    
        /**
     * 이용자DB에 이미 이용자가 있는지 확인하는 메소드
     *
     * @param  stID 새로 추가하려고 하는 이용자의 학번
     * @return    boolean : 이용자 등록 여부
     */
    public boolean contains(String stID)
    {
        boolean alreadyUser = db.containsKey(stID);
        return alreadyUser;
    }

    /**
     * 이용자를 userDB에 추가하는 메소드
     *
     * @param  user : userDB에 추가할 이용자
     */
    public void addUser(User user)
    {
        db.put(user.getStID(), user);
    }
    
    /**
     * 이용자 객체를 삭제하는 메소드
     *
     * @param  stID : 삭제할 이용자의 학번
     */
    public void deleteUser(String stID)
    {
        db.remove(stID);
    }

}