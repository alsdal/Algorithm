/*
문제 : 호텔 대실
난이도 : 2
링크 : https://school.programmers.co.kr/learn/courses/30/lessons/155651
*/

import java.util.Arrays;
import java.util.Comparator;
import java.util.PriorityQueue;

public class PG155651 {
	public static void main(String[] args) {
		System.out.println(solution(new String[][] { { "15:00", "17:00" }, { "16:40", "18:20" }, { "14:20", "15:20" },
				{ "14:10", "19:20" }, { "18:20", "21:20" } }));
	}

	public static int solution(String[][] book_time) {
		// 청소시간 10분 추가하여 int배열로 변환
		int[][] book_minutes = new int[book_time.length][2];
		for (int i = 0; i < book_time.length; i++) {
			book_minutes[i][0] = toMinutes(book_time[i][0]);
			book_minutes[i][1] = toMinutes(book_time[i][1]) + 10;
		}

		// 대실 시작 시간 순 정렬
		Arrays.sort(book_minutes, new Comparator<int[]>() {
			@Override
			public int compare(int[] a, int[] b) {
				return Integer.compare(a[0], b[0]);
			}
		});

		// 끝나는 시간 기준 우선순위큐 저장
		PriorityQueue<Integer> pq = new PriorityQueue<>();
		for (int[] booking : book_minutes) {
			int start = booking[0];
			int end = booking[1];

			// 객실 재사용 가능한 경우 기존 객실 빼기
			if (!pq.isEmpty() && pq.peek() <= start) {
				pq.poll();
			}
			// 객실 추가
			pq.offer(end);
		}

		return pq.size();
	}

	// 시간 문자열 -> 분으로 변환
	public static int toMinutes(String time) {
		String[] t = time.split(":");
		int h = Integer.parseInt(t[0]);
		int m = Integer.parseInt(t[1]);
		return h * 60 + m;
	}
}
