package pio.daw;

import java.util.List;

public class Sudoku implements Playable {
    private Integer[][] matrix; // Holds info about the number in the sudoku
    private List<SudokuChange> changes; // Register every change
    private Boolean isFinish = false;
    private Boolean playerWin = false;

    /**
     * Data structure to store information about changes accesible
     */
    private record SudokuInput(Integer row, Integer col, Integer value) {
        public SudokuInput(String input) throws Playable.InvalidUserInputException {
            // TODO Take an input of the form "B37" and store row = 1, col = 2, value = 7
            this(null, null, null);
        }
        
        @Override
        public final String toString() {
            Character rowChar = (char) ('A' + this.row);
            return String.format("%c%d%d", rowChar, this.col + 1, this.value);
        }
    }

    private record SudokuChange(SudokuInput before, SudokuInput after) {
    }

    public Sudoku(){
        //TODO Create a Sudoku with the matrix fill with 0 and an empty list of changes;
    }

    public Sudoku(String sudokuString){
        //TODO Create a sudoku from a string of len 9x9 where every 9 chars correspond to a row
    }

    @Override
    public Boolean isFinished() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public Boolean didPlayerWin() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public void surrender() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void renderToConsole() {
        // TODO Auto-generated method stub
        
    }

    @Override
    public void undo() {
        // TODO Auto-generated method stub
        
    }

    private Boolean checkRows(){
        // TODO Return true if there is no error related to rows;
        for (int num = 1; num <= 9; num ++){
            for (int i = 0; i < 9; i++){
                int contador = 0;
                for (int j = 0; j< 9; j++){
                    if(num == this.matrix[i][j])contador++;
                    if(contador > 1){
                    return false;
                    }
                }
            }

        }
        return true;
    }

    private Boolean checkCols(){
        // TODO Return true if there is no error related to columns;
for (int num = 1; num <= 9; num ++){
            for (int j = 0; j < 9; j++){
                int contador = 0;
                for (int i = 0; i < 9; i++){
                    if(num == this.matrix[j][i])contador++;
                    if(contador > 1){
                    return false;
                    }
                }
            }

        }
        return true;
    }


    private Boolean checkSquares(){
        // TODO Return true if there is no error related to squares;
        for (int num = 1; num <= 9; num ++){
            for (int cuadrado = 0; cuadrado < 9; cuadrado++){
                int iMin = 3 * (cuadrado / 3); // --> empieza en 3 
                int jMin = 3 * (cuadrado % 3); // --> empieza en 3 
                for(int i = iMin; i < iMin + 3; i++){
                    int contador = 0; // se usa el contador para que si > 1 signifique que hay un n umero repetido
                    for(int j = jMin; j < iMin + 3; j++){
                        if(num == this.matrix[i][j]) contador++;
                        if(contador > 1){
                            return false;
                        }
                    }
                }
                
            }
        }

        return true;
    }

    @Override
    public void nextRound(String userInput) throws InvalidUserInputException, InvalidMovementException {
        // TODO Auto-generated method stub
        //1. crear sudoku input
        //2. obtener pos, col y val del sudoku imput
        //3. obtener valor actual
        //4. actualixar matriz
        //5. hacer chequeos
        //6. si todo va bien --> guardo cambio( en la lista de cambios) y salgo; todo mal -->deshacer cambio y loanzar exceoción

       SudokuInput input = inputFromString(userInput);
       int currentValue = this.matrix[input.row()][input.col()];
       SudokuIput currentInput = new SudokuInput(input.row(), input.col(), currentValue);
       SudokuChange change = new SudokuChange(currentInput, input);
       this.changes.add(change);
       this.matrix[input.row()][input.col()] = input.value();
       if(!this.checkRows() || !this.checkCols() || !this.checkSquares()){
            this.undo();
            throw new InvalidMovementException(userInput, "Asegurate de no repeti números");
       }
        
    }

    @Override
    public void printRules() {
        // TODO Auto-generated method stub

    }

    @Override
    public String toString() {
        // TODO Convert the sudoku matrix in a one line string of len 9x9;
        return "";
    }

}
