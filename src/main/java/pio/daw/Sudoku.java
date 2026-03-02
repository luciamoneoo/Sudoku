package pio.daw;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;


public class Sudoku implements Playable {
    private Integer[][] matrix; // Holds info about the number in the sudoku
    private List<SudokuChange> changes; // Register every change
    private Boolean isFinish = false;
    private Boolean playerWin = false;
    Byte[][] tablero;

    private static SudokuInput inputFromString(String input) throws Playable.InvalidUserInputException {
        char rowValue = Character.toUpperCase(input.charAt(0));//por si lo pone en minusculas que no de problema
            char colValue = input.charAt(1);
            char n = input.charAt(2);

            if (input == null || input.length() != 3) {
            throw new Playable.InvalidUserInputException(input, "El formato debe tener 3 valores. Ejemplo: B37");
            }
            
            if (!Character.isLetter(rowValue)) {
            throw new Playable.InvalidUserInputException(input, "El primer valor debe ser una letra (A-I).");
            }

            if (!Character.isDigit(colValue) || !Character.isDigit(n)) {
            throw new Playable.InvalidUserInputException(input, "El segundo y tercer valor deben ser numeros(1-9)");
            }

            int row = rowMap.get(rowValue); //coge la letra y lo convierte en el indice que le hemos puesto en el rowmap
            int col = Character.getNumericValue(colValue) - 1;
            int value = Character.getNumericValue(n);

           
          this(row, col, value);

          return new SudokuInput(input);
   

        }
    
    
        
        
    

     private final static Map<Character,Integer> rowMap = Map.of( //para pasar la letra de la fila a un indice 0-8. NO CONVIERTE LETRAS EN NUMEROS
        'A',0,
        'B',1,
        'C',2,
        'D',3,
        'E',4,
        'F',5,
        'G',6,
        'H',7,
        'I',8

     );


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

   private record SudokuChange(SudokuInput before, SudokuInput after) {}

    public Sudoku(){
        //TODO Create a Sudoku with the matrix fill with 0 and an empty list of changes;

        this.matrix = new Integer[9][9]; //inicializacion
        this.changes = new ArrayList<>();

            for(Integer[] row: this.matrix){
            Arrays.fill(row, 0);
        }
    }
       /* otra opcion: for(int row=0; row<9;row++){
                            for(int col =0;col<9;col++){
                            this.tablero[row][col]=0;}
                            
                            } 
        */

    public Sudoku(String sudokuString){
        //TODO Create a sudoku from a string of len 9x9 where every 9 chars correspond to a row


        for(Integer i = 0; i < 9; i++){
            for(Integer j = 0; j < 9; j++){
                Integer strPos = i * 9 + j;
                Integer val = Integer.parseInt(sudokuString.substring(strPos, strPos+1));
                this.matrix[i][j] = val;
            }
        }
    }

    @Override
    public Boolean isFinished() {
        // TODO Auto-generated method stub
        if (this.isFinish) return true;
        for(int i=0; i<9;i++){
            for(int j=0;j<9;i++){
                if(0== this.matrix[i][j]){
                    
                    return false;
                }
            }
        }
        

        return true;
    }


    @Override
    public Boolean didPlayerWin() {
        // TODO Auto-generated method stub
        return this.isFinished && !this.surrender;
    }

    @Override
    public void surrender() {
        // TODO Auto-generated method stub

        this.isFinish = true;
        this.surrender = true;
        
    }

    @Override
    public void renderToConsole() {
        // TODO Auto-generated method stub

        String[] filas = {"A","B","C","D","E","F","G","H","I"}; //para poner la letra de cada fila al lado de cada una

        //filas: poner la letra de cada fila para que el usuario sepa cual es
         for (int row = 0; row < 9; row++){
            System.out.println(filas[row] + " ");
         
        }
        //columnas: si vale 0 pongo un . para indicar hueco
         for (int col = 0; col < 9 ; col++){
            if(tablero[row][col] == 0){
                System.out.println(". ");
            }
            else{
                System.out.println(tablero[row][col] + " ");
            }
        
        //separar visualmente los 3x3 con --- |?

            }
        
        
    }



    @Override
    public void undo() {
        // TODO Auto-generated method stub
        if(this.changes.isEmpty()) return;

        SudokuChange lastChage = this.changes.removeLast();
        int row = lastChange.before().row();
        int col = lastChange.before().col();
        int val = lastChange.before().value();
        this.matrix[row][col] = val;

        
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
       SudokuInput currentInput = new SudokuInput(input.row(), input.col(), currentValue);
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

        this.matrix.toString();
        return "";
    }

}
