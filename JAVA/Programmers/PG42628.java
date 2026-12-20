/*
문제 : 이중우선순위큐
난이도 : 3
링크 : https://school.programmers.co.kr/learn/courses/30/lessons/42628
*/

import java.util.Collections;
import java.util.PriorityQueue;

public class PG42628 {
	public static int[] solution(String[] operations) {
		PriorityQueue<Integer> minPQ = new PriorityQueue<>();
		PriorityQueue<Integer> maxPQ = new PriorityQueue<>(Collections.reverseOrder());

		for (String s : operations) {
			// 연산 파싱
			String[] op = s.split(" ");
			String cmd = op[0];
			int num = Integer.parseInt(op[1]);

			// 삽입
			if (cmd.equals("I")) {
				minPQ.offer(num);
				maxPQ.offer(num);
			}
			// 삭제
			else {
				if (minPQ.isEmpty()) {
					continue;
				}
				// 최댓값 삭제
				if (num == 1) {
					int max = maxPQ.poll();
					minPQ.remove(max);
				}
				// 최솟값 삭제
				if (num == -1) {
					int min = minPQ.poll();
					maxPQ.remove(min);
				}
			}
		}

		if (minPQ.isEmpty()) {
			return new int[] { 0, 0 };
		}

		return new int[] { maxPQ.peek(), minPQ.peek() };
	}
}
