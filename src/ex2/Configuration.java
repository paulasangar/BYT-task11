
package ex2;

import java.util.Properties;

public class Configuration {

	public int interval;

	public int duration;

	public int departure;

	public void load(Properties props) throws ConfigurationException {

		interval = parsePositiveInteger(
				props, "interval", "monitor interval", "monitor interval > 0"
		);

		duration = parsePositiveInteger(
				props, "duration", "duration", "duration > 0"
		);

		if (duration % interval != 0) {
			throw new ConfigurationException("duration % interval");
		}

		departure = parsePositiveInteger(
				props, "departure", "departure offset", "departure > 0"
		);

		if (departure % interval != 0) {
			throw new ConfigurationException("departure % interval");
		}
	}

	private String getRequiredProperty(
			Properties props, String propertyName, String errorMessage
	) throws ConfigurationException {

		String value = props.getProperty(propertyName);

		if (value == null) {
			throw new ConfigurationException(errorMessage);
		}

		return value;
	}

	private int parsePositiveInteger(
			Properties props,
			String propertyName,
			String missingMessage,
			String invalidMessage
	) throws ConfigurationException {

		String valueString = getRequiredProperty(
				props, propertyName, missingMessage
		);

		int value;

		try {
			value = Integer.parseInt(valueString);
		} catch (NumberFormatException exception) {
			throw new ConfigurationException(invalidMessage, exception);
		}

		if (value <= 0) {
			throw new ConfigurationException(invalidMessage);
		}

		return value;
	}
}
