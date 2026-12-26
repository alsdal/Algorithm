/*
문제 : 징검다리
난이도 : 4 
링크 : https://school.programmers.co.kr/learn/courses/30/lessons/43236
*/

import java.util.Arrays;

public class PG43236 {
	public int solution(int distance, int[] rocks, int n) {
		// 거리 오름차순 정렬
		Arrays.sort(rocks);

		int left = 1;
		int right = distance;

		// 거리 기준 이분탐색
		while (left < right) {
			int mid = (left + right + 1) / 2;

			int removed = 0;
			int prev = 0;

			// 제거한 바위 개수 세기
			for (int rock : rocks) {
				// mid보다 거리 작은 바위 제거
				if (rock - prev < mid) {
					removed++;
				} else {
					prev = rock;
				}
			}

			// 마지막 바위 거리 계산
			if (distance - prev < mid) {
				removed++;
			}

			// mid 조정
			if (removed <= n) {
				left = mid;
			} else {
				right = mid - 1;
			}
		}
		return left;
	}
}
