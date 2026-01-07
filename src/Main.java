public class Main {
    public static void main(String[] args) {
        int array[] = {1000 , 200 , 300 , 400 , 500, 600 , 700 , 800 , 900 , 1000};
        int first = 0;
        int second = 0;
        for (int i = 0 ; i < array.length ; i ++ ) {
            if (array[i] > first) {
                second = first;
                first = array[i];
            }
            else if (array[i] > second && array[i] != first) {
                second = array[i];
            }
        }
        System.out.println("The second largest number in the array is : " + second);
    }
}