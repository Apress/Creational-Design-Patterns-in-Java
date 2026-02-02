package singleton.demo1.client;

import singleton.demo1.qa2q2.Captain; // Used in Q2.2

class SPDemo1Q2_2Client {
	
	public static void main(String[] args) {
		System.out.println("Selecting a captain for your team.");	

		Captain captain = Captain.getCaptainInstance();
		
		Captain.CaptainDerived derived1 = captain.new CaptainDerived();
		Captain.CaptainDerived derived2 = captain.new CaptainDerived();
		
//		Captain.CaptainDerived derived1 = Captain.getCaptainInstance().new CaptainDerived();
//		Captain.CaptainDerived derived2 = Captain.getCaptainInstance().new CaptainDerived();

	}
}