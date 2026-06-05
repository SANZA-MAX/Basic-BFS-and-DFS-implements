
public class VacuumCleanerAgent {

	private static int dRow[] = { 0, 1 };
	private static int dCol[] = { 1, 0 };

	public static int[] getDRow() {
		return dRow;
	}

	public static int[] getDCol() {
		return dCol;
	}

	public static boolean IsValid(Boolean visit[][], int Row, int Col, int intRows, int intCols) {

		if (Row < 0 || Col < 0 || Row >= intRows || Col >= intCols) {
			return false;
		}

		if (visit[Row][Col]) {
			return false;
		}
		return true;
	}

	public static void AutoMovingAgentDFS(char arr2D[][], int intRows, int intCols, int IRow, int ICol,
			Boolean visited[][]) {
		SearchEnvironment.DFSMoving(arr2D, intRows, intCols, IRow, ICol, visited);
		System.out.println("All Dirty Room are Cleaned Using Depth-First Search!!");
	}

	public static void AutoMovingAgentBFS(char[][] arr2D, int Rows, int Cols, int IRow, int ICol, Boolean visited[][]) {
		SearchEnvironment.BFS(arr2D, Rows, Cols, IRow, ICol, visited);
		System.out.println("All Dirty Room are Cleaned Using Breath-First Search!!");
	}

	public static void AutoMovingAgentIDS(char[][] arr2D, int Rows, int Cols, int IRow, int ICol, Boolean visited[][]) {
		SearchEnvironment.Iterative_DeepeningSearch(arr2D, Rows, Cols, IRow, ICol, visited);
		System.out.println("All Dirty Room are Cleaned Using Iterative-Deepening Search!!");
	}

	public static void AgentAction(char arr2D[][], int intRows, int intCols, int row, int col, int cost, int NumNodes) {

		if (arr2D[row][col] == Environment.getChar()[1]) {

			arr2D[row][col] = Environment.getChar()[2];
			Moving(row, col);
			Process(row, col);
			Environment.Display(arr2D, intRows, intCols);
			arr2D[row][col] = Environment.getChar()[0];

			System.out.println("The current path cost : " + cost);
			System.out.println("the number of nodes expanded : " + NumNodes + "\n");
		} else if (arr2D[row][col] == Environment.getChar()[0]) {

			arr2D[row][col] = Environment.getChar()[2];
			Moving(row, col);
			Environment.Display(arr2D, intRows, intCols);
			arr2D[row][col] = Environment.getChar()[0];

			System.out.println("The current path cost : " + cost);
			System.out.println("the number of nodes expanded : " + NumNodes + "\n");
		} else {
			arr2D[row][col] = Environment.getChar()[2];
			Environment.Display(arr2D, intRows, intCols);
			arr2D[row][col] = Environment.getChar()[0];

		}

	}

	public static boolean stop(char arr2D[][], int counter, int NumDirty, int row, int col) {
		if (counter != NumDirty && (arr2D[row][col] == Environment.getChar()[1])) {
			return false;
		} else {
			return true;
		}
	}

	public static void Process(int i, int j) {
		System.out.println("Starting to Clean the Room (" + i + " , " + j + ")...");

		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) { // TODO Auto-generated catch block
			e.printStackTrace();
		}

		System.out.println("Almost Done!!!");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) { // TODO Auto-generated catch block
			e.printStackTrace();
		}

		System.out.println("Cleaned cell at (" + i + " , " + j + ")");
	}

	public static void Moving(int i, int j) {

		try {
			Thread.sleep(1500);
		} catch (InterruptedException e) { // TODO Auto-generated catch block
			e.printStackTrace();
		}

		System.out.println("Moved to cell (" + i + " , " + j + ")");
	}

}
