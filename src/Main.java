import java.util.Arrays;
import java.util.Random;

public class Main {
    public static void main(String[] args) {

        int[][] mundo = {
                {0,0,0,0,0,0},
                {0,0,0,0,0,0},
                {0,0,0,0,0,0},
                {0,0,0,0,0,0},
                {0,0,0,0,0,0},
                {0,0,0,0,0,0},
        };

        for (int i = 0; i <= 5; i++) {
            for (int j = 0; j <= 5; j++) {
                boolean r = new Random().nextBoolean();
                int mortalidad = new Random().nextInt(0,11);
                celula persona = new celula(r);
                if(mortalidad==1){
                    persona.setVivo(false);
                }
                mundo[i][j] = persona.getEstado();

            }
        }
        System.out.println("======================Matriz=========================");
        System.out.println(Arrays.deepToString(mundo)
                .replace("], ", "]\n")
                .replace("[[", "[")
                .replace("]]", "]"));
        System.out.println("=====================================================");

        while (true) {
                try {
                    Thread.sleep(2000);

                    for (int i = 0; i <= 5; i++) {
                        for (int j = 0; j <= 5; j++) {
                            int vecinos = contarVecinos.contarVecinosVivos(mundo, i, j);
                            if (vecinos >= 2 && vecinos <= 5) {
                                mundo[i][j] = 1;
                            } else if (vecinos < 2 || vecinos > 5) {
                                mundo[i][j] = 0;
                            }
                        }
                    }
                    System.out.println("======================Matriz=========================");
                    System.out.println(Arrays.deepToString(mundo)
                            .replace("], ", "]\n")
                            .replace("[[", "[")
                            .replace("]]", "]"));
                    System.out.println("=====================================================");

                } catch (Exception error) {
                    System.out.println(error.getMessage());
                }
            }
        }
    }



