package Game;

public class Minerals {
	// ========== Attributes ========== // 
	String mineralName;
	double mineralKg;
	
	
	
	// ================= Minerals constructor ================= //
	Minerals(String name, double kg){
		mineralName = name;
		mineralKg = kg;
	}// Minerals constructor
	
	
	
	// ========== showArray ========== //
	public static String showArray(Object[] resources) {
	    String smth = "";

	    for (Object obj : resources) {
	        Minerals min = (Minerals) obj;
	        smth += min.mineralName + "; ";
	    }
	    return smth;
	}// showArray
	
	
	
	// ========== deconstruct ========== //
	public static void deconstruct(String name) {
		switch(name) {
		
		}
	}// deconstruct
		
}// class