import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        int[] inputArray1 = {15000, 35000, 45000, 23000, 17000};

        double[] outputArray1 = new double[4];

        double sum = 0;
        double max = inputArray1[0];
        double min = inputArray1[0];

        for (int i = 0; i < inputArray1.length; i++) {

            sum += inputArray1[i];

            if (inputArray1[i] > max) {
                max = inputArray1[i];
            }

            if (inputArray1[i] < min) {
                min = inputArray1[i];
            }


            double average = sum / inputArray1.length;


            outputArray1[0] = sum;
            outputArray1[1] = max;
            outputArray1[2] = min;
            outputArray1[3] = average;
        }

            System.out.println("Входной массив (выплаты): " + Arrays.toString(inputArray1));
            System.out.println("Выходной массив[сумма,максимум,минимум,среднее]" + Arrays.toString(outputArray1));



        int[] inputArray2 = {47000, 18000, 34000, 57000, 36000};

        double[] outputArray2 = new double[inputArray2.length];

        for (int k = 0; k < inputArray2.length; k++) {

            outputArray2[k] = inputArray2[k] * 0.13;
        }

            System.out.println("Входной массив 2 (выплаты): " + Arrays.toString(inputArray2));
            System.out.println("Выходной массив 2 (налог 13%): " + Arrays.toString(outputArray2));



        int[] inputArray3 = {1000, 6000, 7000, 2000, 4000};

        boolean[] outputArray3 = new boolean[inputArray3.length];

        for (int b = 0; b < inputArray3.length; b++) {
            if (inputArray3[b] > 5000) {
                outputArray3[b] = true;
            } else {
                outputArray3[b] = false;
            }
        }



            System.out.println(" Входной массив 3 (бонусы): " + Arrays.toString(inputArray3));
            System.out.println(" Выходной массив 3 (флаги > 5000): " + Arrays.toString(outputArray3));





        int[] inputArray4 = {3000, 9000, -2500, 1500, 3300};

        boolean[] outputArray4 = new boolean[1];

        outputArray4[0] = true;

        for (int j = 0; j < inputArray4.length; j++) {
            if (inputArray4[j] < 0) {
                outputArray4[0] = false;
                break;

            }
        }

            System.out.println("Входной массив 4 (баланс): " + Arrays.toString(inputArray4));
            System.out.println("Выходной массив 4 (нет просрочек): " + Arrays.toString(outputArray4));




        int[] inputArray5 = {15000, -18000, 0, 53000, 37000};


        float sumOne = 0;
        float maxOne = inputArray5[0];
        float minOne = inputArray5[0];
        int profitableMonthsCount = 0;


        for (int profit : inputArray5) {
            sumOne += profit;
            if (profit > maxOne) {
                maxOne = profit;
            }
            if (profit < minOne) {
                minOne = profit;
            }
            if (profit > 0) {
                profitableMonthsCount++;
            }
        }
        float averageOne = sumOne / inputArray5.length;

        float[] taxes = new float[inputArray5.length];
        int index = 0;
        for (int value : inputArray5) {
            if (value > 0) {
                taxes[index] = Math.round(value * 0.13f);
            } else {
                taxes[index] = 0.0f;
            }
            index++;
        }


                        float[] outputArray5 = new float[5];
                        outputArray5[0] = sumOne;
                        outputArray5[1] = maxOne;
                        outputArray5[2] = minOne;
                        outputArray5[3] = averageOne;
                        outputArray5[4] = profitableMonthsCount;

                        System.out.println("Входной массив 5 (прибыль) : " + Arrays.toString(inputArray5));
                        System.out.println("Налоги 13 % по месяцам(через for each : " + Arrays.toString(taxes));
                        System.out.println("Выходной массив 5 [Сумма,Макс,Мин,Среднее,Количество прибыльных]:" + Arrays.toString(outputArray5));


                    }
                }




























