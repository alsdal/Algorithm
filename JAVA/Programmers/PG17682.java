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
		int score = 0;

		for (int i = 0; i < dartResult.length(); i++) {
			char cur = dartResult.charAt(i);

			// 점수
			if (Character.isDigit(cur)) {
				// 10 예외처리
				if (cur == '1' && i < dartResult.length() - 1 && dartResult.charAt(i + 1) == '0') {
					score = 10;
					i++;
				}
				// 점수 저장
				else {
					score = cur - '0';
				}
			}

			// 보너스
			else if (cur == 'S' || cur == 'D' || cur == 'T') {
				if (cur == 'S') {
					score = (int) Math.pow(score, 1);
				} else if (cur == 'D') {
					score = (int) Math.pow(score, 2);
				} else if (cur == 'T') {
					score = (int) Math.pow(score, 3);
				}
				scores.add(score);
			}

			// 옵션
			if (cur == '*' || cur == '#') {
				int lastIdx = scores.size() - 1;
				if (cur == '*') {
					// 현재 점수 계산
					scores.set(lastIdx, scores.get(lastIdx) * 2);
					// 직전 점수 계산
					if (lastIdx > 0) {
						scores.set(lastIdx - 1, scores.get(lastIdx - 1) * 2);
					}
				} else if (cur == '#') {
					scores.set(lastIdx, scores.get(lastIdx) * -1);
				}
			}
		}

		// 점수 합계 계산
		int answer = 0;
		for (int i : scores) {
			answer += i;
		}
		return answer;
	}
}
