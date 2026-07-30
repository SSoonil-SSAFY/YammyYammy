package user;

import java.util.ArrayList;
import java.util.List;

public class UserManagerImpl implements IUserManager {

	// 회원들의 정보가 들어갈 목록
	private List<User> userList = new ArrayList<>();
	private static IUserManager manager;
	// 추후 라인 삭제하기
	private String LoginId = "";

	public static IUserManager getManager() {
		if (manager == null) {
			manager = new UserManagerImpl();
		}
		return manager;
	}

	// 회원 등록
	@Override
	public boolean add(User user) {
		// TODO Auto-generated method stub
		if (user == null) {
			System.out.println("값을 제대로 입력해주세요.");
			return false;
		}
		userList.add(user);
		return true;
	}

	// 1. 로그인하면 유저아이디를 return
	// 2. 메인메서드 안에 유저아이디 저장
	// 3. static에 유저아이디
	// 회원 수정
	// 1. 로그인이 된 상태로 메서드 호출을 했느냐
	// 2. 로그인상태라면 유저아이디의 이름, 또는 정보와 수정하고자 하는 정보가 일치하느냐

	// 유저아이디랑 이름은 수정불가
	@Override
	public String updateUser(User user) {
		// TODO Auto-generated method stub

		// loginid ==null이 아닌지
		if (LoginId != null) {

			for (User uuser : userList) {
				if (uuser.getId().equals(user.getId())) {
					System.out.println(user.getName() + "님의 정보를 수정하겠습니다.");
					if(user.getPassword() !=1) {
						uuser.setPassword(user.getPassword());
					}
					if(user.getHeight() !=1) {
						uuser.setHeight(user.getHeight());
					}
					if(user.getWeight() !=1) {
						uuser.setWeight(user.getWeight());
					}
					if(user.getDisease() !=null) {
						uuser.setDisease(user.getDisease());
					}
					
					return uuser.toString(); 
				}

			}

		}
		return null;
	}

	// 1. 로그인하면 유저아이디를 return
	// 2. 메인메서드 안에 유저아이디 저장
	// 3. static에 유저아이디

	@Override
	public boolean deleteUser(String Id, int password, String LoginId) {
		// TODO Auto-generated method stub
		if (LoginId != null) {

			for (User user : userList) {
				if (user.getId().equals(Id) && password == user.getPassword() && Id.equals(LoginId)) {
					System.out.println(user.getName() + "님의 정보를 삭제하겠습니다.");
					userList.remove(user);
					return true;
				}

			}

		}
		System.out.println("아이디와 비밀번호가 일치하지 않습니다.");
		return false;
	}

	// 1. 로그인하면 유저아이디를 return
	// 2. 메인메서드 안에 유저아이디 저장
	// 3. static에 유저아이디
	@Override
	public String searchUser(String loginId) {
		// TODO Auto-generated method stub
		// loginid ==null이 아닌지
		if (loginId != null) {
			for (User user : userList) {
				if (user.getId().equals(loginId)) {
					System.out.println(user.getName() + "님의 정보입니다.");

					return user.toString();

				}

			}
		}
		return null;
	}

	@Override
	public boolean loginUser(String Id, int password) {
		// TODO Auto-generated method stub
		// Id가 존재하는지

		for (User user : userList) {
			if (user.getId().equals(Id) && user.getPassword() == password) {
				// Id로 찾은 user의 비밀번호가 입력받은 비밀번호랑 일치한지
				return true;
			} else {
				System.out.println("비밀번호가 일치하지 않습니다.");
				return false;
			}

		}

		System.out.println("일치하는 아이디가 없습니다.");
		// 일치한다면 return 아이디 ; 아니면 에러, 재입력 요구

		// 재입력 요구

		return false;
	}

	@Override
	public void logout() {
		// TODO Auto-generated method stub

	}

}
