package CurrencyConverterJava;

@SuppressWarnings("serial")
public class InvalidCurrencyException extends Exception{

	public InvalidCurrencyException(String message) {
		super(message);
	}
}
