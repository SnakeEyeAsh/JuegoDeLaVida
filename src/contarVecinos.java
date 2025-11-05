public class contarVecinos {
    public static int contarVecinosVivos(int[][] mundo, int fila, int columna) {
        int vecinos = 0;
        int filas = mundo.length;
        int columnas = mundo[0].length;

        // Recorrer las 8 posiciones adyacentes
        for(int i = -1; i <= 1; i++) {
            for(int j = -1; j <= 1; j++) {
                // Saltar la celda actual
                if(i == 0 && j == 0) continue;

                // Usar módulo para wrap-around (conectar extremos)
                int nuevaFila = (fila + i + filas) % filas;
                int nuevaColumna = (columna + j + columnas) % columnas;

                vecinos += mundo[nuevaFila][nuevaColumna];
            }
        }

        return vecinos;
    }

}
