
package ex4;

import java.io.IOException;
import java.io.Writer;

public class Person {

	public String last;
	public String first;
	public String middle;

	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}

	public void writeFirstMiddleLast(Writer out) throws IOException {
		out.write(first);
		out.write(" ");

		if (middle != null) {
			out.write(middle);
			out.write(" ");
		}

		out.write(last);
	}

	public String formatLastFirst() {
		String result = last + ", " + first;

		if (middle != null) {
			result += " " + middle;
		}

		return result;
	}
}
