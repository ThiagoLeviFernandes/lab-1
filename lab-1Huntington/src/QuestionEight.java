public class QuestionEight {
        // método estático que calcula a média de um array de inteiros
        public static double getAverage(int[] array) {
            int sum = 0;
            for (int num : array) {
                sum += num; // soma todos os elementos
            }
            return (double) sum / array.length; // retorna a média
        }

        public static void main(String[] args) {
            // usando os mesmos valores do exercício #7
            int value1 = 9;
            int value2 = 9;
            int value3 = 9;

            // array com os três valores
            int[] values = { value1, value2, value3 };

            // mostrando a média
            System.out.println("Average of values[] = " + getAverage(values));
            System.out.println();
        }
    }
