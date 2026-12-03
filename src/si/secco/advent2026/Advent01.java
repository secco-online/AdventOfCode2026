package co.m16mb.secco.advent2026;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Advent01 {

	private static final String filenamePath = "files/file01.txt";

	public static void main(String[] args) throws Exception {

		// reading the input file
		String fileContents = readFileAsString(filenamePath);

		List<Long> inputList = new ArrayList<>();

		for (String line : fileContents.split("\\r?\\n")) {
			inputList.add(Long.parseLong(line));
		}

		Map<Long, Long> valueCountMap = inputList.stream()
				.collect(Collectors.groupingBy(value -> value, Collectors.counting()));

		System.out.println("ANSWER1: " + part1(valueCountMap));
		// 136963232
		System.out.println("ANSWER2: " + part2(valueCountMap));
		// 482478000

	}

	private static long part1(Map<Long, Long> valueCountMap) {

		List<Long> top3List = valueCountMap.entrySet().stream()
				.sorted(Collections.reverseOrder(Map.Entry.comparingByValue())).limit(3).map(Map.Entry::getKey)
				.collect(Collectors.toList());

		System.out.println(top3List);

		long result = 1;
		for (Long oneValue : top3List) {
			result *= oneValue;
		}

		return result;

	}

	private static long part2(Map<Long, Long> valueCountMap) {

		List<Long> bottom3List = valueCountMap.entrySet().stream().sorted(Map.Entry.comparingByValue()).limit(3)
				.map(Map.Entry::getKey).collect(Collectors.toList());

		System.out.println(bottom3List);

		long result = 1;
		for (Long oneValue : bottom3List) {
			result *= oneValue;
		}

		return result;

	}

	private static String readFileAsString(String fileName) throws Exception {
		String data = new String(Files.readAllBytes(Paths.get(fileName)));
		System.out.println("Filesize: " + data.length());
		return data;
	}
}
