package co.m16mb.secco.advent2026;

import java.nio.file.Files;
import java.nio.file.Paths;

public class Advent02 {

	private static final String filenamePath = "files/file02.txt";

	public static void main(String[] args) throws Exception {

		// reading the input file
		String fileContents = readFileAsString(filenamePath);

		System.out.println("ANSWER1: " + part1(fileContents));
		// 3958
		System.out.println("ANSWER2: " + part2(fileContents));
		// 6511

	}

	private static long part1(String fileContents) {

		String[] stepArray = fileContents.split("");

		String currentPosition = "r";
		long positionReached = 0;

		for (String nextPosition : stepArray) {
			positionReached += getJumpLength(currentPosition, nextPosition);
			currentPosition = nextPosition;
		}

		return positionReached;

	}

	private static int getJumpLength(String from, String to) {
		int jumpFrom = getOffset(from);
		int jumpTo = getOffset(to);

		int jumpLength = jumpTo - jumpFrom;

		if (jumpLength <= 0)
			jumpLength += 6;

		return jumpLength;
	}

	private static long part2(String fileContents) {

		String currentPosition = "r";
		int positionReached = 0;
		
		while (fileContents.length() > 0) {
			
			// identify the next best step and its length
			String nextStep = getTheNextBestJump(currentPosition, fileContents);
			int jumpLength = getJumpLength(currentPosition, nextStep);
			//System.out.println("Current: " + currentPosition + " next best: " + nextStep + " jumpLength " + jumpLength);

			// calculate the number of occurrences of the current step
			long initialSize = fileContents.length();
			fileContents = fileContents.replaceAll(currentPosition, "");
			long newSize = fileContents.length();
			
			// calculate the new position 
			positionReached += ((initialSize - newSize - 1) * 6);
			positionReached += jumpLength;
			
			// save the new current step
			currentPosition = nextStep;
		}
		return positionReached;

	}
	
	private static String getTheNextBestJump(String s, String fileContents) {
		String positions = "roygbv";
		String startPart = positions.substring(0, positions.indexOf(s)+1);
		String endPart = positions.substring(positions.indexOf(s) + 1);
		positions = endPart + startPart;
		
		String[] nextSteps = positions.split("");

		for (int i = nextSteps.length - 1; i >= 0; i--) {
			String nextBestStep = nextSteps[i];

			if (fileContents.contains(nextBestStep)) {
				return nextBestStep;
			}

		}
		throw new RuntimeException("Next step not found");
	}

	private static int getOffset(String s) {
		String positions = "roygbv";
		return positions.indexOf(s);
	}

	private static String readFileAsString(String fileName) throws Exception {
		String data = new String(Files.readAllBytes(Paths.get(fileName)));
		System.out.println("Filesize: " + data.length());
		return data;
	}
}
