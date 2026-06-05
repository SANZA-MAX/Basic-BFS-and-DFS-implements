
public class RoomCoordinates {

	private int Row;
	private int Col;
	
	public RoomCoordinates(int row,int col) {
		this.setRow(row);
		this.setCol(col);
	}

	public int getRow() {
		return Row;
	}

	public void setRow(int row) {
		Row = row;
	}

	public int getCol() {
		return Col;
	}

	public void setCol(int col) {
		Col = col;
	}
}
