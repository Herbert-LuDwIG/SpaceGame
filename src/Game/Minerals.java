package Game;

import javax.swing.JOptionPane;

public class Minerals {
	// ========== Attributes ========== // 
	String mineralName;
	
	
	
	// ================= Minerals constructor ================= //
	Minerals(String name){
		mineralName = name;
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
		
		int x = SpaceShip.Chalcopyrite;    if (x > 0)  { cu += 2 * x; message += "Chalcopyrite ==> copper " + (2 * x) + " kg\n"; SpaceShip.Chalcopyrite = 0; }
		int x2= SpaceShip.Chamosite;       if (x2 > 0) { fe += 2 * x2; al += 2 * x2; message += "Chamosite ==> iron " + (2 * x2) + " kg | aluminium " + (2 * x2) + " kg\n"; SpaceShip.Chamosite = 0; }
		int x3 = SpaceShip.Esperite;       if (x3 > 0) { fe += x3; ti += x3; message += "Esperite ==> iron " + x3 + " kg | titanium " + x3 + " kg\n"; SpaceShip.Esperite = 0; }
		int x4 = SpaceShip.Hydroxyapatite; if (x4 > 0) { ti += 2 * x4; al += x4; message += "Hydroxyapatite ==> titanium " + (2 * x4) + " kg | aluminium " + x4 + " kg\n"; SpaceShip.Hydroxyapatite = 0; }
		int x5 = SpaceShip.Langbeinite;    if (x5 > 0) { ti += x5; cu += x5; fe += x5; al += x5; u += x5; message += "Langbeinite ==> titanium " + x5 + " kg | copper " + x5 + " kg | iron " + x5 + " kg | aluminium " + x5 + " kg | uranium " + x5 + " kg\n"; SpaceShip.Langbeinite = 0; }
		int x6 = SpaceShip.Stannite;       if (x6 > 0) { u += 3 * x6; message += "Stannite ==> uranium " + (3 * x6) + " kg\n"; SpaceShip.Stannite = 0; }
				
		if(message.length() > 0) {
			JOptionPane.showMessageDialog(null, message, "Deconstruction", JOptionPane.INFORMATION_MESSAGE);
		} else {
			JOptionPane.showMessageDialog(null, "You have nothing to deconstruct!");
		}
		
		SpaceShip.Fe += fe;
		SpaceShip.Cu += cu;
		SpaceShip.Al += al;
		SpaceShip.Ti += ti;
		SpaceShip.U  +=  u;
		
		// Checks if it is enough storage
		boolean notEnough = false;
		if((SpaceShip.Fe += fe) > SpaceShip.StorageCap) {
			SpaceShip.Fe = SpaceShip.StorageCap;
			notEnough = true;
		}
		if((SpaceShip.Cu += cu) > SpaceShip.StorageCap) {
			SpaceShip.Cu = SpaceShip.StorageCap;
			notEnough = true;
		}
		if((SpaceShip.Al += al) > SpaceShip.StorageCap) {
			SpaceShip.Al = SpaceShip.StorageCap;
			notEnough = true;
		}
		if((SpaceShip.Ti += ti) > SpaceShip.StorageCap) {
			SpaceShip.Ti = SpaceShip.StorageCap;
			notEnough = true;
		}
		if((SpaceShip.U += u) > SpaceShip.StorageCap) {
			SpaceShip.U = SpaceShip.StorageCap;
			notEnough = true;
		}
		
		if(notEnough) {
			JOptionPane.showMessageDialog(null, "Some of your materials were thrown out due to loss of storage place", "Oh no!", JOptionPane.WARNING_MESSAGE);
		}
		
	}// deconstruct
		
	
	// ========== sellMinerals ========== //
	public static void sellMinerals() {
		int profit, profitOverall = 0;
		String str = "";
		
		int x = 2;   if (SpaceShip.Fe > 0) {str += "Iron: " + (x * SpaceShip.Fe) + " credits\n";profit = x * SpaceShip.Fe; profitOverall += profit; SpaceShip.Fe = 0;}
		int x2 = 3;  if (SpaceShip.Cu > 0) {str += "Copper: " + (x2 * SpaceShip.Cu) + " credits\n";profit = x2 * SpaceShip.Cu; profitOverall += profit; SpaceShip.Cu = 0;}
		int x3 = 5;  if (SpaceShip.Al > 0) {str += "Aluminium: " + (x3 * SpaceShip.Al) + " credits\n";profit = x3 * SpaceShip.Al; profitOverall += profit; SpaceShip.Al = 0;}
		int x4 = 7;  if (SpaceShip.Ti > 0) {str += "Titanium: " + (x4 * SpaceShip.Ti) + " credits\n";profit = x4 * SpaceShip.Ti; profitOverall += profit; SpaceShip.Ti = 0;}
		int x5 = 10; if (SpaceShip.U > 0)  {str += "Uranium: " + (x5 * SpaceShip.U) + " credits\n";profit = x5 * SpaceShip.U; profitOverall += profit; SpaceShip.U = 0;}
		
		if(str.length() > 0) {
		  JOptionPane.showMessageDialog(null, str + "\nTotal sale: " + profitOverall + " credits");
		} else {
			JOptionPane.showMessageDialog(null, "You have nothing to sell!");
		}
		
		SpaceMap.credits += profitOverall;
	}// sellMinerals
	
}// class