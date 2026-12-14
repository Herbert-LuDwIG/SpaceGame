package Game;

import javax.swing.JOptionPane;

public class Transportation {
	// ========== Attributes ========== //
	private int passangerQuan;
	private String frac;
	private String name;
	private int coord;
	private int coordEmployer;
		
	
	public Transportation(String name, String frac, int coord, int passangerQuan, int coord2) {
		this.name = name;
		this.coord = coord;
		this.passangerQuan = passangerQuan;
		this.frac = frac;
		coordEmployer = coord2;
	}

	// ========== missionCheck ========== //
	public void missionCheck(int coord, int quan) {
			if(quan >= passangerQuan && coord == getCoord()) {
				
					int x = SpaceMap.rand.nextInt(50 * passangerQuan ) + 750;
					SpaceMap.credits += x;
						switch(this.frac) {
						case "Alterra Corporation": 		 SpaceMap.AlterraRep += 7; break;
				 		case "Mongolian Independent States": SpaceMap.MISRep += 7;     break;
				 		case "European Coalition":			 SpaceMap.ECRep += 7; 	  break;
				 		case "DeepRockGalactic":			 SpaceMap.DRGRep += 7;    break;
						}
					JOptionPane.showMessageDialog(null, "Thank you for helping" + frac + " for transportation its workers"
													   +"\nYour reward: " + x + " credits\n"
													   +frac + "'s reputation: +7", "Success", JOptionPane.INFORMATION_MESSAGE);
					SpaceShip.Passangers -= Math.min(quan, passangerQuan);
					
			} else if(quan != passangerQuan || coord != getCoord()) {
				int x = SpaceMap.rand.nextInt(50 * passangerQuan  / 2) + 750;
				SpaceMap.credits += x;
					switch(this.frac) {
					case "Alterra Corporation": 		 SpaceMap.AlterraRep += -3; break;
			 		case "Mongolian Independent States": SpaceMap.MISRep += -3;     break;
			 		case "European Coalition":			 SpaceMap.ECRep += -3; 	  break;
			 		case "DeepRockGalactic":			 SpaceMap.DRGRep += -3;    break;
					}
				JOptionPane.showMessageDialog(null, "You messed up with the passanger transportation, but your work is still appreciated"
												   +"\nYour reward: " + x + " credits\n"
												   +frac + "'s reputation: +4", "Could have been worse", JOptionPane.WARNING_MESSAGE);
				SpaceShip.Passangers -= Math.min(quan, passangerQuan);
				
			} else if(quan <= 0 || coordEmployer == coord){
				switch(this.frac) {
				case "Alterra Corporation": 		 SpaceMap.AlterraRep += -10; break;
		 		case "Mongolian Independent States": SpaceMap.MISRep += -10;     break;
		 		case "European Coalition":			 SpaceMap.ECRep += -10; 	  break;
		 		case "DeepRockGalactic":			 SpaceMap.DRGRep += -10;    break;
				}
				JOptionPane.showMessageDialog(null, "You completely messed up with the task\n"
													+frac + "'s reputation: -10", "Oh no!", JOptionPane.WARNING_MESSAGE);
			}
			/*else if(quan != passangerQuan && !frac.equals(this.frac) && coord != getCoord()){
					switch(frac) {
					case "Alterra Corporation": 		 SpaceMap.AlterraRep += 1; break;
			 		case "Mongolian Independent States": SpaceMap.MISRep += 1;     break;
			 		case "European Coalition":			 SpaceMap.ECRep += 1; 	  break;
			 		case "DeepRockGalactic":			 SpaceMap.DRGRep += 1;    break;
				}// switch "frac" to whom you delivered
				
				switch(getFrac()) {
					case "Alterra Corporation": 		 SpaceMap.AlterraRep -= 10; break;
			 		case "Mongolian Independent States": SpaceMap.MISRep -= 10;     break;
			 		case "European Coalition":			 SpaceMap.ECRep -= 10; 	  break;
			 		case "DeepRockGalactic":			 SpaceMap.DRGRep -= 10;    break;
				}// switch "getFrac()" to whom you should deliver
				
				JOptionPane.showMessageDialog(null, "Your passangers are confused and don't know where they are right now\n"
												  + "They reported it and " + getFrac() + " now trusts you much less\n"
												  + getFrac() + "'s reputation: -10\n"
												  + frac + "'s reputation: +1");
				SpaceShip.Passangers -= quan;
			}*/
	}// missionCheck
	
	
	
	// get related methods
	// ========= getFrac ========== //
	public String getFrac() {return frac;}
	// ========= getCoord ========== //
	public int getCoord() {return coord;}
	// ========= getCoord ========== //
	public String getName() {return name;}
	// ========= getCoord ========== //
	public String getCoordString() {return Integer.toString(coord / 100) + "x " + Integer.toString(coord % 100) + "y";}
}// calss 