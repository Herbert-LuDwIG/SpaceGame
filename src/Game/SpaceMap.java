package Game;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

import javax.swing.JOptionPane;


public class SpaceMap {
	//================= Variables =================
	public static int maximum;
	public static double AlterraRep, ECRep, MISRep, DRGRep;
	public static char Rocket = '^';
	public static int rX, rY, MapX = 15, MapY = 15;
	public static char[][] WorldMap, FoW;
	public static char planet = 'O', star = '.', Bstar = '*', Station = '+', Mission = '!';
	public static double fuel = 500;
	public static double Fe = 0, Cu = 0, U = 0,Al = 0,Ti = 0;
	public static int fCap = 500;
	public static int credits;
	public static double version = 0.4;
	public static int pDisc = 0;
	//public static int TileDist = 150000;
	public static DecimalFormat df1 = new DecimalFormat( "#.##" );
	public static Scanner scan = new Scanner(System.in);
	public static ArrayList<Transportation> Missions = new ArrayList<>();
	public static Random rand = new Random();
	
	//================= Main =================// Calls methods
	public static void main(String[] args) {
		
		AlterraRep = rand.nextInt(30)-15;
		ECRep = rand.nextInt(30)-15;
		MISRep = rand.nextInt(30)-15;
		DRGRep = rand.nextInt(30)-15;
		StationClass.loadStations();
		credits = rand.nextInt(1000) + 506750;
	    MapGenerating();
		mapPrint(WorldMap, FoW);
		PlanetGeneration.loadMoons();
		PlanetGeneration.emptyAnArrays();
		PlanetGeneration.loadPlanets();
		PlanetGeneration.pg(WorldMap, rX, rY);
		ShowInfo();	
	}// main
	
	
	//================= MapGenerating =================// Generates a map
	public static void MapGenerating() {
		int n = 0;
		int fMapX = MapX;
		String micro = "Micro (" + fMapX + "x" + fMapX + ")", 
				   small = "Small (" + fMapX*2 + "x" + fMapX*2 + ")",
				   medium = "Medium (" + fMapX*3 + "x" + fMapX*3 + ")",
				   big = "Big (" + fMapX*6 + "x" + fMapX*6 + ")";
			
			
			String[] size = {micro, small, medium, big};  
		    String choice = (String) JOptionPane.showInputDialog(null, "Chose world's size","World Size",JOptionPane.QUESTION_MESSAGE,null, size, size[2]);
		    
		    if(choice == null) {
		    	JOptionPane.showMessageDialog(null, "Bye!");
	            System.exit(0);
		    }//if choice == null
	 	
		    if(choice == micro) {
		    	n = 1;
		    }
		    if(choice == small) {
		    	n = 2;
		    }
		    if(choice == medium) {
		    	n = 3;
		    }
		    if(choice == big) {
		    	n = 4;
		    }
	   
	Random rand = new Random();
	MapX *= n;
	MapY *= n;
    WorldMap = new char[MapX][MapY];
    FoW = new char[MapX][MapY];
    

    for (int i = 0; i < MapX; i++) {
    	for (int j = 0; j < MapY; j++) {
    	FoW[i][j] = '?';
    	}// j < MapY
    }// i < MapX
    
    maximum = (MapX * 100) + MapY;
    
    rX = MapX/2;
    rY = MapY/2;
    
	int planetNum = 0;
	
	WorldMap[rX][rY] = Rocket;
	
	// Fills up the map with an elements 
	for(int i = 0; i < MapX; i++) {
		for(int j = 0; j < MapY; j++){
			
			if (i == rX && j == rY) {
			    WorldMap[i][j] = ' ';
			} else {
			    int r1 = rand.nextInt(75) + 1;
 
			    if (r1 >= 5) {
			        WorldMap[i][j] = ' ';
			    } else {
			        char obj = GenerateObject(r1);

			        if (obj == planet && planetNum >= ((r1 = rand.nextInt(3)+3))*n) {
			            WorldMap[i][j] = ' ';
			        } else {
			            WorldMap[i][j] = obj;

			            if (obj == planet) {
			                planetNum++;
			            }// if
			        }// else
			    }// else
			}// else
		  }// j	 	
		}// i
	shuffle(WorldMap);
	}//MapGenerating	
	
	
	
	
	

