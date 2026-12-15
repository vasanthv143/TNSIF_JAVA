//package org.tnsif.cg.c2tc.oops;
//
//public class SuperOnMethodDemo {
//	class  patient{
//		String ID = "P102";
//		String Name = "Gagan";
//		
//		
//	
//	void showBill()
//	{
//		System.out.println("patient ID:" + ID);
//		System.out.println("patient ID:" + Name);
//	}
//}
//class InsuredPatient1 extends patient
//{
//	String insuranceCompany = "Star"
//}
//
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//
//	}
//
//}


package org.tnsif.cg.c2tc.oops;

class Patient {

    String ID = "P102";
    String Name = "Gagan";

    void showBill() {
        System.out.println("Patient ID: " + ID);
        System.out.println("Patient Name: " + Name);
    }
}

class InsuredPatient extends Patient {

    String insuranceCompany = "Star";

    @Override
    void showBill() {

        super.showBill();

        System.out.println("Insurance Company: " + insuranceCompany);
    }
}

public class SuperOnMethodDemo {

    public static void main(String[] args) {

        InsuredPatient obj = new InsuredPatient();

        obj.showBill();
    }
}
