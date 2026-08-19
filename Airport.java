class Airport{
	
	int airportId;
	String airportName;
	String city;
	String state;
	
	Terminal terminal;
	
	public void printAirportDetails(){
		System.out.println("\nFetching airport details");
		System.out.println("Airtport Id: " + airportId);
		System.out.println("Name of the airport: " + airportName);
		System.out.println("City of the airport: " + city);
		System.out.println("State is: " + state);
		
		terminal.printTerminalDetails();
	}
}