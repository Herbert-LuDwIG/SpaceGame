package Game;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Random;

import javax.swing.JOptionPane;



public class PlanetGeneration {

	// ========== Attributes ========== //
	static ArrayList<String> planetsName = new ArrayList<>();
	static ArrayList<String> MoonName = new ArrayList<>();
	static ArrayList<PlanetGeneration>  planetObj = new ArrayList<>();
	private String pNameObj, pTypeObj, pRotObj, pWeatherObj;
	private int pMoonQuanObj, id;
	private String pRingObj, pSizeObj;
	public static ArrayList<String> moons = new ArrayList<>();
	public Object[] resources;
	
	
	
	
	// ========== PlanetGeneration constructor ========== // New planet generation without moon/-s and resources
	PlanetGeneration(String name, String type, String size, String rings, String rotation, int moons, String weather, int ajdi){
		pNameObj = name;
		pTypeObj = type;
		pSizeObj = size;
		pRingObj = rings;
		pRotObj = rotation;
		pMoonQuanObj = moons;
		pWeatherObj = weather;
		id = ajdi;
	}// PlanetGeneration constructor
	
	
	// ========== PlanetGeneration constructor ========== // New planet generation with moon/-s and resources
	PlanetGeneration(String name, String type, String size, String rings, String rotation, int moons, String weather, int ajdi, Object[] arr){
		pNameObj = name;
		pTypeObj = type;
		pSizeObj = size;
		pRingObj = rings;
		pRotObj = rotation;
		pMoonQuanObj = moons;
		pWeatherObj = weather;
		id = ajdi;
		resources = arr;
	}// PlanetGeneration constructor
	
	
	
	
		
	// ========== loadPlanets ========== //
	public static void loadPlanets() {

	    try (InputStream is = PlanetGeneration.class.getResourceAsStream("/resources_names/pName.txt")) {

	        if (is == null) {
	           
	            return;
	        }// if

	        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {

	            String line;

	            while ((line = br.readLine()) != null) {
	                if (!line.isBlank()) {
	                	planetsName.add(line.trim());
	                }// if
	            }// while
	        }// try

	        

	    } catch (IOException e) {
	        e.printStackTrace();
	    }// catch
	}// loadPlanets

    
	
	
	
