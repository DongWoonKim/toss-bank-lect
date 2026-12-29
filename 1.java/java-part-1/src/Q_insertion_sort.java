public class Q_insertion_sort {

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

    // * 삽입정렬
    // 앞쪽은 이미 정렬된 상태. i번째 값(key)을 앞쪽의 알맞은 자리에 끼워 넣는다.
    // key보다 큰 값들은 한 칸씩 뒤로 민다.
    public static void insertionSort(int[] arr) {

        for ( int i = 1; i < arr.length; i++ ) {

            int key = arr[i];
            int j = i - 1;

            while ( j >= 0 ) {

                if ( arr[j] > key ) {
                    arr[j + 1] = arr[j]; // 뒤로 한 칸 밀기
                    j--;
                } else {
                    break;
                }

            }
            arr[j + 1] = key;

        }

    }

    public static void run(int[] origin) {

        System.out.println("[원본]");
        printArray(origin);

        System.out.println("[정렬]");
        int[] copied = copyArray(origin);
        insertionSort( copied );
        printArray( copied );

    }

    static void main(String[] args) {
        run(new int[]{5, 3, 8, 1, 9, 2});
        run(new int[]{1, 2, 3, 5, 8, 9});
        run(new int[]{9, 8, 5, 3, 2, 1});
    }
}
