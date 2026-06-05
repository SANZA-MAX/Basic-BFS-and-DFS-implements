import java.util.Random;

public class Environment {

	private static char chFeatures[] = {'C','D','A'};
	private static int NumDirty = 5;
	
	public static char[] getChar() {
		return chFeatures;
	}
	
	public static int getNumDirty() {
		return NumDirty;
	}
	
	public static int RangeRandom(int intLower,int intUpper) {
		Random random = new Random();
		int intRange = (intUpper - intLower) + 1;
		int Random = random.nextInt(intRange) + intLower;
		
		return Random;
	}

	public static char[][] BuildMatrix(int rows, int cols) {
	char[][] arr2D = new char[rows][];
	
	//if NumDirty was Random
	//NumDirty = RangeRandom(rows,cols); 
	
	for(int i = 0;i < rows;i++) {
		arr2D[i] = new char[cols];
		for(int j =0;j< cols;j++) {
			arr2D[i][j] = chFeatures[0];
		}
	}
	
	
	arr2D[0][0] = chFeatures[2];
	PlaceDirty(arr2D,rows,cols,NumDirty);
	
	return arr2D;
	}
	
	public static void PlaceDirty(char arr2D[][],int rows,int cols,int NumAgents) {
		
		for(int n = 0;n<NumAgents;n++) {
			int intRow = RangeRandom(0,rows-1);
			int intCol = RangeRandom(0,cols-1);
			
			while(arr2D[intRow][intCol] != chFeatures[0]) {
				intRow = RangeRandom(0,rows-1);
				intCol = RangeRandom(0,cols-1);
			}
			
			arr2D[intRow][intCol] = chFeatures[1];
			
		}
	}
	
	public static void Display(char arr2D[][],int intRows,int intCols) {
		for(int i =0;i< intRows;i++) {
			for(int j = 0;j<intCols;j++) {
				System.out.print(arr2D[i][j] + " ");
			}
			System.out.println();
		}
		System.out.println();
	}
	
	


}
