package community;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

public class BoardManagerImpl implements BoardManager{

	private static List<Board> boardList = new ArrayList<>();
	private static BoardManager manager;
	private File file = new File("data/board.json");
	private Gson gson = new Gson();
	
	public BoardManagerImpl() {
		
	}
	public static BoardManager getManager() {
		if (manager == null) {
			manager = new BoardManagerImpl();
		}
		return manager;
	}
	
	@Override
	public boolean add(Board board) {
		if(board == null) {
			return false;
		}
		boardList.add(board);
		return true;
	}

	@Override
	public List<Board> getAll() {
		
		return boardList;
	}

	@Override
	public Board getBoard(int boardId) {
		for (Board b : boardList) {
			if (b.getBoardId() == boardId) {
				return b;
			}
		}
		return null;
	}

	@Override
	public List<Board> searchBoardByTitle(String boardTitle) {
		List<Board> searchedList = new ArrayList<>();
		for (Board b : boardList) {
			if (b.getBoardTitle().contains(boardTitle)) {
				searchedList.add(b);
			}
		}
		return searchedList;
	}

	@Override 	//userId
	public boolean update(Board board) {
		for (Board b : boardList) {
			if (b.getBoardId() == board.getBoardId()) {
				b = board;
				return true;
			}
		}
		return false;
	}

	@Override
	public boolean delete(int boardId, String userId) {
		for (int i = 0; i < boardList.size(); i++) {
			if (boardList.get(i).getBoardId() == boardId) {
				if (boardList.get(i).getUserId().equals(userId)) {
					boardList.remove(i);
					return true;
				}
			}
		}
		return false;
	}

	@Override
	public void saveData() {
		try(BufferedWriter bw = new BufferedWriter(new OutputStreamWriter( new FileOutputStream(file)))){
			bw.write(gson.toJson(boardList));
			System.out.println("저장 완료");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

	@Override
	public void loadData() {
		if(file.exists()) {
			try(BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(file)))){
				String line;
				StringBuilder sb = new StringBuilder();
				while((line = br.readLine()) != null) {
					sb.append(line);
				}
				Type studentListType = new TypeToken<ArrayList<Board>>() {}.getType();
				boardList = gson.fromJson(sb.toString(), studentListType);
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}

		}		
	}

}
