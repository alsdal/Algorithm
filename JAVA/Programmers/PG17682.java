/*
문제 : 다트 게임
난이도 : 1
링크 : https://school.programmers.co.kr/learn/courses/30/lessons/17682
 */

import java.util.*;

public class PG17682 {
	public static void main(String args[]) {
		System.out.println(solution("1S2D*3T"));
	}

	public static int solution(String dartResult) {
		List<Integer> scores = new ArrayList<>();
		int num = 0;

		for (int i = 0; i < dartResult.length(); i++) {
			char c = dartResult.charAt(i);
			// 점수
			if (Character.isDigit(c)) {
				// 10 예외처리
				if (c == '1' && i < dartResult.length() - 1 && dartResult.charAt(i + 1) == '0') {
					num = 10;
					i++;
				} else {
					num = c - '0';
				}
			}
			// 보너스
			else if (c == 'S' || c == 'D' || c == 'T') {
				// 보너스 계산
				if (c == 'S') {
					num = (int) Math.pow(num, 1);
				} else if (c == 'D') {
					num = (int) Math.pow(num, 2);
				} else {
					num = (int) Math.pow(num, 3);
				}
				// 점수 저장
				scores.add(num);
			}
			// 옵션
			else if (c == '*' || c == '#') {
				int lastIdx = scores.size() - 1;
				// 스타상
				if (c == '*') {
					scores.set(lastIdx, scores.get(lastIdx) * 2);
					if (lastIdx > 0) {
						scores.set(lastIdx - 1, scores.get(lastIdx - 1) * 2);
					}
				}
				// 아차상
				else {
					scores.set(lastIdx, scores.get(lastIdx) * -1);
				}
			}
		}

		// 점수 합산
		int answer = 0;
		for (int score : scores) {
			answer += score;
		}
		return answer;
	}
}
