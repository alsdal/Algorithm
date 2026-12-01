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

	public int solution(int n, int[][] edge) {
		// 거리 배열 초기화
		dist = new int[n + 1];
		Arrays.fill(dist, -1);

		// 인접 리스트 초기화
		graph = new ArrayList<>();
		for (int i = 0; i <= n; i++) {
			graph.add(new ArrayList<>());
		}
		for (int[] v : edge) {
			graph.get(v[0]).add(v[1]);
			graph.get(v[1]).add(v[0]);
		}

		// bfs로 각 노드까지의 거리 구하기
		bfs(1);

		// 가장 멀리 떨어진 거리 계산
		int maxDist = 0;
		for (int d : dist) {
			maxDist = Math.max(maxDist, d);
		}

		// 가장 멀리 떨어진 노드 개수 계산
		int cnt = 0;
		for (int d : dist) {
			if (d == maxDist) {
				cnt++;
			}
		}

		return cnt;
	}

	// 거리 배열 채우기
	public static void bfs(int v) {
		Queue<Integer> queue = new LinkedList<>();
		dist[v] = 0;
		queue.add(v);

		while (!queue.isEmpty()) {
			int cur = queue.poll();
			for (int next : graph.get(cur)) {
				if (dist[next] == -1) {
					queue.add(next);
					dist[next] = dist[cur] + 1;
				}
			}
		}
	}
}
