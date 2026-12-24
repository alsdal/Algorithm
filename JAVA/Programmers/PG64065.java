/*
문제 : 튜플
난이도 : 2
링크 : https://school.programmers.co.kr/learn/courses/30/lessons/64065
*/

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Set;

public class PG64065 {
	public static void main(String[] args) {
		int[] arr = solution("{{2},{2,1},{2,1,3},{2,1,3,4}}");
		for (int i : arr) {
			System.out.println(i);
		}
	}

	public static int[] solution(String s) {
		// 문자열 파싱
		s = s.substring(2, s.length() - 2);
		String[] str = s.split("\\},\\{");

		// 2차원 배열 변환
		String[][] arr = new String[str.length][];
		for (int i = 0; i < str.length; i++) {
			arr[i] = str[i].split(",");
		}

		// 집합 크기 순 정렬
		Arrays.sort(arr, new Comparator<String[]>() {
			@Override
			public int compare(String[] a, String[] b) {
				return Integer.compare(a.length, b.length);
			}
		});

		// 튜플 배열에 담기
		Set<Integer> set = new HashSet<>();
		int[] answer = new int[arr.length];
		int idx = 0;
		for (String[] group : arr) {
			for (String num : group) {
				int n = Integer.parseInt(num);
				if (set.add(n)) {
					answer[idx++] = n;
				}
			}
		}
		return answer;
	}
}
