

public class R_binary_search {

    // [요구사항]
    // 정렬된 배열에서 선형 탐색과 이진 탐색으로 값을 찾고, 비교 횟수를 비교한다.

    public static int compareCnt = 0;

    public static int linearSearch(int[] arr, int target) {

        compareCnt = 0;

        for ( int i = 0; i < arr.length; i++ ) {
            compareCnt++;
            if ( arr[i] == target ) {
                return i;
            }
        }

        return -1;
    }

    public static int binarySearch(int[] arr, int target) {

        compareCnt = 0;
        

        return -1;
    }

    public static void compare(int[] arr, int target) {

        System.out.println("[" + target + " 찾기]");
        int idx1 = linearSearch(arr, target);
        int cnt1 = compareCnt;
        int idx2 = binarySearch(arr, target);
        int cnt2 = compareCnt;

        System.out.println("선형 탐색 : 인덱스 " + idx1 + ", " + cnt1 + "번 비교");
        System.out.println("이진 탐색 : 인덱스 " + idx2 + ", " + cnt2 + "번 비교");

    }

    static void main(String[] args) {

        int[] nums = { 3, 8, 15, 21, 34, 42, 57, 63, 78, 91 };

        compare(nums, 63);
        compare(nums, 3);
        compare(nums, 50);

    }
}
