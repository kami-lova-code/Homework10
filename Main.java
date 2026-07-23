import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] inputArray1 = {15000, 35000, 45000, 23000, 17000};

        double[] outputArray1 = new double[4];

        double sum = 0;
        double max = inputArray1[0];
        double min = inputArray1[0];

        for (int profit : inputArray1) {
            sum = sum + profit;
            if (profit > max) max = profit;
            if (profit < min) min = profit;

            int index1 = 0;
            outputArray1[index1] = 0;

            outputArray1[index1] = sum;
            index1 ++;
            outputArray1[index1] = max;
            index1 ++;
            outputArray1[index1] = min;
            index1 ++;
            outputArray1[index1] = sum / inputArray1.length;

        }

        System.out.println("Входной массив (выплаты): " + Arrays.toString(inputArray1));
        System.out.println("Выходной массив[сумма,максимум,минимум,среднее]" + Arrays.toString(outputArray1));


        int[] inputArray2 = {47000, 18000, 34000, 57000, 36000};

        double[] outputArray2 = new double[inputArray2.length];

        int index2 = 0;

        for (int taxes : inputArray2) {
            outputArray2[index2] = taxes * 0.13;
            index2++;
        }

        System.out.println("Входной массив 2 (выплаты): " + Arrays.toString(inputArray2));
        System.out.println("Выходной массив 2 (налог 13%): " + Arrays.toString(outputArray2));


        int[] inputArray3 = {1000, 6000, 7000, 2000, 4000};

        boolean[] outputArray3 = new boolean[inputArray3.length];

        int index3 = 0;

        for (int limit : inputArray3) {
            outputArray3[index3] = limit > 5000;
            index3++;
        }

        System.out.println(" Входной массив 3 (бонусы): " + Arrays.toString(inputArray3));
        System.out.println(" Выходной массив 3 (флаги > 5000): " + Arrays.toString(outputArray3));


        int[] inputArray4 = {3000, 9000, -2500, 1500, 3300};

        boolean[] outputArray4 = new boolean[1];

        boolean isValid = true;

        for (int balance : inputArray4) {
            if (balance < 0) {
                isValid = false;
                break;

            }
        }

        int index4 = 0;
        outputArray4[index4] = isValid;


        System.out.println("Входной массив 4 (баланс): " + Arrays.toString(inputArray4));
        System.out.println("Выходной массив 4 (нет просрочек): " + Arrays.toString(outputArray4));


        int[] inputArray5 = {15000, -18000, 0, 53000, 37000};

        int[] outputArray5 = new int[1];

        int index5 = 0;


        for (int income : inputArray5) {
            if (income > 0) {
                index5++;
            }
        }
        outputArray5[0] = index5;

        System.out.println("inputArray5:  " + Arrays.toString(inputArray5));
        System.out.println("outputArray5 (Кол-во месяцев): " + Arrays.toString(outputArray5));
    }
}





























