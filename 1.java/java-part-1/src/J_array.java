
// * 배열
// 같은 타입의 여러 변수를 하나의 묶음으로 다루는 것
// 변수와 달리 배열은 각 저장공간이 연속적으로 배치되어 있다.

// - 주소 간격 = 요소 타입의 크기 (int는 4byte라서 4씩 차이난다)
// int[] scores = new int[3];
// &1 -> &5 -> &9

// * 배열의 생성
// 타입[] 변수이름 = new 타입[길이]
// 배열의 첫 번째 주소를 알면 나머지 주소를 알 수 있다.

public class J_array {

    public static void exam1() {

        // int eng, int math, int sci
        int[] scores = new int[3];

    }

    static void main(String[] args) {

    }
}
