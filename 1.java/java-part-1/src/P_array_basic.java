public class P_array_basic {

    // [요구사항]
    // 점수 배열의 합계, 평균, 최고점, 최저점, 평균 이상 인원을 구한다.
    // 주사위를 1000번 굴려 눈마다 몇 번 나왔는지 센다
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

    public static int sum(int[] arr) {
        int total = 0;

        for ( int i = 0; i < arr.length; i++ ) {
            total += arr[i];
        }

        return total;
    }

    public static double average(int[] arr) {
        return (double) sum(arr) / arr.length;
    }

    public static int maxIndex(int[] arr) {
        int maxIdx = 0;

        for ( int i = 1; i < arr.length; i++ ) {
            if ( arr[i] > arr[maxIdx] ) {
                maxIdx = i;
            }
        }

        return maxIdx;
    }

    public static int minIndex(int[] arr) {
        int minIdx = 0;

        for ( int i = 1; i < arr.length; i++ ) {
            if ( arr[i] < arr[minIdx] ) {
                minIdx = i;
            }
        }

        return minIdx;
    }

    public static int countAbove(int[] arr, double standard) {

        int cnt = 0;

        for ( int i = 0; i < arr.length; i++ ) {
            if ( arr[i] >= standard ) {
                cnt++;
            }
        }

        return cnt;
    }

    static void main(String[] args) {

        int[] scores = {85, 92, 78, 64, 99, 71, 88};

        System.out.println("점수");
        printArray(scores);

        double avg = average(scores);
        System.out.println("합계 : " + sum(scores));
        System.out.printf("평균 : %.2f\n", avg);

        int maxIdx = maxIndex(scores);
        int minIdx = minIndex(scores);
        System.out.println("최고점 : " + scores[maxIdx] + " (" + maxIdx + ")");
        System.out.println("최저점 : " + scores[minIdx] + " (" + minIdx + ")");
        System.out.println("평균 이상 : " + countAbove(scores, avg) + "명");

    }
}
