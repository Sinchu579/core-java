class Page11DoctorRunner{
	
	public static void main(String hospital[]){
		
		//page 11
		//doctor-1
		Doctor doctor1 = new Doctor();
		doctor1.doctorId = 118;
		doctor1.doctorName = "Ajay Marwaha";
		doctor1.designation = "Director Nephrology";
		String doctor1Specializations[] = {"Nephrology", "Organ Transplant", "Kidney Transplant"};
		doctor1.specializations = doctor1Specializations;
		doctor1.experience = "29 Years";
		doctor1.fees = 700;
		
		System.out.println("Page-11 Doctors details are:\n");
		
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
		doctor2.doctorId = 119;
		doctor2.doctorName = "Amal Roy Chaudhoory";
		doctor2.designation = "Director Radiation Oncology";
		String doctor2Specializations[] = {"Oncology", "Radiation Oncology"};
		doctor2.specializations = doctor2Specializations;
		doctor2.experience = "23 Years";
		doctor2.fees = 1500;
		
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
		doctor3.doctorId = 120;
		doctor3.doctorName = "Aman Dua";
		doctor3.designation = "Director Orthopaedics";
		String doctor3Specializations[] = {"Orthopaedics and Joint Replacement", "Orthopaedics and Spine Surgery", "Sports Medicine", "Orthopaedic Oncology", "Robotic and Computer navigated Joint reconstruction"};
		doctor3.specializations = doctor3Specializations;
		doctor3.experience = "23 Years";
		doctor3.fees = 1500;
		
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
		doctor4.doctorId = 121;
		doctor4.doctorName = "Amit Chaudhry";
		doctor4.designation = "Director Orthopaedics";
		String doctor4Specializations[] = {"Orthopaedics", "Robotic and Computer navigated Joint reconstruction", "Sports Medicine", "Orthopaedic Oncology"};
		doctor4.specializations = doctor4Specializations;
		doctor4.experience = "14 Years";
		doctor4.fees = 1800;
		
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
		doctor5.doctorId = 122;
		doctor5.doctorName = "Amit Gupta";
		doctor5.designation = "Director Paediatrics";
		String doctor5Specializations[] = {"Paediatrics", "Neonatology"};
		doctor5.specializations = doctor5Specializations;
		doctor5.experience = "28 Years";
		doctor5.fees = 650;
		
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
		doctor6.doctorId = 123;
		doctor6.doctorName = "Amit Haldar";
		doctor6.designation = "Director Neurology";
		String doctor6Specializations[] = {"Neurology"};
		doctor6.specializations = doctor6Specializations;
		doctor6.experience = "28 Years";
		doctor6.fees = 1500;
		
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
		doctor7.doctorId = 124;
		doctor7.doctorName = "Amit Kulkarni";
		doctor7.designation = "Director Neurology";
		String doctor7Specializations[] = {"Neurology"};
		doctor7.specializations = doctor7Specializations;
		doctor7.experience = "20 Years";
		doctor7.fees = 1200;
		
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
		doctor8.doctorId = 125;
		doctor8.doctorName = "Amit Prakash";
		doctor8.designation = "Director";
		String doctor8Specializations[] = {"Support Specialties", "Anaesthesia"};
		doctor8.specializations = doctor8Specializations;
		doctor8.experience = "21 Years";
		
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
		doctor9.doctorId = 126;
		doctor9.doctorName = "Amit Kumar Singhal";
		doctor9.designation = "Director Cardiology";
		String doctor9Specializations[] = {"Cardiac Sciences", "Interventional Cardiology"};
		doctor9.specializations = doctor9Specializations;
		doctor9.experience = "13 Years";
		doctor9.fees = 900;
		
		System.out.println("\nDoctor ID is " + doctor9.doctorId);
		System.out.println("Doctor name is " + doctor9.doctorName);
		System.out.println("Designation is " + doctor9.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor9.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor9.experience);
		System.out.println("Fees for treatment is " + doctor9.fees);
		
		//doctor-10
		Doctor doctor10 = new Doctor();
		doctor10.doctorId = 127;
		doctor10.doctorName = "Anand Sinha";
		doctor10.designation = "Director Paediatrics";
		String doctor10Specializations[] = {"Paediatrics", "Paediatric Surgery"};
		doctor10.specializations = doctor10Specializations;
		doctor10.experience = "17 Years";
		doctor10.fees = 1200;
		
		System.out.println("\nDoctor ID is " + doctor10.doctorId);
		System.out.println("Doctor name is " + doctor10.doctorName);
		System.out.println("Designation is " + doctor10.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor10.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor10.experience);
		System.out.println("Fees for treatment is " + doctor10.fees);
		
		//doctor-11
		Doctor doctor11 = new Doctor();
		doctor11.doctorId = 128;
		doctor11.doctorName = "Anil Kumar Anand";
		doctor11.designation = "Director";
		String doctor11Specializations[] = {"Oncology", "Radiation Oncology"};
		doctor11.specializations = doctor11Specializations;
		doctor11.experience = "31 Years";
		doctor11.fees = 2000;
		
		System.out.println("\nDoctor ID is " + doctor11.doctorId);
		System.out.println("Doctor name is " + doctor11.doctorName);
		System.out.println("Designation is " + doctor11.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor11.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor11.experience);
		System.out.println("Fees for treatment is " + doctor11.fees);
		
		//doctor-12
		Doctor doctor12 = new Doctor();
		doctor12.doctorId = 129;
		doctor12.doctorName = "Anita Malik";
		doctor12.designation = "Director";
		String doctor12Specializations[] = {"Oncology", "Radiation Oncology"};
		doctor12.specializations = doctor12Specializations;
		doctor12.experience = "15 Years";
		doctor12.fees = 1200;
		
		System.out.println("\nDoctor ID is " + doctor12.doctorId);
		System.out.println("Doctor name is " + doctor12.doctorName);
		System.out.println("Designation is " + doctor12.designation);
		System.out.println("The doctor is Specialized in: ");
		for(String specialized: doctor12.specializations){
			System.out.println(specialized);
		}
		System.out.println("Years of experience is " + doctor12.experience);
		System.out.println("Fees for treatment is " + doctor12.fees);
	}
}