class LockerRunner{

	public static void main(String locker[]){

		Locker l = new Locker("Office Locker", "Steel", "Grey", "Large", "Godrej", "Office", "Key", "100kg", "40kg", 12000);
		l.getLockerDetails();

		Locker l1 = new Locker("Home Locker", "Steel", "Black", "Medium", "Ozone", "Home", "Digital", "50kg", "25kg", 8000);
		l1.getLockerDetails();

		Locker l2 = new Locker("School Locker", "Metal", "Blue", "Small", "Nilkamal", "School", "Key", "20kg", "10kg", 4000);
		l2.getLockerDetails();

	}
}