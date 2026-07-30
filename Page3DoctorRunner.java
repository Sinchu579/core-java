class Page3DoctorRunner{
	
	public static void main(String hospital[]){
		
		//page 3
		//doctor-1
		Doctor doctor1 = new Doctor();
		doctor1.doctorId = 25;
		doctor1.doctorName = "Jayant Arora";
		doctor1.designation = "Principal Director & Unit Head Orthopaedics";
		String doctor1Specializations[] = {"Orthopaedics", "Sports Medicine", "Orthopaedics and Spine Surgery", "Orthopaedic Oncology", "Robotic and Computer navigated Joint reconstruction"};
		doctor1.specializations = doctor1Specializations;
		doctor1.experience = "26 Years";
		doctor1.fees = 2500;
		
		System.out.println("Page-3 Doctors details are:\n");
		
		System.out.println("Doctor ID is " + doctor1.doctorId);
		System.out.println("Doctor name is " + doctor1.doctorName);
		System.out.println("Designation is " + doctor1.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor1.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor1.experience);
		System.out.println("Fees for treatment is " + doctor1.fees);
		
		//doctor-2
		Doctor doctor2 = new Doctor();
		doctor2.doctorId = 26;
		doctor2.doctorName = "Kameshwar Prasad";
		doctor2.designation = "Principal Director Neurology";
		String doctor2Specializations[] = {"Neurology"};
		doctor2.specializations = doctor2Specializations;
		doctor2.experience = "40 Years";
		doctor2.fees = 1800;
		
		System.out.println("\nDoctor ID is " + doctor2.doctorId);
		System.out.println("Doctor name is " + doctor2.doctorName);
		System.out.println("Designation is " + doctor2.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor2.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor2.experience);
		System.out.println("Fees for treatment is " + doctor2.fees);
		
		//doctor-3
		Doctor doctor3 = new Doctor();
		doctor3.doctorId = 27;
		doctor3.doctorName = "Krishan Chugh";
		doctor3.designation = "Principal Director & HOD-pediatrics";
		String doctor3Specializations[] = {"Pediatrics"};
		doctor3.specializations = doctor3Specializations;
		doctor3.experience = "32 Years";
		doctor3.fees = 2000;
		
		System.out.println("\nDoctor ID is " + doctor3.doctorId);
		System.out.println("Doctor name is " + doctor3.doctorName);
		System.out.println("Designation is " + doctor3.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor3.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor3.experience);
		System.out.println("Fees for treatment is " + doctor3.fees);
		
		//doctor-4
		Doctor doctor4 = new Doctor();
		doctor4.doctorId = 28;
		doctor4.doctorName = "Krishna Subramony Iyer";
		doctor4.designation = "Chairman & Head Paediatric and Congenital Heart Surgery";
		String doctor4Specializations[] = {"Paediatrics", "Paediatric Cardiothoracic and Vascular Surgery(CTVS)", "Paediatric Cardiac Sciences"};
		doctor4.specializations = doctor4Specializations;
		doctor4.experience = "40 Years";
		doctor4.fees = 1500;
		
		System.out.println("\nDoctor ID is " + doctor4.doctorId);
		System.out.println("Doctor name is " + doctor4.doctorName);
		System.out.println("Designation is " + doctor4.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor4.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor4.experience);
		System.out.println("Fees for treatment is " + doctor4.fees);
		
		//doctor-5
		Doctor doctor5 = new Doctor();
		doctor5.doctorId = 29;
		doctor5.doctorName = "Manoj Miglani";
		doctor5.designation = "Principal Director Orthopaedics";
		String doctor5Specializations[] = {"Orthopaedics and Spine Surgery", "Orthopaedics", "Orthopaedics and Joint Replacement"};
		doctor5.specializations = doctor5Specializations;
		doctor5.experience = "20 Years";
		doctor5.fees = 1500;
		
		System.out.println("\nDoctor ID is " + doctor5.doctorId);
		System.out.println("Doctor name is " + doctor5.doctorName);
		System.out.println("Designation is " + doctor5.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor5.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor5.experience);
		System.out.println("Fees for treatment is " + doctor5.fees);
		
		//doctor-6
		Doctor doctor6 = new Doctor();
		doctor6.doctorId = 30;
		doctor6.doctorName = "Manoj Kumar Goel";
		doctor6.designation = "Principal Director";
		String doctor6Specializations[] = {"Pulmonology", "Sleep Medicine", "Pulmonology and Critical care"};
		doctor6.specializations = doctor6Specializations;
		doctor6.experience = "32 Years";
		doctor6.fees = 2000;
		
		System.out.println("\nDoctor ID is " + doctor6.doctorId);
		System.out.println("Doctor name is " + doctor6.doctorName);
		System.out.println("Designation is " + doctor6.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor6.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor6.experience);
		System.out.println("Fees for treatment is " + doctor6.fees);
		
		//doctor-7
		Doctor doctor7 = new Doctor();
		doctor7.doctorId = 31;
		doctor7.doctorName = "Meenakshi Ahuja";
		doctor7.designation = "Principal Director Obstetrics";
		String doctor7Specializations[] = {"Obstetrics and Gynaecology"};
		doctor7.specializations = doctor7Specializations;
		doctor7.experience = "35 Years";
		doctor7.fees = 2000;
		
		System.out.println("\nDoctor ID is " + doctor7.doctorId);
		System.out.println("Doctor name is " + doctor7.doctorName);
		System.out.println("Designation is " + doctor7.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor7.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor7.experience);
		System.out.println("Fees for treatment is " + doctor7.fees);
		
		//doctor-8
		Doctor doctor8 = new Doctor();
		doctor8.doctorId = 32;
		doctor8.doctorName = "Mohan Keshavamurthy";
		doctor8.designation = "Principal Director Urology";
		String doctor8Specializations[] = {"Urology", "Uro-Oncology", "Paediatric Urology"};
		doctor8.specializations = doctor8Specializations;
		doctor8.experience = "37 Years";
		doctor8.fees = 1800;
		
		System.out.println("\nDoctor ID is " + doctor8.doctorId);
		System.out.println("Doctor name is " + doctor8.doctorName);
		System.out.println("Designation is " + doctor8.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor8.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor8.experience);
		System.out.println("Fees for treatment is " + doctor8.fees);
		
		//doctor-9
		Doctor doctor9 = new Doctor();
		doctor9.doctorId = 33;
		doctor9.doctorName = "Mohit Agarwal";
		doctor9.designation = "Principal Director";
		String doctor9Specializations[] = {"Medical Oncology", "Oncology"};
		doctor9.specializations = doctor9Specializations;
		doctor9.experience = "14 Years";
		doctor9.fees = 2000;
		
		System.out.println("\nDoctor ID is " + doctor9.doctorId);
		System.out.println("Doctor name is " + doctor9.doctorName);
		System.out.println("Designation is " + doctor9.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor9.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor9.experience);
		System.out.println("Fees for treatment is " + doctor9.fees);
		
	}
}