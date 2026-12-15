/*
문제 : 입국심사
난이도 : 3
링크 : https://school.programmers.co.kr/learn/courses/30/lessons/43238
*/

public class PG43238 {
	public static void main(String[] args) {
		System.out.println(solution(6, new int[] { 7, 10 }));
	}

	public static long solution(int n, int[] times) {
		// 최대 시간 계산
		int maxTime = 0;
		for (int time : times) {
			maxTime = Math.max(maxTime, time);
		}

		// 최소, 최대 시간 설정
		long left = 0;
		long right = (long) maxTime * n;

		// 시간 기준 이분탐색
		while (left < right) {
			long mid = (left + right) / 2;

			// 심사 가능 인원 계산
			long cnt = 0;
			for (int time : times) {
				cnt += mid / time;
			}

			// lower bound 이분탐색
			if (cnt >= n) {
				right = mid;
			} else {
				left = mid + 1;
			}
		}

		return left;
	}
}
