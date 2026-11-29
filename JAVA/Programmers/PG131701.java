/*
문제 : 연속 부분 수열 합의 개수
난이도 : 2
링크 : https://school.programmers.co.kr/learn/courses/30/lessons/131701
*/

import java.util.HashSet;
import java.util.Set;

public class PG131701 {
	public static void main(String[] args) {
		System.out.println(solution(new int[] { 7, 9, 1, 1, 4 }));
	}

	public static int solution(int[] elements) {
		int n = elements.length;

		// 원형 배열 저장
		int[] arr = new int[n * 2];
		for (int i = 0; i < n; i++) {
			arr[i] = elements[i];
			arr[i + n] = elements[i];
		}

		// 누적합 계산
		int[] pfx = new int[n * 2 + 1];
		for (int i = 0; i < n * 2; i++) {
			pfx[i + 1] = pfx[i] + arr[i];
		}

		// 부분 수열 구하기
		Set<Integer> set = new HashSet<>();
		for (int k = 1; k <= n; k++) {
			for (int i = 0; i < n; i++) {
				int sum = pfx[i + k] - pfx[i];
				set.add(sum);
			}
		}

		// 만들 수 있는 수의 개수 반환
		return set.size();
	}
}