	//================= Shuffle =================// Shuffles the world map
	 public static void shuffle(char[][] map) {
	        Random random = new Random();

	        int rows = map.length;
	        int cols = map[0].length;

	        
	        for (int i = rows * cols - 1; i > 0; i--) {

	            int j = random.nextInt(i + 1);
	            
	            int row1 = i / cols;
	            int col1 = i % cols;

	            int row2 = j / cols;
	            int col2 = j % cols;
      
	            char temp = map[row1][col1];
	            map[row1][col1] = map[row2][col2];
	            map[row2][col2] = temp;
	        }// i
	    }// shuffle
	
	
	 
	 
	 
	 
	 
	//================= GenerateObject =================// Chooses random symbols to put into the map
	private static char GenerateObject(int r) {
		char character = ' ';

		switch(r) { 
		case 1: character = star; break; 	// 25%
		case 2: character = Bstar; break; 	// 25%
		case 3: character = planet; break; 	// 25%	
		case 4: character = Station; break; // 25%
		}// switch "r"
			
		return character;
	}// GenerateObject	
		
	
	

	
	
	//================= rCTRL =================// Allows player to move
	public static double rCTRL() {
		String wasd;
		String ctrl;
		Random rand = new Random();
		//Random rand = new Random();
		if(!SpaceShip.Autopilot) {
			do {
			System.out.print("WASD = movement\nx - stop/menu");
		wasd = VirknesParbaude();
		
		if(fuel <= 0) {
			JOptionPane.showMessageDialog(null, "Out of fuel!\nMovement is impossible");
			wasd = "x";
		}// if
		
		boolean moved = false;

		switch (wasd) {
		    case "w":
		        if (rX > 0 && fuel > 0) {
		            rX--;
		            fuel -= 3.5 - SpaceShip.engineCoef + (10 - (SpaceShip.shipEngineHP / 10));
		            moved = true;
		            int x = rand.nextInt(75) + 1;
		            event(x);
		        }// if
		        break;

		    case "a":
		        if (rY > 0 && fuel > 0) {
		            rY--;
		            fuel -= 3.5 - SpaceShip.engineCoef + (10 - (SpaceShip.shipEngineHP / 10));
		            moved = true;
		            int x = rand.nextInt(75) + 1;
		            event(x);
		        }// if
		        break;

		    case "s":
		        if (rX < MapX - 1 && fuel > 0) {
		            rX++;
		            fuel -= 3.5 - SpaceShip.engineCoef + (10 - (SpaceShip.shipEngineHP / 10));
		            moved = true;
		            int x = rand.nextInt(75) + 1;
		            event(x);
		        }// if
		        break;

		    case "d":
		        if (rY < MapY - 1 && fuel > 0) {
		            rY++;
		            fuel -= 3.5 - SpaceShip.engineCoef + (10 - (SpaceShip.shipEngineHP / 10));
		            moved = true;
		            int x = rand.nextInt(75) + 1;
		            event(x);
		        }// if
		        break;

		    case "x":
		    	moved = false;
		        ShowInfo();
		        break;

		    default:
		        System.out.println("Incorrect input");
		}// switch

		if (moved && WorldMap[rX][rY] == planet) {
		    pAction();
		}// if
		
		if (moved && WorldMap[rX][rY] == Station) {
		    stAction();
		}// if
		revealMap(WorldMap, FoW);
		mapPrint(WorldMap, FoW);
		
		}while(wasd != "x" && fuel > 0); // do{}while
			
		} else {
			
			do {
				System.out.print("WASD = movement\nx - stop/menu");
			ctrl = VirknesParbaude();
			
			if(fuel <= 0) {
				JOptionPane.showMessageDialog(null, "Out of fuel!\nMovement is impossible");
				wasd = "x";
			}// if
			
			boolean moved = false;
			
			char[] A = ctrl.toCharArray();
			
			for(int i = 0; i < A.length; i++) {
				switch (A[i]) {
			    case 'w':
			        if (rX > 0 && fuel > 0) {
			            rX--;
			            fuel -= 2.5 - SpaceShip.engineCoef + (10 - (SpaceShip.shipEngineHP / 10));
			            moved = true;
			            int x = rand.nextInt(75) + 1;
			            event(x);
			        }// if
			        revealMap(WorldMap, FoW);
			        break;

			    case 'a':
			        if (rY > 0 && fuel > 0) {
			            rY--;
			            fuel -= 2.5 - SpaceShip.engineCoef + (10 - (SpaceShip.shipEngineHP / 10));
			            moved = true;
			            int x = rand.nextInt(75) + 1;
			            event(x);
			            revealMap(WorldMap, FoW);
			        }// if
			        break;

			    case 's':
			        if (rX < MapX - 1 && fuel > 0) {
			            rX++;
			            fuel -= 2.5 - SpaceShip.engineCoef + (10 - (SpaceShip.shipEngineHP / 10));
			            moved = true;
			            int x = rand.nextInt(75) + 1;
			            event(x);
			            revealMap(WorldMap, FoW);
			        }// if
			        break;

			    case 'd':
			        if (rY < MapY - 1 && fuel > 0) {
			            rY++;
			            fuel -= 2.5 - SpaceShip.engineCoef + (10 - (SpaceShip.shipEngineHP / 10));
			            moved = true;
			            int x = rand.nextInt(75) + 1;
			            event(x);
			            revealMap(WorldMap, FoW);
			        }// if
			        break;

			    case 'x':
			    	moved = false;
			        ShowInfo();
			        break;

			    default:
			        System.out.println("Incorrect input");
			}// switch

			if (moved && WorldMap[rX][rY] == planet) {
			    pAction();
			}// if
			
			if (moved && WorldMap[rX][rY] == Station) {
			    stAction();
			}// if
			}// i
			
			revealMap(WorldMap, FoW);
			mapPrint(WorldMap, FoW);
			
			}while(ctrl != "x" && fuel > 0); // do{}while
		}// if...else
				
		return fuel;
	}//rCTRL
	
	
	
	
	
	
	//================= ShowInfo =================// Opens the main menu
	public static void ShowInfo() {
		
		for (int i = 0; i < PlanetGeneration.planetObj.size(); i++) {
            if (PlanetGeneration.planetObj.get(i) != null) {
            	pDisc++;
            }// if
        }// i < PlanetGeneration.planetObj.size()
		
    String[] methodList2 = {
        "W/A/S/D - Move",
        "Scanned planets",
        "Upgrades",
        "Inventory",
        "Missions",
        "Quit"
    };

    while(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(!(false != true))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))))) {
        String method2 = (String) JOptionPane.showInputDialog(
            null,
            "========================================\n"
            + "                       SPACE EXPLORER v" + version + "\n"
            + "========================================\n"
            + "Fuel: " + df1.format(fuel) + "/" + fCap + "             Credits: " + credits +"\n"
            + "Planets discovered: " + pDisc + "\n"
            + "----------------------------------------------------------------------",
            "Space Explorer",
            JOptionPane.QUESTION_MESSAGE,
            null,
            methodList2,
            methodList2[0]
        );

        if (method2 == null || method2.equals("Quit")) {
            JOptionPane.showMessageDialog(null, "Bye!");
            System.exit(0);
        }// if

        switch (method2) {
            case "W/A/S/D - Move":
                rCTRL();
                break;

            case "Scanned planets":
                    PlanetGeneration.select();
                break;

            case "Upgrades":
            	SpaceShip.UpgradesCheck();
            	break;
                
            case "Inventory":
            	SpaceShip.InventoryCheck();
                break;

            case "Missions":
                if(!Missions.isEmpty()) {
                	String str = "";
                	for(int i = 0; i < Missions.size(); i++) {
                		str += "\n------------------------------------------------------------\n";
                		str += Missions.get(i).getName() + " to the station: " + Missions.get(i).getCoordString() + "\nDown: " + (Missions.get(i).getCoord() / 100 - SpaceMap.rX) + " | Right: " + (Missions.get(i).getCoord() % 100 - SpaceMap.rY);	
                	}// i < Missions.size()
                	JOptionPane.showMessageDialog(null, str);
                } else {
                	JOptionPane.showMessageDialog(null, "No mission was taken");
                }// if there is a missions
                break;
        }// switch "method2"
    }// while()
}// ShowInfo
	




	//================= mapPrint =================// Prints the map
	public static void mapPrint(char[][] arr, char[][] fog) {
		System.out.println("\n".repeat(WorldMap.length));		
		System.out.println("--".repeat(WorldMap.length));
		
		 for (int i = 0; i < fog.length; i++) {
		        for (int j = 0; j < fog[i].length; j++) {
		            if (i == rX && j == rY) {
		                System.out.print(Rocket + " ");
		            } else {
		                System.out.print(fog[i][j] + " ");
		                fog[rX][rY] = arr[rX][rY];
		            }
		        }// j < fog[i].length
		        System.out.print("|\n");
		    }// i < fog.length
	    System.out.println("--".repeat(WorldMap.length));	
	}//mapPrint
	
	
	
	
	
	// ========== revealMap ========== // reveals the map
	public static void revealMap(char[][] arr, char[][] fog) {
	    int radius = SpaceShip.scanLVL + 1;
	    for (int i = -radius; i <= radius; i++) {
	        for (int j = -radius; j <= radius; j++) {
	            int x = rX + i;
	            int y = rY + j;
	            if (x >= 0 && x < MapX &&y >= 0 && y < MapY) {
	            fog[x][y] = arr[x][y];
	            }// if
	        }// j <= radius
	    }// i <= radius
	}// revealMap
	
	
	
	
	
	
	//================= VirknesParbaude =================// Checks the input
	public static String VirknesParbaude() {
		System.out.println();
		String dati = scan.next();
			    if (!dati.matches("^[a-zA-Z0-9]*$")) {
			           System.out.println("invalid input");
			    }
			return dati;
	 }//VirknesParbaude
	
	
	
	
	
	//================= pAction =================// Shows planet activities

	public static void pAction() {
	
	    Object[] options = {
	        "Scan",
	        "Mine",
	        "Continue exploration"
	    };
	
	    int selectedPlanet;
	
	    do {
	
	        selectedPlanet = JOptionPane.showOptionDialog(
	            null,
	            "Choose an activity:",
	            "Planet discovered!",
	            JOptionPane.DEFAULT_OPTION,
	            JOptionPane.QUESTION_MESSAGE,
	            null,
	            options,
	            options[0]
	        );
	
	        // Cancel 
	        if (selectedPlanet == -1) {
	            selectedPlanet = 2;
	        }
	
	        // planet scan
	        if (selectedPlanet == 0) {
	            switch (SpaceShip.scanLVL) {
	                case 0:JOptionPane.showMessageDialog(null, "Buy a scanner first!","Warning",
	                    							  JOptionPane.WARNING_MESSAGE);break;
	                default: PlanetGeneration.pg(WorldMap, rX, rY);break;
	            }// switch "SpaceShip.scanLVL"
	        }// if selectedPlanet == 0
	
	     // planet mine
	        else if (selectedPlanet == 1) {

	            if (!SpaceShip.hasDrill) {
	                JOptionPane.showMessageDialog(null, "Buy a drill first!", "Warning",JOptionPane.WARNING_MESSAGE);

	            } else if (SpaceShip.scanLVL != 2) {
	                JOptionPane.showMessageDialog(null, "Scan the planet first!", "Warning",JOptionPane.WARNING_MESSAGE);

	            } else {

	                int index = (rX * 100) + rY;

	                if (PlanetGeneration.planetObj == null || index < 0 || PlanetGeneration.planetObj.get(index) == null) {

	                    JOptionPane.showMessageDialog(null, "Planet not scanned!", "Not mining", JOptionPane.WARNING_MESSAGE);

	                } else {
	                    PlanetGeneration.Mine(PlanetGeneration.planetObj.get(index).resources);
	                }
	            }
	        }
	
	        // CONTINUE EXPLORATION
	        else if (selectedPlanet == 2) {
	
	            //JOptionPane.showMessageDialog(null, "Continuing exploration...");
	        }
	    } while (selectedPlanet != 2);
	
	}// pAction

	
	
	
	
	//================= stAction =================// Shows station activities
	public static void stAction() {
	    Object[] options = {"Visit station", "Continue exploration"};

	    int selectedStation = JOptionPane.showOptionDialog(
	        null,
	        "What would you like to do?",
	        "You've arrived to the station!",
	        JOptionPane.DEFAULT_OPTION,
	        JOptionPane.QUESTION_MESSAGE,
	        null,
	        options,
	        options[0]
	    );

	    if (selectedStation == 0) {
	        StationClass.sg(WorldMap, rX, rY);
	    } else if (selectedStation == 1) {
	        JOptionPane.showMessageDialog(null, "Continuing exploration...");
	    }// if...else if()
	}//stAction
	
	
	
	// ========== event ========== // Generates a random event if you're lucky enough
	private static void event(int x) {
		if(x == 1 && WorldMap[rX][rY] == Bstar || x == 1 && WorldMap[rX][rY] == star || x == 1 && WorldMap[rX][rY] == ' ') {
			Random rand = new Random();
			x = rand.nextInt(2) + 1;
			
			switch(x) {
			case 1:
				String asteroid;
				String[] option = {"Fly through the field", "Try to avoid the asteroids"};
				asteroid = (String) JOptionPane.showInputDialog(null, "You got in an asteroid field!", "Warning", JOptionPane.WARNING_MESSAGE, null, option, option[0]);
				
				if(asteroid.equals("Fly through the field")) {
					int x1 = rand.nextInt(3);
					switch(x1) {
					default: JOptionPane.showMessageDialog(null, "Success!"); break;
					case 1: JOptionPane.showMessageDialog(null, "Fail! The engine was damaged!","Failure!", JOptionPane.PLAIN_MESSAGE); SpaceShip.shipEngineHP -= (15 - ((SpaceShip.haulDefCoef) / 100 * 15)); break;
					}// switch "x1"
				} else {
					int x1 = rand.nextInt(3);
					switch(x1) {
					default: JOptionPane.showMessageDialog(null, "You succesfully passed the asteroids!"); break;
					case 1: JOptionPane.showMessageDialog(null, "Fail! The chosen route was to long!","Failure!", JOptionPane.PLAIN_MESSAGE); fuel -= (50 - ((SpaceShip.engineCoef) / 100 * 15)); break;
					}// switch "x1"
				}// if...else
				break;
			case 2:
				if(SpaceShip.Passangers >= 1) {
					JOptionPane.showMessageDialog(null, (rand.nextInt((int) Math.floor(5)) + 1) + " passangers died because of the space garbage collision");
					if(SpaceShip.Passangers <= 0) {
						SpaceShip.Passangers = 0;
					}// to not to get a negati e value
				}// if pQuan >= 1
				
				break;
			}// switch "x"
		}// if
	}// event
	
}//class