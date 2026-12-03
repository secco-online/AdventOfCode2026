package co.m16mb.secco.advent2026;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;

public class Advent03 {
	private static final String filenamePath = "files/file03.txt";

	public static void main(String[] args) throws Exception {

		// reading the input file
		String fileContents = readFileAsString(filenamePath);

		HashMap<Point, String> map = new HashMap<>();

		int maxX = 0;

		int y = 0;
		for (String line : fileContents.split("\\r?\\n")) {

			int x = 0;
			for (String s : line.split("")) {

				map.put(new Point(x, y), s);
				x++;
			}
			maxX = x;
			y++;
		}

		System.out.println("ANSWER1: " + part1(map, maxX, y));
		// 336
		System.out.println("ANSWER2: " + part2(map, maxX, y));
		// 1548

	}

	private static long part1(HashMap<Point, String> map, int maxX, int maxY) {
		long sum = 0;
		for (int y = 0; y < maxY; y++) {
			for (int x = 0; x < maxX; x++) {
				Point topLeft = new Point(x, y);
				if ("#".equals(map.get(topLeft))) {
					// We have the top left corner, looking for all the squares towards right and
					// down

					for (int i = x + 1; i < maxX; i++) {
						int offsetBetweenTopCorners = i - x;

						Point topRight = new Point(i, y);

						if ("#".equals(map.get(topRight))) {
							// fount a top right corner

							// creating bottom corners using the offset
							Point bottomLeft = new Point(x, y + offsetBetweenTopCorners);
							Point bottomRight = new Point(i, y + offsetBetweenTopCorners);

							if ("#".equals(map.get(bottomLeft)) && "#".equals(map.get(bottomRight))) {
								sum++;
							}
						}

					}
				}
			}
		}
		return sum;

	}

	private static long part2(HashMap<Point, String> map, int maxX, int maxY) {
		long sum = 0;
		for (int y = 0; y < maxY; y++) {
			for (int x = 0; x < maxX; x++) {
				Point topLeft = new Point(x, y);
				if ("#".equals(map.get(topLeft))) {
					// System.out.println("Top Left: " + topLeft);
					// We have the top left corner, looking for all the squares towards right and
					// down

					for (int i = x + 1; i < maxX; i++) {
						for (int j = y; j < maxY; j++) {
							int offsetBetweenTopCornersX = i - x;
							int offsetBetweenTopCornersY = j - y;

							Point topRight = new Point(i, j);

							if ("#".equals(map.get(topRight))) {
								// found a possible top right corner
								// System.out.println("Top Right " + topRight + " offsetX " +
								// offsetBetweenTopCornersX + " offsetY " + offsetBetweenTopCornersY );

								// creating bottom corners using the positions
								Point bottomLeft = new Point(topLeft.x - offsetBetweenTopCornersY,
										topLeft.y + offsetBetweenTopCornersX);
								Point bottomRight = new Point(topRight.x - offsetBetweenTopCornersY,
										topRight.y + offsetBetweenTopCornersX);
								// System.out.println("BL " + bottomLeft + " BR " + bottomRight);

								if ("#".equals(map.get(bottomLeft)) && "#".equals(map.get(bottomRight))) {
									// System.out.println("SQUARE TL: " + topLeft + " TR: " + topRight + " BL: "
									//		+ bottomLeft + " BR: " + bottomRight);

									sum++;
								}
							}
						}
					}
				}
			}
		}
		return sum;

	}

	private static final record Point(int x, int y) {

	}

	public static String readFileAsString(String fileName) throws Exception {
		String data = "";
		data = new String(Files.readAllBytes(Paths.get(fileName)));
		System.out.println("Filesize: " + data.length());
		return data;
	}
}
