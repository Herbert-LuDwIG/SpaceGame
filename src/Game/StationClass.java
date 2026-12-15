package Game;

import java.awt.Font;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.JOptionPane;
import javax.swing.JTextArea;

public class StationClass {
	
	//================= Attributes =================
	static ArrayList<String> stationsName = new ArrayList<>();
	static ArrayList<StationClass> StationObj = new ArrayList<>();
	private String stNameObj, stFracObj, stTypeObj;
	private static double fuelCostPerUnit = 4;
	private static double repairCostPerHP = 12;
	private static Random rand = new Random();
	private static int rSt1, rSt2, rSt3;
	//private int ID;
	
	
	
	//================= loadStations =================// Read station names in the file and put them in the array
	public static void loadStations() {
	 
	    try (InputStream is = StationClass.class.getResourceAsStream("/resources_names/Stations.txt")) {

	        if (is == null) {
	           
	            return;
	        }// if

	        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {

	            String line;

	            while ((line = br.readLine()) != null) {
	                if (!line.isBlank()) {
	                	stationsName.add(line.trim());
	                }// if
	            }// while
	        }// try

	       

	    } catch (IOException e) {
	        e.printStackTrace();
	    }// catch
	}// loadStations
	
	 
	
	
	
	//================= StationClass constructor =================// New station generation
	 StationClass(String name, String fraction, String type, int ajdi){
		 stNameObj = name; 
		 stFracObj = fraction;
		 stTypeObj = type;
		// ID = ajdi;
	 }// StationClass constructor
	 
	
	 
	 
	 
	 
	//================= sg =================// Generate attributes of a new station
	 public static void sg(char[][] arr, int i, int j) {
		 int stID = (i*100)+j;
		 String name;
		 
	        if (StationObj.get(stID) == null) {
	        	
		 	String[] fraction2 = {"Alterra Corporation", "European Coalition", "Mongolian Independent States", "DeepRockGalactic"};
		 	String[] type2 = {"Civil outpost", "Military outpost", "Scientific outpost", "Mining outpost", "Shipyard"};
		 
	    	Random rand = new Random();
	    	int r = rand.nextInt(stationsName.size());
	    	int r2 = rand.nextInt(10)+1;
	    	int r1 = rand.nextInt(fraction2.length);
	    	int r21 = rand.nextInt(type2.length);
	        if(r2 >= 4) {
	        	 name =  stationsName.get(r);
	        } else {
	        	int r3 = rand.nextInt(10)+1;
	        	 name = stationsName.get(r) + "-" + r3;
	        }
	        
		 if(arr[i][j] == SpaceMap.Station) {
			 r1 = rand.nextInt(fraction2.length);
		}// if
		 
		 StationClass stationObj = new StationClass(name, fraction2[r1], type2[r21], stID);
		 StationObj.set(stID,stationObj);
		 stActivity(stID);
	        } else {
	        stActivity(stID); 	
	        }// if...else
	 }// sg
	 

	 
	//================= stActivity =================// Shows station activities 
	 	private static void stActivity(int num) {
	 		rSt1 = rand.nextInt(10);
	 		rSt2 = rand.nextInt(10);
	 		rSt3 = rand.nextInt(10);
	 		
	 		trade(StationObj.get(num).stFracObj, StationObj.get(num).stTypeObj, num);	
	    }// stActivity
	 
	 	
	 	
	 	
	 	
	 	
	 	// ========== refuel ========== // Refuels the spaceship
	 	private static void refuel(int num) {
	 		
	 	    double cost = (SpaceMap.fCap - SpaceMap.fuel) * fuelCostPerUnit;
	 	    double u = 0;
	 	    switch(StationObj.get(num).stFracObj) {
			case "Alterra Corporation": cost = cost - (cost * (SpaceMap.AlterraRep/100)); u = (SpaceMap.AlterraRep * -1); break;
			case "Mongolian Independent States": cost = cost - (cost * (SpaceMap.MISRep/100)); u = (SpaceMap.MISRep * -1); break;
			case "European Coalition": cost = cost - (cost * (SpaceMap.ECRep/100)); u = (SpaceMap.ECRep * -1); break;
			case "DeepRockGalactic": cost = cost - (cost * (SpaceMap.DRGRep/100)); u = (SpaceMap.DRGRep * -1);  break;
			}// switch
	 	  
	 	    if (SpaceMap.credits >= cost) {
	 	    	
	 	        SpaceMap.credits -= cost;
	 	        SpaceMap.fuel = SpaceMap.fCap;
	 	        JOptionPane.showMessageDialog(null, "Ship refueled for " + cost + " (" + u + "%) credits!");
	 	    } else {
	 	    	
	 	        JOptionPane.showMessageDialog(null,"Not enough credits!");
	 	    }// if...else
	 	 }// refuel
	 	
	 	
	 		
	 	
	 	
	 	
	 	// ========== repair ========== // Fully restores engine's durability
	 	private static void repair(int num) {					
	 		double cost = (100 - SpaceShip.shipEngineHP) * repairCostPerHP;
	 			 		
	 		switch(StationObj.get(num).stFracObj) {
	 			case "Alterra Corporation": cost = cost - (cost * (SpaceMap.AlterraRep/100)); break;
	 			case "Mongolian Independent States": cost = cost - (cost * (SpaceMap.MISRep/100)); break;
	 			case "European Coalition": cost = cost - (cost * (SpaceMap.ECRep/100)); break;
	 			case "DeepRockGalactic": cost = cost - (cost * (SpaceMap.DRGRep/100)); break;
			}// switch
	 		
	 		Object[] options = {"Yes", "No"};
	 		
	 		int result = JOptionPane.showOptionDialog(null, "Are you sure to repair your ship for " + cost + " credits?",
	 												  StationObj.get(num).stFracObj + "'s " + StationObj.get(num).stTypeObj,
	 												  JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE, null, options, options[0]);
	   									
	   		if(result == -1) 							 
	   			result = 1;
	   		
	   		switch(result) {			
	   			case 0:
	   				if(SpaceShip.shipEngineHP == 100) {
	   				JOptionPane.showMessageDialog(null, "Your ship doesn't need a repair!");	
	   				} else if(SpaceMap.credits >= cost && SpaceShip.shipEngineHP < 100){
	   					SpaceShip.shipEngineHP = 100;
	   					SpaceMap.credits -= cost;
	   				} else {
	   					JOptionPane.showMessageDialog(null,"Not enough credits!");
	   				}// if...else if()...else
	   				break;
	   			case 1: break;
	   		}
	 	}// repair
	 	
	 	
	 	
	 	
	 	
	 	
	 	
