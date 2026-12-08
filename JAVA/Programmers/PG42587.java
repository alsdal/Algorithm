/*
문제 : 프로세스
난이도 : 2
링크 : https://school.programmers.co.kr/learn/courses/30/lessons/42587
*/

import java.util.*;

public class PG42587 {
	public static int solution(int[] priorities, int location) {
		// 프로세스 인덱스 큐에 삽입
		Queue<Integer> queue = new LinkedList<>();
		for (int i = 0; i < priorities.length; i++) {
			queue.offer(i);
		}

		int cnt = 0;
		while (!queue.isEmpty()) {
			int cur = queue.poll();
			boolean hasHigher = false;

			// 우선순위가 더 높은 프로세스 확인
			for (int i : queue) {
				if (priorities[i] > priorities[cur]) {
					hasHigher = true;
					break;
				}
			}

			// 큐에 다시 넣기
			if (hasHigher) {
				queue.offer(cur);
				continue;
			}

			// 실행 횟수 계산
			cnt++;
			if (cur == location) {
				return cnt;
			}
		}

		return -1;
	}
}
