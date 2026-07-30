package community;

import java.util.List;

public interface BoardManager {
	boolean add(Board board);
	List<Board> getAll();
	Board getBoard(int boardId);
	List<Board> searchBoardByTitle(String boardTitle);
	boolean update(Board board);
	boolean delete(int boardId, String userId);
	void saveData();
	void loadData();
}