	 	// ========== trade ========== // Defines the type of station
	 	public static void trade(String faction, String type, int num) {
	 		
	 	    switch(faction) {

	 	        case "Alterra Corporation":
	 	            switch(type) {
	 	                case "Civil outpost": tradeCiv("AlterraMart™", num); break;
	 	                case "Military outpost": tradeMil("Alterra Arms™", num); break;
	 	                case "Scientific outpost": tradeSci("Alterra Science™", num); break;
	 	                case "Mining outpost": tradeMin("AlterraCore™", num); break;
	 	                case "Shipyard": tradeSPD("Alterra Engineering™", num); break;
	 	            }// switch "type"
	 	            break;

	 	        case "European Coalition":
	 	            switch(type) {
	 	                case "Civil outpost": tradeCiv("Euronics", num); break;
	 	                case "Military outpost": tradeMil("FairFax Industries", num); break;
	 	                case "Scientific outpost": tradeSci("NextPharma", num); break;
	 	                case "Mining outpost": tradeMin("Continental Minerals", num); break;
	 	                case "Shipyard": tradeSPD("EuroTech Shipworks", num); break;
	 	            }// switch "type"
	 	            break;

	 	        case "Mongolian Independent States":
	 	            switch(type) {
	 	                case "Civil outpost": tradeCiv("Nomad Market", num); break;
	 	                case "Military outpost": tradeMil("Khan Industries", num); break;
	 	                case "Scientific outpost": tradeSci("SteppeLabs", num); break;
	 	                case "Mining outpost": tradeMin("Altan Mining Co.", num); break;
	 	                case "Shipyard": tradeSPD("Iron Nomad Shipworks", num); break;
	 	            }// switch "type"
	 	            break;

	 	        case "DeepRockGalactic":
	 	            switch(type) {
	 	                case "Civil outpost": tradeCiv("Miner's Rest", num); break;
	 	                case "Military outpost": tradeMil("RockSolid Defense", num); break;
	 	                case "Scientific outpost": tradeSci("DeepScan Technologies", num); break;
	 	                case "Mining outpost": tradeMin("DeepCore Industries", num); break;
	 	                case "Shipyard": tradeSPD("HeavyDrill Shipworks", num); break;
	 	            }// switch "type"
	 	            break;

	 	    }// switch "faction"
	 	}// trade
	 	
	 	
	 	
	 	
	 	
	 	
	 	
