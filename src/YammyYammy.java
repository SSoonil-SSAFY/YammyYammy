import java.util.List;
import java.util.Scanner;

import community.Board;
import community.BoardManager;
import community.BoardManagerImpl;
import user.IUserManager;
import user.User;
import user.UserManagerImpl;

public class YammyYammy {

	public static String loginId = null;
//	public static User loginUser = null;

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		BoardManager bm = BoardManagerImpl.getManager();
		IUserManager um = UserManagerImpl.getManager();

		boolean isCon = true;

		while (isCon) {

			printStartPage();

			System.out.print("메뉴를 선택하세요 : ");
			int n = Integer.parseInt(sc.nextLine());

			switch (n) {

			case 0: {
				isCon = false;
				break;
			}

			case 1: {
				int bn = 1;

				while (bn > 0) {

					printBoardPage();

					System.out.print("메뉴를 선택하세요 : ");
					bn = Integer.parseInt(sc.nextLine());

					switch (bn) {

					case 0: {
						break;
					}

					case 1, 2: {
						if (bn == 1) {
							printBoardListPage(bm.getAll());
						} else {
							System.out.print("검색할 제목을 입력하세요 : ");
							String searchTitle = sc.nextLine();

							printBoardListPage(bm.searchBoardByTitle(searchTitle));

						}
						
						System.out.println("보고싶은 게시물의 번호를 입력하세요 : ");
						int searchBoardId = Integer.parseInt(sc.nextLine());
						
						printBoardDetailPage(bm.getBoard(searchBoardId));
						pause(sc);
						
						break;
					}

					case 3: {
						if (loginId != null) {
							System.out.print("제목을 입력하세요 : ");
							String boardTitle = sc.nextLine();
	
							System.out.print("내용을 입력하세요 : ");
							String boardContent = sc.nextLine();
	
							Board board = new Board(boardTitle, boardContent, loginId);
	
							bm.add(board);
	
							System.out.println();
							System.out.println("게시글이 등록되었습니다.");
	
						} else {
							System.out.println("로그인을 해주세요.");
						}
						pause(sc);

						break;
					}
					}
				}

				break;
			}

			case 2: {
				if (loginId == null) {

					printLoginPage();

					System.out.print("아이디 : ");
					String userId = sc.nextLine();

					System.out.print("비밀번호 : ");
					int password = Integer.parseInt(sc.nextLine());

					if (um.loginUser(userId, password)) {
						loginId = userId;
						System.out.println();
						System.out.println(userId + "님이 로그인하셨습니다.");
					}

					pause(sc);

				} else {

					System.out.println();
					System.out.println(loginId + "님이 로그아웃하셨습니다.");

					loginId = null;

					pause(sc);
				}

				break;
			}

			case 3: {
				clearConsole();
				if (loginId == null) {
					System.out.println("YAMMY YAMMY 회원가입");
					System.out.println();
	
					System.out.print("아이디 : ");
					String userId = sc.nextLine();
	
					System.out.print("비밀번호 : ");
					int password = Integer.parseInt(sc.nextLine());
	
					System.out.print("이름 : ");
					String userName = sc.nextLine();
					
					System.out.print("키 : ");
					int height = Integer.parseInt(sc.nextLine());
					
					System.out.print("무게 : ");
					int weight = Integer.parseInt(sc.nextLine());
					
					System.out.print("지병(,로 구분) : ");
					String[] disease = sc.nextLine().split(",");
					
					User user = new User(userName, userId, password, height, weight, disease);
					um.add(user);
	
					System.out.println();
					System.out.println("회원가입 정보가 입력되었습니다.");
				}
				else {
					System.out.println("YAMMY YAMMY 내 정보");
					System.out.println();
					System.out.println(um.searchUser(loginId));
					
					System.out.println("탈퇴하시겠습니까? (Y/N)");
					if(sc.nextLine().equals("Y")) {
						System.out.println("탈퇴할 아이디를 입력하세요 : ");
						String quitId = sc.nextLine();
						System.out.println("비밀번호를 입력하세요 : ");
						int quitPwd = Integer.parseInt(sc.nextLine());
						if (um.deleteUser(quitId, quitPwd, loginId)) {
							loginId = null;
						}
						
					}
				}
				pause(sc);
				break;
			}
			}
		}

		clearConsole();

		System.out.println("YammyYammy를 종료합니다.");
		System.out.println("이용해 주셔서 감사합니다.");

		sc.close();
	}

	private static void clearConsole() {
		for (int i = 0; i < 30; i++) {
			System.out.println();
		}
	}

	private static void pause(Scanner sc) {
		System.out.println();
		System.out.print("Enter를 누르면 이전 화면으로 돌아갑니다.");
		sc.nextLine();
	}

	private static void printLogo() {
		System.out.println();
		System.out.println("   Y   Y    AAA    M   M   M   M   Y   Y");
		System.out.println("    Y Y    A   A   MM MM   MM MM    Y Y");
		System.out.println("     Y     AAAAA   M M M   M M M     Y");
		System.out.println("     Y     A   A   M   M   M   M     Y");
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println();
		System.out.println("===========================================");
	}

	private static void printStartPage() {
		clearConsole();

		printLogo();

		System.out.println();

		System.out.println("              [ 1 ] 게시판");

		if (loginId == null) {
			System.out.println("              [ 2 ] 로그인");
			System.out.println("              [ 3 ] 회원가입");
		} else {
			System.out.println("              [ 2 ] 로그아웃");
			System.out.println("              [ 3 ] 내 정보");
		}

		System.out.println("              [ 0 ] 종료");
		System.out.println();
	}

	private static void printLoginPage() {
		clearConsole();

		printLogo();

		System.out.println("              Login to YammyYammy");
		System.out.println();
	}

	private static void printBoardPage() {
		clearConsole();

		printLogo();

		System.out.println("                  게시판 메뉴");
		System.out.println();

		System.out.println("              [ 1 ] 게시판 보기");
		System.out.println("              [ 2 ] 게시판 검색");
		System.out.println("              [ 3 ] 게시판 작성");
		System.out.println("              [ 0 ] 뒤로가기");
		System.out.println();
	}

	private static void printBoardDetailPage(Board b) {
		clearConsole();

		printLogo();

		System.out.println("                  게시판     ");
		System.out.println();

		System.out.println("[" + b.getBoardId() + "] " + b.getBoardTitle());
		System.out.println();
		System.out.println(b.getBoardContent());
		System.out.println();		
		System.out.println("작성자 : " + b.getUserId());
		System.out.println();
		System.out.println();
	}

	private static void printBoardListPage(List<Board> boardList) {
		clearConsole();

		printLogo();

		System.out.println("                  게시판 목록");
		System.out.println();

		if (boardList == null || boardList.isEmpty()) {
			System.out.println("등록된 게시글이 없습니다.");
			return;
		}

		for (Board b : boardList) {
			System.out.println("[" + b.getBoardId() + "] " + b.getBoardTitle());
			System.out.println("작성자 : " + b.getUserId());
			System.out.println();
		}
	}
}