	// ========== loadMoons ========== // 
	public static void loadMoons() {

	    try (InputStream is = PlanetGeneration.class.getResourceAsStream("/resources_names/pMoonName.txt")) {

	        if (is == null) {
	           
	            return;
	        }// if

	        try (BufferedReader br = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))) {

	            String line;
	            while ((line = br.readLine()) != null) {
	                if (!line.isBlank()) {
	                	MoonName.add(line.trim());
	                }// if
	            }// while
	        }// try

	    } catch (IOException e) {
	        e.printStackTrace();
	    }// catch
	}// loadMoons
	
	
	
	
	// ========== emptyAnArrays ========== // Make an array to fill it with planets 
    public static void emptyAnArrays() {
    	
    	if (planetObj.isEmpty()) {
	        for (int i2 = 0; i2 < SpaceMap.maximum; i2++) {
	            planetObj.add(null);
	        }// i
	    }// if
    	
    	
    	if (moons.isEmpty()) {
	        for (int i2 = 0; i2 < SpaceMap.maximum; i2++) {
	            moons.add(null);
	        }// i
	    }// if
    	
    	for(int i2 = 0; i2 < SpaceMap.maximum; i2++) {
			 StationClass.StationObj.add(null);
		 }// i2
    }// emptyAnArrays
    
    
    
    // ========== pg ========== //
    public static void pg(char[][] arr, int i, int j) {
    	int pID = (i*100)+j, moonsP;
    	String weatherP, sizePlanet;    	
    	
    	if (planetsName.isEmpty()) {
    	    JOptionPane.showMessageDialog(null,"No planets loaded! Check pName.txt");
    	    return;
    	}// if .isEmpty()
    	
    	String[] pType2     = {"Terrestrial planet", "Gas giant", "Ice giant", "Gas dwarf", "Dwarf planet"};
		String[] pRings2    = {"No rings", "Has rings"};
		String[] pRotation2 = {"Fast rotation", "Moderate rotation", "Slow rotation"};
		String[] pWeather2  = {"Extremely cold", "Strong winds", "Storm", "Winds", "No winds and storm", "No storm", "Temperate temperature", "Extremely hot"};
		String[] minerals 	= {"Chalcopyrite", "Chamosite", "Esperite", "Hydroxyapatite", "Langbeinite", "Stannite"};
	    if (arr[i][j] == SpaceMap.planet && planetObj.get(pID) == null && SpaceShip.scanLVL == 1) {  // if scanner's lvl is 1
		  
				Random rand = new Random();
				JOptionPane.showMessageDialog(null, "Scanning planet...");
        		int r = rand.nextInt(planetsName.size());
					 
						  int r1 = rand.nextInt(pType2.length);
						  int r2;
					      if(pType2[r1].equals("Terrestrial planet")) {
					    	   r2 = rand.nextInt(8500)+4500;
					    	  sizePlanet = r2 + " km";
					    	  
					      } else if(pType2[r1].equals("Gas dwarf")) {
					    	   r2 = rand.nextInt(14000)+10800;
					    	  sizePlanet = r2 + " km";
					    	 
					      } else if(pType2[r1].equals("Dwarf planet")){
					    	   r2 = rand.nextInt(1450)+950;
					    	  sizePlanet = r2 + " km";
					    	 
					      }	else {
					    	   r2 = rand.nextInt(93500)+49500;
					    	  sizePlanet = r2 + " km";
					    	  
					      }
					    
					    //planet rings  
					      int r3 = rand.nextInt(pRings2.length);
					     // pRings.add(pRings2[r3]);
					     
					      
					    //planet rotation  
					      int r4 = rand.nextInt(pRotation2.length);
					     // pRotation.add(pRotation2[r4]);
					        
					      
					    //planet moons  
					      int r5 = rand.nextInt(4);
					      moonsP = r5;
					      
					      
					    //planet weather
					      if(pType2[r1].equals("Ice giant")) {
					      int r6 = rand.nextInt(pWeather2.length-3)+1;
					      weatherP = pWeather2[r6] + ", " + pWeather2[0];
					      
					      } else {	
					      int r6 = rand.nextInt(pWeather2.length);
					      weatherP = pWeather2[r6];
						  
					      }// if .equals("Ice giant")				    
					      
					      PlanetGeneration planet = new PlanetGeneration(planetsName.get(r), pType2[r1], sizePlanet, pRings2[r3], pRotation2[r4], moonsP, weatherP, pID);
					      planetObj.set(pID, planet);
					      showInfo(pID);
					      
					// scanLVL = 0      
				  } else if (arr[i][j] == SpaceMap.planet && planetObj.get(pID) == null && SpaceShip.scanLVL == 0) { // if scanner's lvl is 0
					  JOptionPane.showMessageDialog(null, "Planet scanner is needed!");
					  return;
					 // scanLVL = 2   
				  } else if(arr[i][j] == SpaceMap.planet && planetObj.get(pID) == null && SpaceShip.scanLVL == 2) { // if scanner's lvl is 2 && planet hasn't been generated
					  
						JOptionPane.showMessageDialog(null, "Scanning planet...");
						Random rand = new Random();
				        
		        		int r = rand.nextInt(planetsName.size());
							 
								  int r1 = rand.nextInt(pType2.length);
								  int r2;
								  
							      if(pType2[r1].equals("Terrestrial planet")) {
							    	   r2 = rand.nextInt(8500)+4500;
							    	  sizePlanet = r2 + " km";
							    	  
							      } else if(pType2[r1].equals("Gas dwarf")) {
							    	   r2 = rand.nextInt(14000)+10800;
							    	  sizePlanet = r2 + " km";
							    	 
							      } else if(pType2[r1].equals("Dwarf planet")){
							    	   r2 = rand.nextInt(1450)+950;
							    	  sizePlanet = r2 + " km";
							    	 
							      }	else {
							    	   r2 = rand.nextInt(93500)+49500;
							    	  sizePlanet = r2 + " km";
							    	  
							      }// if...else if...else if...else
							    
							    //planet rings  
							      int r3 = rand.nextInt(pRings2.length);
							     // pRings.add(pRings2[r3]);
							     
							      
							    //planet rotation  
							      int r4 = rand.nextInt(pRotation2.length);
							        
							      
							    //planet moons  
							      int r5 = rand.nextInt(4);
							      moonsP = r5;
							      
							      
							      
							    //planet weather
							      if(pType2[r1].equals("Ice giant")) {
							    	  
							      int r6 = rand.nextInt(pWeather2.length-3)+1;
							      weatherP = pWeather2[r6] + ", " + pWeather2[0];
							      
							      } else {	
							      int r6 = rand.nextInt(pWeather2.length);
							      weatherP = pWeather2[r6];
								  
							      }// if .equals("Ice giant")
							      
							    //---------------------------------------------------
							        String[] mColor = {"Gray", "Blue", "Red", "Yellow", "Purple", "Gray and Red gradients", "Gray and Blue gradients", "Gray and Yellow gradients", "Gray and Purple gradients", 
											  "Red and Blue gradients", "Red and Yellow gradients", "Red and Purple gradients",
											  "Yellow and Blue gradients", "Yellow and Purple gradients", 
											  "Blue and Purple gradient"};
							        String[] mShape = {"Sphere", "Elongated"};
							        Object[] arr2 = new Object[rand.nextInt(3) + 1];
							        String moon = "";
							        for (int i2 = 0; i2 < moonsP; i2++) {
							        	 moon += "--------------------------------\n";
							             moon += "Moon name: " + (MoonName.get(rand.nextInt(MoonName.size()))) + "\n";
							             moon += "Color of the moon: " + (mColor[rand.nextInt(mColor.length)]) + "\n";
							             moon += "Shape of the moon:" + (mShape[rand.nextInt(mShape.length)]) + "\n";
							             moon += "Moon's diameter: " + (rand.nextInt(5500) + 1) + " km\n";							               
							        }// i2   
							      moons.set(pID, moon);
							   // mineral generation
							      for(int i3 = 0; i3 < arr2.length; i3++) {
							    	   Minerals min = new Minerals(minerals[rand.nextInt(minerals.length)]);
							    	   arr2[i3] = min; 
							      }// i3
							      
							      PlanetGeneration planet = new PlanetGeneration(planetsName.get(r), pType2[r1], sizePlanet, pRings2[r3], pRotation2[r4], moonsP, weatherP, pID, arr2);
							      planetObj.set(pID, planet);
							      showInfo(pID);
					
					  
							      
						  } else if(arr[i][j] == SpaceMap.planet && planetObj.get(pID) != null && moons.get(pID) == null && SpaceShip.scanLVL == 2){ // if scanner's lvl is 2 && player scans discovered planet which have been scanned with lvl 1 scanner
							  JOptionPane.showMessageDialog(null, "Scanning for any new objects...");
							  PlanetGeneration planet = planetObj.get(pID);
								Random rand = new Random();
								Object[] arr2 = new Object[rand.nextInt(3) + 1];
								String[] mColor = {"Gray", "Blue", "Red", "Yellow", "Purple", "Gray and Red gradients", "Gray and Blue gradients", "Gray and Yellow gradients", "Gray and Purple gradients", 
										  "Red and Blue gradients", "Red and Yellow gradients", "Red and Purple gradients",
										  "Yellow and Blue gradients", "Yellow and Purple gradients", 
										  "Blue and Purple gradient"};
						        String[] mShape = {"Sphere", "Elongated"};
						        String moon = "";
						        // moon generation
						        for (int i2 = 0; i2 < planetObj.get((i * 100) + j).pMoonQuanObj; i2++) { // (while less than planet's moon quantity)
						        	 moon += "--------------------------------\n";
						             moon += "Moon name: " + (MoonName.get(rand.nextInt(MoonName.size()))) + "\n";
						             moon += "Color of the moon: " + (mColor[rand.nextInt(mColor.length)]) + "\n";
						             moon += "Shape of the moon:" + (mShape[rand.nextInt(mShape.length)]) + "\n";
						             moon += "Moon's diameter: " + (rand.nextInt(5500) + 1) + " km\n";							               
						        }// i2 < planetObj.get((i * 100) + j).pMoonQuanObj   
						      moons.set(pID, moon);
						   // mineral generation
						      for(int i3 = 0; i3 < arr2.length; i3++) {
						    	   Minerals min = new Minerals(minerals[rand.nextInt(minerals.length)]);
						    	   arr2[i3] = min; 
						      }// i3
						      
						      planet.resources = arr2;
						      planetObj.set(pID, planet);
						      showInfo(pID);
							  
						}// if..else
					}//pg

    
    
    
    
    
    
    
    
    
    
    
  // ========== showInfo ========== //
    public static void showInfo(int num) {
    	
    	if(planetObj.get(num).pMoonQuanObj != 0 && moons.get(num) != null && planetObj.get(num).resources.length > 0) {
    		JOptionPane.showMessageDialog(null, "Name: " + planetObj.get(num).pNameObj + 
												"\nType: " + planetObj.get(num).pTypeObj +
												"\nSize: " + planetObj.get(num).pSizeObj + 
												"\nRings: " + planetObj.get(num).pRingObj +
												"\nRotation: " + planetObj.get(num).pRotObj + 
												"\nMoons: " + planetObj.get(num).pMoonQuanObj + 
												"\nWeather: " + planetObj.get(num).pWeatherObj + 
												"\nFounded minerals: " + Minerals.showArray(planetObj.get(num).resources), "Planet scan", JOptionPane.PLAIN_MESSAGE);
    		JOptionPane.showMessageDialog(null, moons.get(num), "Planet moons", JOptionPane.PLAIN_MESSAGE);
    	} else if(planetObj.get(num).resources != null && planetObj.get(num).resources.length > 0){
    		JOptionPane.showMessageDialog(null, "Name: " + planetObj.get(num).pNameObj + 
												"\nType: " + planetObj.get(num).pTypeObj +
												"\nSize: " + planetObj.get(num).pSizeObj + 
												"\nRings: " + planetObj.get(num).pRingObj +
												"\nRotation: " + planetObj.get(num).pRotObj + 
												"\nMoons: " + planetObj.get(num).pMoonQuanObj + 
												"\nWeather: " + planetObj.get(num).pWeatherObj + 
												"\nFounded minerals: " + Minerals.showArray(planetObj.get(num).resources), "Planet scan", JOptionPane.PLAIN_MESSAGE);
    	} else {
    		JOptionPane.showMessageDialog(null, "Name: " + planetObj.get(num).pNameObj + 
    											"\nType: " + planetObj.get(num).pTypeObj +
    											"\nSize: " + planetObj.get(num).pSizeObj + 
    											"\nRings: " + planetObj.get(num).pRingObj +
    											"\nRotation: " + planetObj.get(num).pRotObj + 
    											"\nMoons: " + planetObj.get(num).pMoonQuanObj + 
    											"\nWeather: " + planetObj.get(num).pWeatherObj, "Planet scan", JOptionPane.PLAIN_MESSAGE);
    	}// if...else if...else
    
    }// showInfo
    
    
    
    
    
    
    
    // ========== Mine ========== //
    public static void Mine(Object[] resources) {

    	String str = "Mined resources:\n";
    	Random mineral = new Random();
    	boolean notEnough = false;

    	for (int i = 0; i < resources.length; i++) {

    	    Minerals min = (Minerals) resources[i];

    	    switch (min.mineralName) {

    	        case "Chalcopyrite":
    	            int x = mineral.nextInt(3) + 1;
    	            if ((SpaceShip.Chalcopyrite += x) > SpaceShip.StorageCap) {
    	                SpaceShip.Chalcopyrite = SpaceShip.StorageCap;
    	                notEnough = true;
    	            }
    	            str += "Chalcopyrite " + x + " kg\n";
    	            break;

    	        case "Chamosite":
    	            int x2 = mineral.nextInt(4) + 1;
    	            if ((SpaceShip.Chamosite += x2) > SpaceShip.StorageCap) {
    	                SpaceShip.Chamosite = SpaceShip.StorageCap;
    	                notEnough = true;
    	            }
    	            str += "Chamosite " + x2 + " kg\n";
    	            break;

    	        case "Esperite":
    	            int x3 = mineral.nextInt(1) + 1;
    	            if ((SpaceShip.Esperite += x3) > SpaceShip.StorageCap) {
    	                SpaceShip.Esperite = SpaceShip.StorageCap;
    	                notEnough = true;
    	            }
    	            str += "Esperite " + x3 + " kg\n";
    	            break;

    	        case "Hydroxyapatite":
    	            int x4 = mineral.nextInt(2) + 1;
    	            if ((SpaceShip.Hydroxyapatite += x4) > SpaceShip.StorageCap) {
    	                SpaceShip.Hydroxyapatite = SpaceShip.StorageCap;
    	                notEnough = true;
    	            }
    	            str += "Hydroxyapatite " + x4 + " kg\n";
    	            break;

    	        case "Langbeinite":
    	            int x5 = mineral.nextInt(2) + 1;
    	            if ((SpaceShip.Langbeinite += x5) > SpaceShip.StorageCap) {
    	                SpaceShip.Langbeinite = SpaceShip.StorageCap;
    	                notEnough = true;
    	            }
    	            str += "Langbeinite " + x5 + " kg\n";
    	            break;

    	        case "Stannite":
    	            if ((SpaceShip.Stannite += 1) > SpaceShip.StorageCap) {
    	                SpaceShip.Stannite = SpaceShip.StorageCap;
    	                notEnough = true;
    	            }
    	            str += "Stannite 1 kg\n";
    	            break;
    	    }// switch "min.mineralName"
    	}// i
    	if (notEnough) {
    		str += "Some resources were lost\n";
    	} else {
        JOptionPane.showMessageDialog(null, str, "Resources", JOptionPane.INFORMATION_MESSAGE);
    	}
    }// Mine
    
    
     
    
  // ========== select ========== //
    public static void select() {
        ArrayList<String> SMTH = new ArrayList<>();
        ArrayList<Integer> IDs = new ArrayList<>();

        for (int i = 0; i < planetObj.size(); i++) {
            if (planetObj.get(i) != null) {

                SMTH.add(planetObj.get(i).pNameObj
                    + " i" + (planetObj.get(i).id) / 100
                    + " j" + (planetObj.get(i).id) % 100);

                IDs.add(i);
            }// if
        }// i < planetObj.size()

        if (SMTH.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No scanned planets!");
            return;
        }// if .isEmpty()

        String selected = (String) JOptionPane.showInputDialog(
            null,
            "Which planet will you select?",
            "Planet database",
            JOptionPane.QUESTION_MESSAGE,
            null,
            SMTH.toArray(),
            SMTH.get(0)
        );

        if (selected == null) {
            return;
        }

        int pnum2 = SMTH.indexOf(selected);

        if (pnum2 >= 0) 
            pnum2 = IDs.get(pnum2);
            showInfo(pnum2);
        
    }// select
  }// class