	 	// ========== trade related methods ========== //
	 	private static void tradeCiv(String name, int num) {
	 		
	 		Object[] optionsCiv = {
	 			    "Refuel",
	 				"Sell",
	 			    "Missions",
	 			    "Complete the mission",
	 			    "Spaceship",
	 			    "Leave"
	 			};
	 		int result;
	 		double rep = 0;
	 		String WelcomeMessage =  "========================================================================================\n"
	 				+ "                  Welcome to " +  StationObj.get(num).stNameObj + "! " + "  (" + SpaceMap.rX +  "x " + SpaceMap.rY + "y)" + "\n"
						 	+ "========================================================================================";
	 		
	 		JTextArea WelcomeArea = new JTextArea(WelcomeMessage);
	 		WelcomeArea.setFont(new Font("Monospaced", Font.PLAIN, 20));
	 		WelcomeArea.setEditable(false);
	 		WelcomeArea.setOpaque(false);
	 		
	 		switch(StationObj.get(num).stFracObj) {
	 		case "Alterra Corporation": 		 rep = SpaceMap.AlterraRep; break;
	 		case "Mongolian Independent States": rep = SpaceMap.MISRep; break;
	 		case "European Coalition":			 rep = SpaceMap.ECRep; break;
	 		case "DeepRockGalactic":			 rep = SpaceMap.DRGRep; break;
	 		}// switch "StationObj.get(num).stFracObj"
	 		
	 		do {
	 		 result = JOptionPane.showOptionDialog(null,
	 				WelcomeMessage,
	 				StationObj.get(num).stFracObj + "'s " + StationObj.get(num).stTypeObj + " | Reputation: " + rep,
	   									 JOptionPane.YES_NO_CANCEL_OPTION,
	   									 JOptionPane.PLAIN_MESSAGE, 
	   									 null,
	   									 optionsCiv,
	   									 optionsCiv[0]);
	 		if(result == -1) 
	 			result = 4; // cancer button
	 		
	 		switch(result) {
	 		case 0: refuel(num); break;
	 		case 4: IntputCheck(name, "ENGINE Mk.1", "STORAGE Mk.1", "HAUL Mk.1", num); break;
	 		case 3: 
	 			int mission = selectMission();
        		if (mission == -1) break; // cancer button  
        	    if (SpaceMap.Missions.get(mission).getCoordEmployer() == ((SpaceMap.rX * 100) + SpaceMap.rY)) {
        	        JOptionPane.showMessageDialog(null,
        	            "You can't complete a mission at the station where you took it!",
        	            "Wrong station", JOptionPane.WARNING_MESSAGE);
        	        return; 
        	    }
        		SpaceMap.Missions.get(mission).missionCheck(SpaceMap.rX * 100 + SpaceMap.rY, SpaceShip.Passangers);
        		SpaceMap.Missions.remove(mission);	
	 			break;
	 		case 1: double money = Minerals.sellMinerals(); 
			 		double u = 0; // reputational impact on sale
			 	    switch(StationObj.get(num).stFracObj) {
					case "Alterra Corporation": money = money - (money * (SpaceMap.AlterraRep/100)); u = (SpaceMap.AlterraRep * -1); break;
					case "Mongolian Independent States": money = money - (money * (SpaceMap.MISRep/100)); u = (SpaceMap.MISRep * -1); break;
					case "European Coalition": money = money - (money * (SpaceMap.ECRep/100)); u = (SpaceMap.ECRep * -1); break;
					case "DeepRockGalactic": money = money - (money * (SpaceMap.DRGRep/100)); u = (SpaceMap.DRGRep * -1);  break;
					}// switch
						JOptionPane.showMessageDialog(null, "Total sale: " + money + " credits");
						SpaceMap.credits += money;
						break;
	 		case 2: if(SpaceMap.Missions.size() < 3) {
 				SpaceMap.Missions.add(Mission(StationObj.get(num).stFracObj)); break;
 			} else {
 				JOptionPane.showMessageDialog(null, "Too many missions!\nYou can take no ore than 3!");
 				break;
 			}
	 		case 5: break;
	 		}// switch "result" 			
	 	  }while(result != 5); // do{}while
	 	}// tradeCiv
	 	//------------------------------------------------------------------------------------------------------------------------------// Military outpost
	 	private static void tradeMil(String name, int num) {
	 		
	 		Object[] optionsMil = {
	 			    "Refuel",
	 				"Sell",
	 			    "Missions",
	 			    "Complete the mission",
	 			    "Spaceship",
	 			    "Leave"
	 			};
	 		int result;
	 		double rep = 0;
	 		String WelcomeMessage =  "========================================================================================\n"
	 				+ "                  Welcome to " +  StationObj.get(num).stNameObj + "! " + "  (" + SpaceMap.rX +  "x " + SpaceMap.rY + "y)" + "\n"
						 	+ "========================================================================================";
	 		
	 		JTextArea WelcomeArea = new JTextArea(WelcomeMessage);
	 		WelcomeArea.setFont(new Font("Monospaced", Font.PLAIN, 20));
	 		WelcomeArea.setEditable(false);
	 		WelcomeArea.setOpaque(false);
	 		
	 		switch(StationObj.get(num).stFracObj) {
	 		case "Alterra Corporation": 		 rep = SpaceMap.AlterraRep; break;
	 		case "Mongolian Independent States": rep = SpaceMap.MISRep; break;
	 		case "European Coalition":			 rep = SpaceMap.ECRep; break;
	 		case "DeepRockGalactic":			 rep = SpaceMap.DRGRep; break;
	 		}// switch "StationObj.get(num).stFracObj"
	 		
	 		do {
	 		 result = JOptionPane.showOptionDialog(null,
	 				WelcomeMessage,
	 				StationObj.get(num).stFracObj + "'s " + StationObj.get(num).stTypeObj + " | Reputation: " + rep,
	   									 JOptionPane.YES_NO_CANCEL_OPTION,
	   									 JOptionPane.PLAIN_MESSAGE, 
	   									 null,
	   									optionsMil,
	   									optionsMil[0]);
	 		if(result == -1) 
	 			result = 4; // cancer button
	 		
	 		switch(result) {
	 		case 0: refuel(num); break;
	 		case 1: double money = Minerals.sellMinerals(); 
			 		double u = 0; // reputational impact on sale
			 	    switch(StationObj.get(num).stFracObj) {
					case "Alterra Corporation": money = money - (money * (SpaceMap.AlterraRep/100)); u = (SpaceMap.AlterraRep * -1); break;
					case "Mongolian Independent States": money = money - (money * (SpaceMap.MISRep/100)); u = (SpaceMap.MISRep * -1); break;
					case "European Coalition": money = money - (money * (SpaceMap.ECRep/100)); u = (SpaceMap.ECRep * -1); break;
					case "DeepRockGalactic": money = money - (money * (SpaceMap.DRGRep/100)); u = (SpaceMap.DRGRep * -1);  break;
					}// switch
						JOptionPane.showMessageDialog(null, "Total sale: " + money + " credits");
						SpaceMap.credits += money;
						break;
	 		case 2: if(SpaceMap.Missions.size() < 3) {
 				SpaceMap.Missions.add(Mission(StationObj.get(num).stFracObj)); break;
 			} else {
 				JOptionPane.showMessageDialog(null, "Too many missions!\nYou can take no ore than 3!");
 				break;
 			}
	 		case 3: int mission = selectMission();
		    		if (mission == -1) break; // cancer button  
		    	    if (SpaceMap.Missions.get(mission).getCoordEmployer() == ((SpaceMap.rX * 100) + SpaceMap.rY)) {
		    	        JOptionPane.showMessageDialog(null,
		    	            "You can't complete a mission at the station where you took it!",
		    	            "Wrong station", JOptionPane.WARNING_MESSAGE);
		    	        return; 
		    	    }
		    		SpaceMap.Missions.get(mission).missionCheck(SpaceMap.rX * 100 + SpaceMap.rY, SpaceShip.Passangers);
		    		SpaceMap.Missions.remove(mission);	
		 			break;
	 		case 4: IntputCheck(name, "ENGINE Mk.2", "FUEL TANK Mk.1", "HAUL Mk.2", num); break;
	 		case 5: break;
	 		}// switch "result" 			
	 	  }while(result != 5); // do{}while
	 	}// tradeMil
	 	//------------------------------------------------------------------------------------------------------------------------------// Scientific outpost
	 	private static void tradeSci(String name, int num) {
	 		
	 		Object[] optionsSci = {
	 			    "Refuel",
	 				"Sell",
	 			    "Missions",
	 			    "Complete the mission",
	 			    "Spaceship",
	 			    "Leave"
	 			};
	 		int result;
	 		double rep = 0;
	 		String WelcomeMessage =  "========================================================================================\n"
						 	+ "                  Welcome to " +  StationObj.get(num).stNameObj + "! " + "  (" + SpaceMap.rX +  "x " + SpaceMap.rY + "y)" + "\n"
						 	+ "========================================================================================";
	 		
	 		JTextArea WelcomeArea = new JTextArea(WelcomeMessage);
	 		WelcomeArea.setFont(new Font("Monospaced", Font.PLAIN, 20));
	 		WelcomeArea.setEditable(false);
	 		WelcomeArea.setOpaque(false);
	 		
	 		switch(StationObj.get(num).stFracObj) {
	 		case "Alterra Corporation": 		 rep = SpaceMap.AlterraRep; break;
	 		case "Mongolian Independent States": rep = SpaceMap.MISRep; break;
	 		case "European Coalition":			 rep = SpaceMap.ECRep; break;
	 		case "DeepRockGalactic":			 rep = SpaceMap.DRGRep; break;
	 		}// switch "StationObj.get(num).stFracObj"
	 		
	 		do {
	 		 result = JOptionPane.showOptionDialog(null,
	 				WelcomeMessage,
	 				StationObj.get(num).stFracObj + "'s " + StationObj.get(num).stTypeObj + " | Reputation: " + rep,
	   									 JOptionPane.YES_NO_CANCEL_OPTION,
	   									 JOptionPane.PLAIN_MESSAGE, 
	   									 null,
	   									optionsSci,
	   									optionsSci[0]);
	 		if(result == -1) 
	 			result = 4; // cancer button
	 		
	 		switch(result) {
	 		case 0: refuel(num); break;
	 		case 1: double money = Minerals.sellMinerals(); 
			 		double u = 0; // reputational impact on sale
			 	    switch(StationObj.get(num).stFracObj) {
					case "Alterra Corporation": money = money - (money * (SpaceMap.AlterraRep/100)); u = (SpaceMap.AlterraRep * -1); break;
					case "Mongolian Independent States": money = money - (money * (SpaceMap.MISRep/100)); u = (SpaceMap.MISRep * -1); break;
					case "European Coalition": money = money - (money * (SpaceMap.ECRep/100)); u = (SpaceMap.ECRep * -1); break;
					case "DeepRockGalactic": money = money - (money * (SpaceMap.DRGRep/100)); u = (SpaceMap.DRGRep * -1);  break;
					}// switch
						JOptionPane.showMessageDialog(null, "Total sale: " + money + " credits");
						SpaceMap.credits += money;
						break;
	 		case 2: if(SpaceMap.Missions.size() < 3) {
 				SpaceMap.Missions.add(Mission(StationObj.get(num).stFracObj)); break;
 			} else {
 				JOptionPane.showMessageDialog(null, "Too many missions!\nYou can take no ore than 3!");
 				break;
 			}
	 		case 3: int mission = selectMission();
		    		if (mission == -1) break; // cancer button  
		    	    if (SpaceMap.Missions.get(mission).getCoordEmployer() == ((SpaceMap.rX * 100) + SpaceMap.rY)) {
		    	        JOptionPane.showMessageDialog(null,
		    	            "You can't complete a mission at the station where you took it!",
		    	            "Wrong station", JOptionPane.WARNING_MESSAGE);
		    	        return; 
		    	    }
		    		SpaceMap.Missions.get(mission).missionCheck(SpaceMap.rX * 100 + SpaceMap.rY, SpaceShip.Passangers);
		    		SpaceMap.Missions.remove(mission);	
		 			break;
	 		case 4: IntputCheck(name, "ENGINE Mk.2", "SCANNER Mk.1", "AUTOPILOT", num); break;
	 		case 5: break;
	 		}// switch "result" 			
	 	  }while(result != 5); // do{}while
	 	}// tradeSci
	 	//------------------------------------------------------------------------------------------------------------------------------// Mining outpost
	 	private static void tradeMin(String name, int num) {
	 		
	 		Object[] optionsMin = {
	 			    "Refuel",
	 				"Sell",
	 				"Deconstruct materials",
	 			    "Missions",
	 			    "Complete the mission",
	 			    "Spaceship",
	 			    "Leave"
	 			};
	 		int result;
	 		double rep = 0;
	 		String WelcomeMessage =  "========================================================================================\n"
	 				+ "                  Welcome to " +  StationObj.get(num).stNameObj + "! " + "  (" + SpaceMap.rX +  "x " + SpaceMap.rY + "y)" + "\n"
						 	+ "========================================================================================";
	 		
	 		JTextArea WelcomeArea = new JTextArea(WelcomeMessage);
	 		WelcomeArea.setFont(new Font("Monospaced", Font.PLAIN, 20));
	 		WelcomeArea.setEditable(false);
	 		WelcomeArea.setOpaque(false);
	 		
	 		switch(StationObj.get(num).stFracObj) {
	 		case "Alterra Corporation": 		 rep = SpaceMap.AlterraRep; break;
	 		case "Mongolian Independent States": rep = SpaceMap.MISRep; break;
	 		case "European Coalition":			 rep = SpaceMap.ECRep; break;
	 		case "DeepRockGalactic":			 rep = SpaceMap.DRGRep; break;
	 		}// switch "StationObj.get(num).stFracObj"
	 		
	 		do {
	 		 result = JOptionPane.showOptionDialog(null,
	 				WelcomeMessage,
	 				StationObj.get(num).stFracObj + "'s " + StationObj.get(num).stTypeObj + " | Reputation: " + rep,
	   									 JOptionPane.YES_NO_CANCEL_OPTION,
	   									 JOptionPane.PLAIN_MESSAGE, 
	   									 null,
	   									optionsMin,
	   									optionsMin[0]);
	 		if(result == -1) 
	 			result = 5; // cancer button
	 		
	 		switch(result) {
	 		case 0: refuel(num); break;
	 		case 1: double money = Minerals.sellMinerals(); 
			 		double u = 0; // reputational impact on sale
			 	    switch(StationObj.get(num).stFracObj) {
					case "Alterra Corporation": money = money - (money * (SpaceMap.AlterraRep/100)); u = (SpaceMap.AlterraRep * -1); break;
					case "Mongolian Independent States": money = money - (money * (SpaceMap.MISRep/100)); u = (SpaceMap.MISRep * -1); break;
					case "European Coalition": money = money - (money * (SpaceMap.ECRep/100)); u = (SpaceMap.ECRep * -1); break;
					case "DeepRockGalactic": money = money - (money * (SpaceMap.DRGRep/100)); u = (SpaceMap.DRGRep * -1);  break;
					}// switch
	 				JOptionPane.showMessageDialog(null, "Total sale: " + money + " credits");
	 				SpaceMap.credits += money;
	 				break;
	 		case 2: Minerals.deconstruct(); break;
	 		case 3: if(SpaceMap.Missions.size() < 3) {
 				SpaceMap.Missions.add(Mission(StationObj.get(num).stFracObj)); break;
 			} else {
 				JOptionPane.showMessageDialog(null, "Too many missions!\nYou can take no ore than 3!");
 				break;
 			}
	 		case 4: int mission = selectMission();
		    		if (mission == -1) break; // cancer button  
		    	    if (SpaceMap.Missions.get(mission).getCoordEmployer() == ((SpaceMap.rX * 100) + SpaceMap.rY)) {
		    	        JOptionPane.showMessageDialog(null,
		    	            "You can't complete a mission at the station where you took it!",
		    	            "Wrong station", JOptionPane.WARNING_MESSAGE);
		    	        return; 
		    	    }
		    		SpaceMap.Missions.get(mission).missionCheck(SpaceMap.rX * 100 + SpaceMap.rY, SpaceShip.Passangers);
		    		SpaceMap.Missions.remove(mission);	
		 			break;
	 		case 5: IntputCheck(name, "LASER DRILL", "SCANNER Mk.2", "STORAGE Mk.2", num); break;
	 		case 6: break;
	 		}// switch "result" 			
	 	  }while(result != 6); // do{}while
	 	}// tradeMin
	 	//------------------------------------------------------------------------------------------------------------------------------// Shipyard
	 	private static void tradeSPD(String name, int num) {
	 		
	 		Object[] optionsSPD = {
	 			    "Refuel",
	 			    "Repair",
	 			    "Missions",
	 			    "Complete the mission",
	 			    "Spaceship",
	 			    "Leave"
	 			};
	 		int result;
	 		double rep = 0;
	 		String WelcomeMessage =  "========================================================================================\n"
	 				+ "                  Welcome to " +  StationObj.get(num).stNameObj + "! " + "  (" + SpaceMap.rX +  "x " + SpaceMap.rY + "y)" + "\n"
						 	+ "========================================================================================";
	 		
	 		JTextArea WelcomeArea = new JTextArea(WelcomeMessage);
	 		WelcomeArea.setFont(new Font("Monospaced", Font.PLAIN, 20));
	 		WelcomeArea.setEditable(false);
	 		WelcomeArea.setOpaque(false);
	 		
	 		switch(StationObj.get(num).stFracObj) {
	 		case "Alterra Corporation": 		 rep = SpaceMap.AlterraRep; break;
	 		case "Mongolian Independent States": rep = SpaceMap.MISRep; break;
	 		case "European Coalition":			 rep = SpaceMap.ECRep; break;
	 		case "DeepRockGalactic":			 rep = SpaceMap.DRGRep; break;
	 		}// switch "StationObj.get(num).stFracObj"
	 		
	 		do {
	 		 result = JOptionPane.showOptionDialog(null,
	 				WelcomeMessage,
	 				StationObj.get(num).stFracObj + "'s " + StationObj.get(num).stTypeObj + " | Reputation: " + rep,
	   									 JOptionPane.YES_NO_CANCEL_OPTION,
	   									 JOptionPane.PLAIN_MESSAGE, 
	   									 null,
	   									 optionsSPD,
	   									 optionsSPD[0]);
	 		if(result == -1) 
	 			result = 4; // cancer button
	 		
	 		switch(result) {
	 		case 0: refuel(num); break;
	 		case 1:	repair(num); break;
	 		case 4: IntputCheck(name, "ENGINE Mk.2", "STORAGE Mk.2", "HAUL Mk.1", num); break;
	 		case 2: if(SpaceMap.Missions.size() < 3) {
 				SpaceMap.Missions.add(Mission(StationObj.get(num).stFracObj)); break;
 			} else {
 				JOptionPane.showMessageDialog(null, "Too many missions!\nYou can take no ore than 3!");
 				break;
 			}	
	 		case 3: int mission = selectMission();
		    		if (mission == -1) break; // cancer button  
		    	    if (SpaceMap.Missions.get(mission).getCoordEmployer() == ((SpaceMap.rX * 100) + SpaceMap.rY)) {
		    	        JOptionPane.showMessageDialog(null,
		    	            "You can't complete a mission at the station where you took it!",
		    	            "Wrong station", JOptionPane.WARNING_MESSAGE);
		    	        return; 
		    	    }
		    		SpaceMap.Missions.get(mission).missionCheck(SpaceMap.rX * 100 + SpaceMap.rY, SpaceShip.Passangers);
		    		SpaceMap.Missions.remove(mission);	
		 			break;
	 		case 5: break;
	 		}// switch "result" 			
	 	  }while(result != 5); // do{}while
	 	}// tradeSPD
	 	
	 	
	 	
	 	
	 	
	 	
	 	
	 	
	 	// ========== IntputCheck ========== //
	 	private static void IntputCheck(String name, String opt1, String opt2, String opt3, int num) {
	 		String choseDig, message = "==================================\n"
	 				+"||  	        UPGRADES          ||\n"
					+"==================================\n"
					+"  	  " + name.toUpperCase() + "\n"
					+"==================================\n"
					+"||  AVAILABLE UPGRADES          ||\n"
					+"||                              ||\n"
					+"||  [1] " + opt1 + "            ||\n"
					+"||  [2] " + opt2 + "            ||\n"
					+"||  [3] " + opt3 + "            ||\n"
					+"||                              ||\n"
					+"==================================\n"
					+"||  STATUS: MARKET ONLINE       ||\n"
					+"||  TRANSACTION: STATION-TRD-"+rSt1+rSt2+rSt3+"||\r\n"
					+"==================================\n";
	 		
	 		JTextArea area = new JTextArea(message);
	 		area.setFont(new Font("Monospaced", Font.PLAIN, 20));
	 		area.setEditable(false);
	 		area.setOpaque(false);

	 		choseDig = JOptionPane.showInputDialog(null, area);	
	 		
	 		if (choseDig == null) {
	 		    return;
	 		}
	 		
 			       if(choseDig.equals("1") || choseDig.equalsIgnoreCase(opt1)) {
 				PurchaseCheck(name, opt1, num);
 			} else if(choseDig.equals("2") || choseDig.equalsIgnoreCase(opt2)) {
 				PurchaseCheck(name, opt2, num);
 			} else if(choseDig.equals("3") || choseDig.equalsIgnoreCase(opt3)) {
 				PurchaseCheck(name, opt3, num);
 			} else {// if...else if...else if
 				JOptionPane.showMessageDialog(null, "Incorrect input!");
 			}
 			
	 	}// IntputCheck
	 	

	 	
	 	
	 	
	 	
	 	

