public class Q_bubble_sort {

    public static void printArray(int[] arr) {

        System.out.print("[");

        for ( int i = 0; i < arr.length; i++ ) {
            System.out.print(arr[i]);
            if ( i < arr.length - 1 ) {
                System.out.print(", ");
            }
        }

        System.out.println("]");

    }

    public static int[] copyArray(int[] arr) {

        int[] copied = new int[arr.length];

        for ( int i = 0; i < arr.length; i++ ) {
            copied[i] = arr[i];
        }

        return copied;
    }

    public static void bubbleSort(int[] arr) {

    }

    public static void run(int[] origin) {

        System.out.println("[원본]");
        printArray(origin);

        System.out.println("[정렬]");
        int[] copied = copyArray(origin);
        bubbleSort( copied );
        printArray( copied );

    }

    static void main(String[] args) {
        run(new int[]{5, 3, 8, 1, 9, 2});
        run(new int[]{1, 2, 3, 5, 8, 9});
        run(new int[]{9, 8, 5, 3, 2, 1});
    }
}
