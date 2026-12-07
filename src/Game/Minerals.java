package Game;

import javax.swing.JOptionPane;

public class Minerals {
	// ========== Attributes ========== // 
	String mineralName;
	//double mineralKg;
	
	
	
	// ================= Minerals constructor ================= //
	Minerals(String name, double kg){
		mineralName = name;
		//mineralKg = kg;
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
	public static void deconstruct() {
		String message = "";
		int cu = 0, fe = 0, u = 0, al = 0, ti = 0;
		cu += 2 * SpaceShip.Chalcopyrite; SpaceShip.Chalcopyrite = 0;
		fe += 2 * SpaceShip.Chamosite; al += 2 * SpaceShip.Chamosite; SpaceShip.Chamosite = 0;
		fe += 1 * SpaceShip.Esperite; ti += 1 * SpaceShip.Esperite;	SpaceShip.Esperite = 0;	
		ti += 2 * SpaceShip.Hydroxyapatite; al += 1 * SpaceShip.Hydroxyapatite; SpaceShip.Hydroxyapatite = 0;
		ti += 1 * SpaceShip.Langbeinite; cu += 1 * SpaceShip.Langbeinite; fe += 1 * SpaceShip.Langbeinite; al += 1 * SpaceShip.Langbeinite; u += 1 * SpaceShip.Langbeinite; SpaceShip.Langbeinite = 0;
		u  += 3 * SpaceShip.Stannite; SpaceShip.Stannite = 0;
		
		message += "Chalcopyrite ==> copper " + cu + " kg\n";
		message += "Chamosite ==> iron" + fe + " kg | aluminium " + al + " kg\n";
		message += "Esperite ==> titanium " + ti + " kg\n";
		message += "Hydroxyapatite ==> aluminium " + al + " kg\n";
		message += "Langbeinite ==> copper " + cu + " kg | iron " + fe + " kg | aluminium " + al + " kg | uranium " + u + " kg\n";
		message += "Stannite ==> uranium " + u + " kg\n";
		JOptionPane.showMessageDialog(null, message, "Deconstruction", JOptionPane.INFORMATION_MESSAGE);
		
		SpaceShip.Fe += fe;
		SpaceShip.Cu += cu;
		SpaceShip.Al += al;
		SpaceShip.Ti += ti;
		SpaceShip.U  +=  u;
		
		// Checks if it is enough storage
		if((SpaceShip.Fe += fe) > SpaceShip.StorageCap) {
			SpaceShip.Fe = SpaceShip.StorageCap;
		}
		if((SpaceShip.Cu += cu) > SpaceShip.StorageCap) {
			SpaceShip.Cu = SpaceShip.StorageCap;
		}
		if((SpaceShip.Al += al) > SpaceShip.StorageCap) {
			SpaceShip.Al = SpaceShip.StorageCap;
		}
		if((SpaceShip.Ti += ti) > SpaceShip.StorageCap) {
			SpaceShip.Ti = SpaceShip.StorageCap;
		}
		if((SpaceShip.U += u) > SpaceShip.StorageCap) {
			SpaceShip.U = SpaceShip.StorageCap;
		}
		
	}// deconstruct
		
}// class