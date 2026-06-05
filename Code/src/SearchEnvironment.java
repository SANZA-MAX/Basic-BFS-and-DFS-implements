import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class SearchEnvironment {

	//private static int MRow = -1;
	//private static int MCol =0;
	
	//Depth First Search Algorithm
	public static void DFSMoving(char arr2D[][],int intRows,int intCols,int IRow,int ICol,Boolean visited[][]) {
		int costCounter = 0;
		int NumNodes = 0;
		int CleanedCounter = 0;
		
		
		Stack<RoomCoordinates> st = new Stack<RoomCoordinates>();
		Stack<RoomCoordinates> cost = new Stack<RoomCoordinates>();
		Stack<RoomCoordinates> NodesExpand = new Stack<RoomCoordinates>();
		
		st.push(new RoomCoordinates(IRow,ICol));

		while(!st.isEmpty()) {
			
			RoomCoordinates coord = st.pop();
			int row = coord.getRow();
			int col = coord.getCol();
			
			costCounter = cost.size() + 6;
			NumNodes = NodesExpand.size() + 1;
			
			if((row >= 0 && col >= 0 && row < intRows && col < intCols))	{
				cost.push(new RoomCoordinates(row,col));
			}
			
			
			if(!VacuumCleanerAgent.IsValid(visited,row,col,intRows,intCols)) {
				continue;
			}
			
			
			
			if(CleanedCounter != Environment.getNumDirty() && (arr2D[row][col] == Environment.getChar()[1]) ) {
			CleanedCounter++;
			}else if(CleanedCounter == Environment.getNumDirty()) {
				
				break;
			}
			
			
			NodesExpand.push(new RoomCoordinates(row,col));
			
			visited[row][col] = true;
			
			
			VacuumCleanerAgent.AgentAction(arr2D,intRows,intCols,row,col,costCounter,NumNodes);
			
			
			for(int i = 0;i < 2;i++) {
				 int x = row + VacuumCleanerAgent.getDRow()[i];
				 int y = col + VacuumCleanerAgent.getDCol()[i];
				 
				 st.push(new RoomCoordinates(x,y));
			}
				
			
		}
		
	}
	
	//Breadth-First Search Algorithm
	public static void BFS(char[][] arr2D,int Rows,int Cols,int IRow,int ICol,Boolean visited[][] ) {
	
		Queue<RoomCoordinates> que = new LinkedList<>();
		int NodesExpanded = 0;
		int CleanedNodes = 0;
		
		que.add(new RoomCoordinates(IRow,ICol));
		
		
		
		while(!que.isEmpty()) {
			
			RoomCoordinates coord = que.poll();
			int row = coord.getRow();
			int col = coord.getCol();
			
			if(!VacuumCleanerAgent.IsValid(visited, row, col, Rows, Cols)) {
				continue;
			}
			
			if(CleanedNodes != Environment.getNumDirty() && (arr2D[row][col] == Environment.getChar()[1])) {
				CleanedNodes++;
				System.out.println("Number of Cleaned Rooms : " + CleanedNodes);
			}else if(CleanedNodes == Environment.getNumDirty()) {
				break;
			}
			
			NodesExpanded++;
			
			visited[row][col] = true;
			
			VacuumCleanerAgent.AgentAction(arr2D, Rows, Cols, row, col,0, NodesExpanded);
			
			
			for(int i = 0;i < 2;i++) {
				int x = row + VacuumCleanerAgent.getDRow()[i];
				int y = col + VacuumCleanerAgent.getDCol()[i];
				
				que.add(new RoomCoordinates(x,y));
				
			}
			
			
			
		}
	}
	
	public static int Depth_LimitedSearch(char[][] arr2D,int Rows,int Cols,int IRow,int ICol,Boolean visited[][],int Limit){
		
		Stack<RoomCoordinates> st = new Stack<RoomCoordinates>();
		//int depth = 0;
		int CleanedNodes = 0;
		int NodesExpanded = 0;
		
		st.add(new RoomCoordinates(IRow,ICol));
		
		while(!st.isEmpty()) {
			
			RoomCoordinates coord = st.pop();
			int row = coord.getRow();
			int col = coord.getCol();
			
			if(!VacuumCleanerAgent.IsValid(visited, row, col, Rows, Cols)) {
				continue;
			}
			
			if(CleanedNodes != Environment.getNumDirty() && (arr2D[row][col] == Environment.getChar()[1])) {
				CleanedNodes++;
			}else if(CleanedNodes == Environment.getNumDirty()) {
				break;
			}
				
			  //if(depth > Limit) { break; }
			 
			
			//depth++;
			
			
			visited[row][col] = true;
			
			NodesExpanded++;
			
			VacuumCleanerAgent.AgentAction(arr2D, Rows, Cols, row, col,0, NodesExpanded);
			
			for(int i = 0;i < 2;i++) {
				int x = row + VacuumCleanerAgent.getDRow()[i];
				int y = col + VacuumCleanerAgent.getDCol()[i];
				
				st.add(new RoomCoordinates(x,y));
			}
			
			
		}
		return CleanedNodes;
	}
	
	public static void Iterative_DeepeningSearch(char[][] arr2D,int Rows,int Cols,int IRow,int ICol,Boolean visited[][]) {
		int depth = 8;
		int cutoff = 5;
		
		for(int i = 0;i < depth;i++) {
			int result = Depth_LimitedSearch(arr2D,Rows,Cols,IRow,ICol,visited,i);
			
			if(result == cutoff) {
				System.out.println("Depth-Limited Search Result : " + result );
				break;
			}
		}
		System.out.println();
	}
}
