package user;

public interface IUserManager {
	// 회원등록
	boolean add(User user);

	// 회원수정
	String updateUser(User user);

	// 회원삭제
	boolean deleteUser(String Id, int password,String LoginId);

	// 회원조회
	String searchUser(String name);
	
	// 로그인
	boolean loginUser(String Id, int password);
	
	// 로그아웃
	void logout();

}
