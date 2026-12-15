
package ex1;

public class Matcher {

	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {

		clipValues(actual, clipLimit);

		if (!haveSameLength(expected, actual)) {
			return false;
		}

		return areValuesWithinDelta(expected, actual, delta);
	}

	private void clipValues(int[] actual, int clipLimit) {
		for (int i = 0; i < actual.length; i++) {
			if (actual[i] > clipLimit) {
				actual[i] = clipLimit;
			}
		}
	}

	private boolean haveSameLength(int[] expected, int[] actual) {
		return expected.length == actual.length;
	}

	private boolean areValuesWithinDelta(int[] expected, int[] actual, int delta) {
		for (int i = 0; i < actual.length; i++) {
			if (Math.abs((long) expected[i] - actual[i]) > delta) {
				return false;
			}
		}

		return true;
	}
}