	 // ========== PurchaseCheck ========== //
	 private static void PurchaseCheck(String name, String upgrade, int num) {


	     switch (upgrade) {

	         case "ENGINE Mk.1":

	             if (SpaceShip.engineCoef == 0) {
	                 if (SpaceMap.credits >= 750) {

	                     double cost = 0;

	                     SpaceShip.engineCoef = 1;

	                     switch (StationObj.get(num).stFracObj) {
		                     case "Alterra Corporation": cost = 750 - (750 * (SpaceMap.AlterraRep / 100)); break;
	                         case "Mongolian Independent States": cost = 750 - (750 * (SpaceMap.MISRep / 100)); break;
	                         case "European Coalition": cost = 750 - (750 * (SpaceMap.ECRep / 100)); break;
	                         case "DeepRockGalactic": cost = 750 - (750 * (SpaceMap.DRGRep / 100)); break;
	                     }

	                     SpaceMap.credits -= cost;

	                     JOptionPane.showMessageDialog(null,
	                         "Thank you for buying " + upgrade + " for " + cost + " credits!",
	                         "Thank you for choosing " + name + "!",
	                         JOptionPane.PLAIN_MESSAGE);

	                 } else {
	                     JOptionPane.showMessageDialog(null, "Not enough credits!");
	                 }

	             } else {
	                 JOptionPane.showMessageDialog(null, upgrade + " already have been installed!");
	             }

	             break;

	         //-------------------------------------------------------------------------------------

	         case "STORAGE Mk.1":

	             if (SpaceShip.storageCoef == 50) {
	                 if (SpaceMap.credits >= 275) {

	                     double cost = 0;

	                     SpaceShip.storageCoef += 50;

	                     switch (StationObj.get(num).stFracObj) {
		                     case "Alterra Corporation": cost = 275 - (275 * (SpaceMap.AlterraRep / 100)); break;
	                         case "Mongolian Independent States": cost = 275 - (275 * (SpaceMap.MISRep / 100)); break;
	                         case "European Coalition": cost = 275 - (275 * (SpaceMap.ECRep / 100)); break;
	                         case "DeepRockGalactic": cost = 275 - (275 * (SpaceMap.DRGRep / 100)); break;
	                     }

	                     SpaceMap.credits -= cost;

	                     JOptionPane.showMessageDialog(null,
	                         "Thank you for buying " + upgrade + " for " + cost + " credits!",
	                         "Thank you for choosing " + name + "!",
	                         JOptionPane.PLAIN_MESSAGE);

	                 } else {
	                     JOptionPane.showMessageDialog(null, "Not enough credits!");
	                 }

	             } else {
	                 JOptionPane.showMessageDialog(null, upgrade + " already have been installed!");
	             }

	             break;

	         //-------------------------------------------------------------------------------------

	         case "AUTOPILOT":

	             if (!SpaceShip.Autopilot) {
	                 if (SpaceMap.credits >= 500) {

	                     double cost = 0;

	                     SpaceShip.Autopilot = true;

	                     switch (StationObj.get(num).stFracObj) {
		                     case "Alterra Corporation": cost = 500 - (500 * (SpaceMap.AlterraRep / 100)); break;
	                         case "Mongolian Independent States": cost = 500 - (500 * (SpaceMap.MISRep / 100)); break;
	                         case "European Coalition": cost = 500 - (500 * (SpaceMap.ECRep / 100)); break;
	                         case "DeepRockGalactic": cost = 500 - (500 * (SpaceMap.DRGRep / 100)); break;
	                     }

	                     SpaceMap.credits -= cost;

	                     JOptionPane.showMessageDialog(null,
	                         "Thank you for buying " + upgrade + " for " + cost + " credits!",
	                         "Thank you for choosing " + name + "!",
	                         JOptionPane.PLAIN_MESSAGE);

	                 } else {
	                     JOptionPane.showMessageDialog(null, "Not enough credits!");
	                 }

	             } else {
	                 JOptionPane.showMessageDialog(null, upgrade + " already have been installed!");
	             }

	             break;

	         //-------------------------------------------------------------------------------------

	         case "SCANNER Mk.1":

	             if (SpaceShip.scanLVL == 0) {
	                 if (SpaceMap.credits >= 500) {

	                     double cost = 0;

	                     SpaceShip.scanLVL = 1;

	                     switch (StationObj.get(num).stFracObj) {
	                         case "Alterra Corporation": cost = 500 - (500 * (SpaceMap.AlterraRep / 100)); break;
	                         case "Mongolian Independent States": cost = 500 - (500 * (SpaceMap.MISRep / 100)); break;
	                         case "European Coalition": cost = 500 - (500 * (SpaceMap.ECRep / 100)); break;
	                         case "DeepRockGalactic": cost = 500 - (500 * (SpaceMap.DRGRep / 100)); break;
	                     }

	                     SpaceMap.credits -= cost;

	                     JOptionPane.showMessageDialog(null,
	                         "Thank you for buying " + upgrade + " for " + cost + " credits!",
	                         "Thank you for choosing " + name + "!",
	                         JOptionPane.PLAIN_MESSAGE);

	                 } else {
	                     JOptionPane.showMessageDialog(null, "Not enough credits!");
	                 }

	             } else {
	                 JOptionPane.showMessageDialog(null, upgrade + " already have been installed!");
	             }

	             break;

	         //-------------------------------------------------------------------------------------

	         case "LASER DRILL":

	             if (!SpaceShip.hasDrill) {
	                 if (SpaceMap.credits >= 750) {

	                     double cost = 0;

	                     SpaceShip.hasDrill = true;

	                     switch (StationObj.get(num).stFracObj) {
	                         case "Alterra Corporation": cost = 750 - (750 * (SpaceMap.AlterraRep / 100)); break;
	                         case "Mongolian Independent States": cost = 750 - (750 * (SpaceMap.MISRep / 100)); break;
	                         case "European Coalition": cost = 750 - (750 * (SpaceMap.ECRep / 100)); break;
	                         case "DeepRockGalactic": cost = 750 - (750 * (SpaceMap.DRGRep / 100)); break;
	                     }

	                     SpaceMap.credits -= cost;

	                     JOptionPane.showMessageDialog(null,
	                         "Thank you for buying " + upgrade + " for " + cost + " credits!",
	                         "Thank you for choosing " + name + "!",
	                         JOptionPane.PLAIN_MESSAGE);

	                 } else {
	                     JOptionPane.showMessageDialog(null, "Not enough credits!");
	                 }

	             } else {
	                 JOptionPane.showMessageDialog(null, upgrade + " already have been installed!");
	             }

	             break;

	         //-------------------------------------------------------------------------------------

	         case "HAUL Mk.1":

	             if (SpaceShip.haulDefCoef == 0) {
	                 if (SpaceMap.credits >= 825) {

	                     double cost = 0;

	                     SpaceShip.haulDefCoef += 15;

	                     switch (StationObj.get(num).stFracObj) {
	                         case "Alterra Corporation": cost = 825 - (825 * (SpaceMap.AlterraRep / 100)); break;
	                         case "Mongolian Independent States": cost = 825 - (825 * (SpaceMap.MISRep / 100)); break;
	                         case "European Coalition": cost = 825 - (825 * (SpaceMap.ECRep / 100)); break;
	                         case "DeepRockGalactic": cost = 825 - (825 * (SpaceMap.DRGRep / 100)); break;
	                     }

	                     SpaceMap.credits -= cost;

	                     JOptionPane.showMessageDialog(null,
	                         "Thank you for buying " + upgrade + " for " + cost + " credits!",
	                         "Thank you for choosing " + name + "!",
	                         JOptionPane.PLAIN_MESSAGE);

	                 } else {
	                     JOptionPane.showMessageDialog(null, "Not enough credits!");
	                 }

	             } else {
	                 JOptionPane.showMessageDialog(null, upgrade + " already have been installed!");
	             }

	             break;

	         //-------------------------------------------------------------------------------------

	         case "ENGINE Mk.2":

	             if (SpaceShip.engineCoef == 1) {
	                 if (SpaceMap.credits >= 1250) {

	                     double cost = 0;

	                     SpaceShip.engineCoef = 2;

	                     switch (StationObj.get(num).stFracObj) {
	                         case "Alterra Corporation": cost = 1250 - (1250 * (SpaceMap.AlterraRep / 100)); break;
	                         case "Mongolian Independent States": cost = 1250 - (1250 * (SpaceMap.MISRep / 100)); break;
	                         case "European Coalition": cost = 1250 - (1250 * (SpaceMap.ECRep / 100)); break;
	                         case "DeepRockGalactic": cost = 1250 - (1250 * (SpaceMap.DRGRep / 100)); break;
	                     }

	                     SpaceMap.credits -= cost;

	                     JOptionPane.showMessageDialog(null,
	                         "Thank you for buying " + upgrade + " for " + cost + " credits!",
	                         "Thank you for choosing " + name + "!",
	                         JOptionPane.PLAIN_MESSAGE);

	                 } else {
	                     JOptionPane.showMessageDialog(null, "Not enough credits!");
	                 }

	             } else if (SpaceShip.engineCoef < 1) {
	                 JOptionPane.showMessageDialog(null, "ENGINE Mk.1 is needed!");

	             } else {
	                 JOptionPane.showMessageDialog(null, upgrade + " already have been installed!");
	             }

	             break;

	         //-------------------------------------------------------------------------------------

	         case "STORAGE Mk.2":

	             if (SpaceShip.storageCoef == 100) {
	                 if (SpaceMap.credits >= 575) {

	                     double cost = 0;

	                     SpaceShip.storageCoef += 100;

	                     switch (StationObj.get(num).stFracObj) {
	                         case "Alterra Corporation": cost = 575 - (575 * (SpaceMap.AlterraRep / 100)); break;
	                         case "Mongolian Independent States": cost = 575 - (575 * (SpaceMap.MISRep / 100)); break;
	                         case "European Coalition": cost = 575 - (575 * (SpaceMap.ECRep / 100)); break;
	                         case "DeepRockGalactic": cost = 575 - (575 * (SpaceMap.DRGRep / 100)); break;
	                     }

	                     SpaceMap.credits -= cost;

	                     JOptionPane.showMessageDialog(null,
	                         "Thank you for buying " + upgrade + " for " + cost + " credits!",
	                         "Thank you for choosing " + name + "!",
	                         JOptionPane.PLAIN_MESSAGE);

	                 } else {
	                     JOptionPane.showMessageDialog(null, "Not enough credits!");
	                 }

	             } else if (SpaceShip.storageCoef < 100) {
	                 JOptionPane.showMessageDialog(null, "STORAGE Mk.1 is needed!");

	             } else {
	                 JOptionPane.showMessageDialog(null, upgrade + " already have been installed!");
	             }

	             break;

	         //-------------------------------------------------------------------------------------

	         case "SCANNER Mk.2":

	             if (SpaceShip.scanLVL == 1) {
	                 if (SpaceMap.credits >= 1000) {

	                     double cost = 0;

	                     SpaceShip.scanLVL += 1;

	                     switch (StationObj.get(num).stFracObj) {
	                         case "Alterra Corporation": cost = 1000 - (1000 * (SpaceMap.AlterraRep / 100)); break;
	                         case "Mongolian Independent States": cost = 1000 - (1000 * (SpaceMap.MISRep / 100)); break;
	                         case "European Coalition": cost = 1000 - (1000 * (SpaceMap.ECRep / 100)); break;
	                         case "DeepRockGalactic": cost = 1000 - (1000 * (SpaceMap.DRGRep / 100)); break;
	                     }

	                     SpaceMap.credits -= cost;

	                     JOptionPane.showMessageDialog(null,
	                         "Thank you for buying " + upgrade + " for " + cost + " credits!",
	                         "Thank you for choosing " + name + "!",
	                         JOptionPane.PLAIN_MESSAGE);

	                 } else {
	                     JOptionPane.showMessageDialog(null, "Not enough credits!");
	                 }

	             } else if (SpaceShip.scanLVL < 1) {
	                 JOptionPane.showMessageDialog(null, "SCANNER Mk.1 is needed!");

	             } else {
	                 JOptionPane.showMessageDialog(null, upgrade + " already have been installed!");
	             }

	             break;

	         //-------------------------------------------------------------------------------------

	         case "HAUL Mk.2":

	             if (SpaceShip.haulDefCoef == 15) {
	                 if (SpaceMap.credits >= 1500) {

	                     double cost = 0;

	                     SpaceShip.haulDefCoef += 15;

	                     switch (StationObj.get(num).stFracObj) {
	                         case "Alterra Corporation": cost = 1500 - (1500 * (SpaceMap.AlterraRep / 100)); break;
	                         case "Mongolian Independent States": cost = 1500 - (1500 * (SpaceMap.MISRep / 100)); break;
	                         case "European Coalition": cost = 1500 - (1500 * (SpaceMap.ECRep / 100)); break;
	                         case "DeepRockGalactic": cost = 1500 - (1500 * (SpaceMap.DRGRep / 100)); break;
	                     }

	                     SpaceMap.credits -= cost;

	                     JOptionPane.showMessageDialog(null,
	                         "Thank you for buying " + upgrade + " for " + cost + " credits!",
	                         "Thank you for choosing " + name + "!",
	                         JOptionPane.PLAIN_MESSAGE);

	                 } else {
	                     JOptionPane.showMessageDialog(null, "Not enough credits!");
	                 }

	             } else if (SpaceShip.haulDefCoef < 15) {
	                 JOptionPane.showMessageDialog(null, "HAUL Mk.1 is needed!");

	             } else {
	                 JOptionPane.showMessageDialog(null, upgrade + " already have been installed!");
	             }

	             break;

	         //-------------------------------------------------------------------------------------

	         case "FUEL TANK Mk.1":

	             if (SpaceMap.fCap == 500) {
	                 if (SpaceMap.credits >= 950) {

	                     double cost = 0;

	                     SpaceMap.fCap *= 2;

	                     switch (StationObj.get(num).stFracObj) {
	                         case "Alterra Corporation": cost = 950 - (950 * (SpaceMap.AlterraRep / 100)); break;
	                         case "Mongolian Independent States": cost = 950 - (950 * (SpaceMap.MISRep / 100)); break;
	                         case "European Coalition": cost = 950 - (950 * (SpaceMap.ECRep / 100)); break;
	                         case "DeepRockGalactic": cost = 950 - (950 * (SpaceMap.DRGRep / 100)); break;
	                     }

	                     SpaceMap.credits -= cost;

	                     JOptionPane.showMessageDialog(null,
	                         "Thank you for buying " + upgrade + " for " + cost + " credits!",
	                         "Thank you for choosing " + name + "!",
	                         JOptionPane.PLAIN_MESSAGE);

	                 } else {
	                     JOptionPane.showMessageDialog(null, "Not enough credits!");
	                 }

	             } else {
	                 JOptionPane.showMessageDialog(null, upgrade + " already have been installed!");
	             }

	             break;

	         //-------------------------------------------------------------------------------------

	     }// switch "upgrades"
	 } // PurchaseCheck
	 
	 
	 
