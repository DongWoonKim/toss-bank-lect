public class Q_selection_sort {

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

    // * 선택 정렬
    // i 번째 자리에 들어갈 값 = i ~ 끝 중 가장 작은 값 -> 찾아서 i번째와 스왑
    public static void selectionSort(int[] arr) {
        // 5, 3, 8, 1, 9, 2
        // i : 5
        // j : 3, 8, 1, 9, 2 => 최소값 : 1
        // 1, 3, 8, 5, 9, 2
        // i : 3
        // j : 8, 5, 9, 2 => 최소값 : 2
        // 1, 2, 8, 5, 9, 3

        for ( int i = 0; i < arr.length - 1; i++ ) {
            int minIdx = i;
            for ( int j = i + 1; j < arr.length; j++ ) {
               if ( arr[j] < arr[minIdx] ) {
                   minIdx = j;
               }
            }

            int temp = arr[i];
            arr[i] = arr[minIdx];
            arr[minIdx] = temp;
        }

    }

    public static void run(int[] origin) {

        System.out.println("[원본]");
        printArray(origin);

        System.out.println("[정렬]");
        int[] copied = copyArray(origin);
        selectionSort( copied );
        printArray( copied );

    }

    static void main(String[] args) {

        run(new int[]{5, 3, 8, 1, 9, 2});
        run(new int[]{1, 2, 3, 5, 8, 9});
        run(new int[]{9, 8, 5, 3, 2, 1});

    }
}
