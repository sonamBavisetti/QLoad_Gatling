package com.qa.gatling.utils;

import io.netty.util.internal.ThreadLocalRandom;

public class RandomUtils {

	/*
	 * Returns a random integer of specified range. Params - min is inclusive, max
	 * is exclusive of limit
	 */

	public static int getRandomNumber(int min, int max) {
		return ThreadLocalRandom.current().nextInt(min, max);
	}

	/*
	 * Returns a random integer within the upper limit starting from zero. Params -
	 * max is exclusive of limit
	 */
	public static int getRandomNumber(int max) {
		return ThreadLocalRandom.current().nextInt(max);
	}

	/*
	 * Returns a random long number of specified range. Params - min is inclusive,
	 * max is exclusive of limit
	 */

	public static long getRandomNumber(long min, long max) {
		return ThreadLocalRandom.current().nextLong(min, max);
	}

	/*
	 * Returns a random long number within the upper limit starting from zero.
	 * Params - max is exclusive of limit
	 */
	public static long getRandomNumber(long max) {
		return ThreadLocalRandom.current().nextLong(max);
	}

	/*
	 * Returns a mobile number after mentioning the start digit and total number of
	 * digits
	 */
	public static String getRandomMobileNumbers(String startDigits, int noOfDigits) {
		int max = (int) Math.pow(10, (noOfDigits - startDigits.length() +1)) - 1;
		int min = startDigits.length();
		return startDigits + ThreadLocalRandom.current().nextInt(min, max);
	}

	/*
	 * Returns a email address of specified domain
	 */
	

}