	// ========== selectMission ========== //
			public static int selectMission() {
				 if (!SpaceMap.Missions.isEmpty()) {
				int num;
				ArrayList<String> SMTH = new ArrayList<>();
				
		        for (int i = 0; i < SpaceMap.Missions.size(); i++) {
		            SMTH.add(SpaceMap.Missions.get(i).getName() + " " + SpaceMap.Missions.get(i).getCoordString() + " " + SpaceMap.Missions.get(i).getFrac());
		        }
		
		        String answer = (String) JOptionPane.showInputDialog(
		        	    null,
		        	    "Select mission to complete it?",
		        	    "Select a mission",
		        	    JOptionPane.QUESTION_MESSAGE,
		        	    null,
		        	    SMTH.toArray(),
		        	    SMTH.get(0)
		        	);
		
		        if (answer == null) {
		           return -1;
		        }
		
		        return num = SMTH.indexOf(answer);
			}// if !is.Empty()
				 JOptionPane.showMessageDialog(null, "You have no missions!");
				 return -1;
		}// selectMission
	 
	 	 	
			
	// ========== Mission ========== //		
			public static Transportation Mission(String frac) {
			    int pQuan = rand.nextInt(30) + 10;
			    ArrayList<Integer> coords = new ArrayList<>();

			    for (int i = 0; i < SpaceMap.WorldMap.length; i++) {
			        for (int j = 0; j < SpaceMap.WorldMap[i].length; j++) {
			            if (SpaceMap.WorldMap[i][j] == '+') {
			                coords.add((i * 100) + j);
			            }// if it is a station, where there's no player
			        }// j
			    }// i

			    int coord = coords.get(rand.nextInt(coords.size()));

			    Transportation mission = new Transportation("Transportation", frac, coord, pQuan, ((SpaceMap.rX * 100) + SpaceMap.rY));
			    JOptionPane.showMessageDialog(null, "Transport " + pQuan + " passengers to the station at: " + mission.getCoordString() + 
			    									"\nDown: " + (coord / 100 - SpaceMap.rX) + " | Right: " + (coord % 100 - SpaceMap.rY) + 
			    									"\n(If negative number shows up than you should go in opposite direction)\n Mission " + (SpaceMap.Missions.size() + 1) + "/3");
			    SpaceShip.Passangers += pQuan;
			    return mission;
	}// Mission
}// class