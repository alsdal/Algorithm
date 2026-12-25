/*
문제 : 기능개발
난이도 : 2
링크 : https://school.programmers.co.kr/learn/courses/30/lessons/42586
*/

import java.util.*;

public class PG42586 {
	public int[] solution(int[] progresses, int[] speeds) {
		int n = progresses.length;
		Queue<Integer> queue = new LinkedList<>();

		// 남은 일수 변환하고 큐에 저장
		for (int i = 0; i < n; i++) {
			int days = (int) Math.ceil((100 - progresses[i]) / (double) speeds[i]);
			queue.offer(days);
		}

		// 배포 개수 계산하여 리스트 저장
		List<Integer> list = new ArrayList<>();
		while (!queue.isEmpty()) {
			int cur = queue.poll();
			int cnt = 1;

			while (!queue.isEmpty() && queue.peek() <= cur) {
				queue.poll();
				cnt++;
			}
			list.add(cnt);
		}

		// 배열 변환
		int[] answer = new int[list.size()];
		for (int i = 0; i < list.size(); i++) {
			answer[i] = list.get(i);
		}
		return answer;
	}
}
