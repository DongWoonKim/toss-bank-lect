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

        

    }

    public static void run(int[] origin) {

        System.out.println("[원본]");
        printArray(origin);

        int[] copied = copyArray(orgin);
        selectionSort( copied );

    }

    static void main(String[] args) {

        run(new int[]{5, 3, 8, 1, 9, 2});
        run(new int[]{1, 2, 3, 5, 8, 9});
        run(new int[]{9, 8, 5, 3, 2, 1});

    }
}
