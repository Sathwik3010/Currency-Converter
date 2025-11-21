package CurrencyConverterJava;

public class ConversionThread {
	private final CurrencyConverter converter;
	private final double amount;
	private final String from;
	private final String to;
	
	public ConversionThread(CurrencyConverter converter, double amount, String from, String to) {
		super();
		this.converter = converter;
		this.amount = amount;
		this.from = from;
		this.to = to;
	}
	
	public void run() {
		try {
			double result = converter.convert(amount, from, to);
			System.out.println(amount + " " + from + " = " + result + " " + to);
		} catch(InvalidCurrencyException e){
			System.out.println("Error: " + e.getMessage());
		}
	}

	public void start() {
		// TODO Auto-generated method stub
		
	}
}
