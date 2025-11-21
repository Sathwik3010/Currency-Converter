package CurrencyConverterJava;

import java.util.HashMap;
import java.util.Map;

public class ConverterService implements CurrencyConverter{
	private final Map<String, Double> exchangeRates = new HashMap<>();

	public ConverterService() {
		exchangeRates.put("INR", 1.0);
		exchangeRates.put("USD", 83.0);
		exchangeRates.put("EUR", 90.0);
		exchangeRates.put("GBP", 105.0);
	}
	
	
	@Override
	public double convert(double amount, String fromCurrency, String toCurrency) throws InvalidCurrencyException {
		// TODO Auto-generated method stub
		if(!exchangeRates.containsKey(fromCurrency) || !exchangeRates.containsKey(toCurrency)) {
			throw new InvalidCurrencyException("Unsupported currency provided");
		}
		
		double fromRate = exchangeRates.get(fromCurrency);
		double toRate = exchangeRates.get(toCurrency);
		return (amount * fromRate)/ toRate;
	}
	
	
}
