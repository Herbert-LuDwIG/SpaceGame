package Game;

import java.awt.Font;
import java.util.ArrayList;

import javax.swing.JOptionPane;
import javax.swing.JTextArea;

public class SpaceShip {
	
	// ========== Attributes ========== //
	public static boolean hasDrill = false, Autopilot = true;
	public static int engineCoef = 0, scanLVL = 0, storageCoef = 50, haulDefCoef = 0;
	public static int Fe = 0, Cu = 0, U = 0, Al = 0, Ti = 0, Chalcopyrite = 0, Chamosite = 0, Esperite = 0, Hydroxyapatite = 0, Langbeinite = 0, Stannite = 0;
	public static int StorageCap = 50;
	public static int Passangers = 0;
	public static double shipStorageHP = 100, shipEngineHP = 100, shipThrustersHP = 100;
	public static ArrayList<Integer> mineralsInventory = new ArrayList<>();
	public static int Astrelon = 0;
	public static int Vellaris = 0;
	public static int Noctarium = 0;
	//public static double shipHP = (shipStorageHP + shipEngineHP + shipThrustersHP) / 3;
	
	
	
	
	// ========== InventoryCheck ========== // Shows player's inventory
	public static void InventoryCheck() {
		JOptionPane.showMessageDialog(null, "Iron ore: " + Fe + "/" + StorageCap + " kg\n" + 
											"Copper ore: " + Cu + "/" + StorageCap + " kg\n" + 
											"Uranuim ore: " + U + "/" + StorageCap + " kg\n"  +
											"Aluminium ore: " + Al + "/" + StorageCap + " kg\n" + 
											"Titanium ore: " + Ti + "/" + StorageCap + " kg\n" +
											"-----------------------------------------\n" + 
											"Chalcopyrite: " + Chalcopyrite + "/" + StorageCap + " kg\n" +
											"Chamosite: " + Chamosite + "/" + StorageCap + " kg\n" +
											"Esperite: " + Esperite + "/" + StorageCap + " kg\n" +
											"Hydroxyapatite: " + Hydroxyapatite + "/" + StorageCap + " kg\n" +
											"Langbeinite: " + Langbeinite + "/" + StorageCap + " kg\n" +
											"Stannite: " + Stannite + "/" + StorageCap + " kg\n", "Storage", JOptionPane.INFORMATION_MESSAGE);
	
	mineralsInventory.clear();
	
	mineralsInventory.add(Chalcopyrite);
	mineralsInventory.add(Chamosite);
	mineralsInventory.add(Esperite);
	mineralsInventory.add(Hydroxyapatite);
	mineralsInventory.add(Langbeinite);
	mineralsInventory.add(Stannite);										
	}// InventoryCheck
	
	
	
	
	
	
	
	// ========== UpgradesCheck ========== // Shows player's upgrades
	public static void UpgradesCheck() {
	String strEng = "", strScn = "", strStg = "", stg = "", strHal = "", eng = "", haul = "", fcap = "", fcap2 = "";
	switch(engineCoef) {
	case 0: strEng = "N/A"; eng = " 0"; break;
	case 1: strEng = "Mk1"; eng = "40"; break;
	case 2: strEng = "Mk2"; eng = "80"; break;
	}// switch "engineCoef"
	
	switch(scanLVL) {
	case 0: strScn = "N/A"; break;
	case 1: strScn = "Mk1"; break;
	case 2: strScn = "Mk2"; break;
	}// switch "scanLVL"
	
	switch(storageCoef) {
	case 50: strStg = "N/A"; stg = " 50"; break;
	case 100: strStg = "Mk1"; stg = "100"; break;
	case 200: strStg = "Mk2"; stg = "200"; break;
	}// switch "storageCoef"
	
	switch(haulDefCoef) {
	case 0: strHal = "N/A";  haul = " 0";break;
	case 15: strHal = "Mk1"; haul = "15"; break;
	case 30: strHal = "Mk2"; haul = "30"; break;
	}// switch "haulDefCoef"
	
	switch(SpaceMap.fCap) {
	case 500: fcap = "N/A";  fcap2 = " 500";break;
	case 1000: fcap = "Mk1"; fcap2 = "1000"; break;
	}// switch "haulDefCoef"
		
	 String str = "==================================\n"
				 +"||          ~UPGRADES~          ||\n"
				 +"==================================\n"
				 +"||                              ||\n"
				 +"||  [1] ENGINE:      " + strEng + " [-" + eng + "%] ||\n"
				 +"||  [2] SCANNER:     " + strScn + "        ||\n"
				 +"||  [3] STORAGE:     " + strStg + " [" + stg + "]  ||\n"
				 +"||  [4] FUEL TANK:   " + fcap + " [" + fcap2 + "] ||\n"
				 +"||  [5] HAUL:        " + strHal + " [-" + haul + "%] ||\n"
				 +"||  [6] AUTOPILOT:  " + ((Autopilot) ? " [X]"  + "        ||\n" : " [ ]" + "        ||\n")
				 +"||  [7] LASER DRILL:" + ((hasDrill) ? " [X]"  + "        ||\n" : " [ ]" + "        ||\n")
				 +"||                              ||\n"
				 +"==================================\n";	
	 
	 	JTextArea Upgradesarea = new JTextArea(str);
		Upgradesarea.setFont(new Font("Monospaced", Font.PLAIN, 20));
		Upgradesarea.setEditable(false);
		Upgradesarea.setOpaque(false);
	 
		JOptionPane.showMessageDialog(null, Upgradesarea);
	  
	}// UpgradesCheck
	
}// class 