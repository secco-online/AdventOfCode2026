package si.secco.advent2026;

import java.nio.file.Files;
import java.nio.file.Paths;

public class Advent04 {
	private static final String filenamePath = "files/file04.txt";

	public static void main(String[] args) throws Exception {

		String fileContents = readFileAsString(filenamePath);

		System.out.println("ANSWER1: " + part1(fileContents));
		// 8048
		System.out.println("ANSWER2: " + part2(fileContents));
		//1846

	}

	public static int minInstructions(String barcode) {

		for (int instructionLength = 1; instructionLength <= barcode.length(); instructionLength++) {

			char[] pattern = new char[instructionLength];
			boolean valid = true;

			for (int i = 0; i < barcode.length(); i++) {

				char c = barcode.charAt(i);

				if (c == '?') {
					continue;
				}

				int pos = i % instructionLength;

				if (pattern[pos] == 0) {
					pattern[pos] = c;
				} else if (pattern[pos] != c) {
					valid = false;
					break;
				}
			}

			if (valid) {
				return instructionLength;
			}
		}

		throw new RuntimeException("No Pattern Found");
	}

	private static long part1(String fileContents) {

		long sum = 0;
		for (String barcode : fileContents.split("\\r?\\n")) {
			int result = minInstructions(barcode);
			sum += result;
			//System.out.println(barcode + " -> " + result);
		}
		return sum;
	}

	private static long part2(String fileContents) {
		String oneLongBarcode = fileContents.replaceAll("\\r?\\n", "");
		return minInstructions(oneLongBarcode);
	}

	public static String readFileAsString(String fileName) throws Exception {
		String data = "";
		data = new String(Files.readAllBytes(Paths.get(fileName)));
		System.out.println("Filesize: " + data.length());
		return data;
	}
}
