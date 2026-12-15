
package ex5;

public class CsvWriter {

	public void write(String[][] lines) {
		for (String[] line : lines) {
			System.out.println(formatLine(line));
		}
	}

	private String formatLine(String[] fields) {
		StringBuilder result = new StringBuilder();

		for (int i = 0; i < fields.length; i++) {
			if (i > 0) {
				result.append(",");
			}

			result.append(formatField(fields[i]));
		}

		return result.toString();
	}

	private String formatField(String field) {
		if (field.indexOf(',') != -1 || field.indexOf('"') != -1) {
			return formatQuotedField(field);
		}

		return field;
	}

	private String formatQuotedField(String field) {
		StringBuilder result = new StringBuilder();

		result.append('"');

		for (int i = 0; i < field.length(); i++) {
			char c = field.charAt(i);

			if (c == '"') {
				result.append("\"\"");
			} else {
				result.append(c);
			}
		}

		result.append('"');

		return result.toString();
	}
}
