
public class GridIterator implements Iterator {

    Cell[][] cells;
    int rowLength = 0;
    int row = 0;
    int col = 0;
 
    public GridIterator(Cell[][] givenGrid) {
        cells = givenGrid;
        rowLength = cells[0].length;
        return;
    }

    public boolean has_next() {
        if (col >= cells.length-1 || cells[col][row] == null) { // on basis of squaregrid, cells[0].
            return false;
        }
        return true;
    };

    public Cell next() {
        
        Cell nextCell = cells[col][row];

        if (row >= rowLength-1) {
            row = 0;
            col++;
        }
        else {
            row++;
        }

        
        return nextCell;
    }
}
