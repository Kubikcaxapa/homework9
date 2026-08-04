//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //Задача 1
    int[] inputArray1 = {1, 2, 3, 4, 5};
    int sum = 0;
    int max = inputArray1[0];
    int min = inputArray1[0];
    for (int i : inputArray1) {
        sum = sum + i;
        if (i > max) {
            max = i;
        }
        if (i < min) {
            min = i;
        }
    }
    float avg = (float)sum / inputArray1.length;
    float[] outputArray1 = {sum, max, min, avg};
    System.out.println(Arrays.toString(inputArray1));
    System.out.println(Arrays.toString(outputArray1));
    //Задача 2
    int[] inputArray2 = {6000, 7000, 8000, 9000, 10000};
    float[] outputArray2 = new float[5];
    int index = 0;
    for (int i : inputArray2) {
        if (i < 0) {
            break;
        }
        outputArray2[index] = inputArray2[index] * 0.13f;
        index++;
    }
    System.out.println(Arrays.toString(inputArray2));
    System.out.println(Arrays.toString(outputArray2));
    //Задача 3
    int[] inputArray3 = {4000, 6000, 3000, 7500, 5000};
    boolean[] outputArray3 = new boolean[5];
    int index1 = 0;
    for (int bonus : inputArray3) {
        if (bonus > 5000) {
            outputArray3[index1] = true;
        } else {
            outputArray3[index1] = false;
        }
        index1++;
    }
    System.out.println(Arrays.toString(inputArray3));
    System.out.println(Arrays.toString(outputArray3));
    //Задача 4
    int[] inputArray4 = {100, 200, 300, -100, 400};
    boolean[] outputArray4 = new boolean[1];
    outputArray4[0] = true;
    for (int balance : inputArray4) {
        if (balance < 0) {
            outputArray4[0] = false;
            break;
        }
    }
    System.out.println(Arrays.toString(inputArray4));
    System.out.println(Arrays.toString(outputArray4));
    //Задача 5
    int [] inputArray5 = {10, -20, 50, 30, 0};
    int count =0;
    int [] outputArray5 = new int[1];
    for (int profit : inputArray5) {
        if (profit > 0) {
            count++;
        }
    }
    outputArray5[0] = count;
    System.out.println(Arrays.toString(inputArray5));
    System.out.println(Arrays.toString(outputArray5));
}
