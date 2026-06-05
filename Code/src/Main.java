
public class Main {

	public static void main(String[] args) {
		
		//boolean stop = false;
		int rows = 5;
		int cols = 5;
		
		char arr2D[][] = Environment.BuildMatrix(rows, cols);
		Boolean visited[][] = new Boolean[rows][cols];
		
		for(int i =0; i < rows;i++) {
			for(int j=0;j < cols;j++) {
				
				visited[i][j]= false;
			}
		}
		
		VacuumCleanerAgent.AutoMovingAgentBFS(arr2D, rows, cols, 0, 0, visited);
				
	}
}
