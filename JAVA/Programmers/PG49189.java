/*
문제 : 가장 먼 노드
난이도 : 3
링크 : https://school.programmers.co.kr/learn/courses/30/lessons/49189
*/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class PG49189 {
	static List<List<Integer>> graph;
	static int[] dist;

	public static int solution(int n, int[][] edge) {
		// 거리배열 초기화
		dist = new int[n + 1];
		Arrays.fill(dist, -1);

		// 그래프 초기화
		graph = new ArrayList<>();
		for (int i = 0; i <= n; i++) {
			graph.add(new ArrayList<>());
		}
		for (int[] e : edge) {
			graph.get(e[0]).add(e[1]);
			graph.get(e[1]).add(e[0]);
		}

		// bfs 수행
		bfs(1);

		// 가장 멀리 떨어진 거리 계산
		int maxDist = 0;
		for (int d : dist) {
			maxDist = Math.max(maxDist, d);
		}

		// 가장 멀리 떨어진 노드 개수 세기
		int cnt = 0;
		for (int d : dist) {
			if (d == maxDist) {
				cnt++;
			}
		}
		return cnt;
	}

	public static void bfs(int v) {
		Queue<Integer> queue = new LinkedList<>();
		queue.offer(v);
		dist[v] = 0;

		while (!queue.isEmpty()) {
			int cur = queue.poll();
			for (int next : graph.get(cur)) {
				if (dist[next] == -1) {
					queue.offer(next);
					dist[next] = dist[cur] + 1;
				}
			}
		}
	}
}
