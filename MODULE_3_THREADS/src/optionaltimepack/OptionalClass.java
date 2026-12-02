package optionaltimepack;

import java.util.Optional;

public class OptionalClass {
	
	public static void main(String[] args) {
		
		
		//create optional object from a string
		
		Optional<String>ofc= Optional.of("Luminar Technolab");
		
		//create an empty optional object
		Optional<String>nothing=Optional.empty();
		
		//isPresent method: check if the optional object is empty or not
		
		System.out.println("===is present===");
		if(ofc.isPresent()){
			System.out.println("We are at Luminar");
		}
		else {
			System.out.println("No class today");
		}
		
		//orElse(): return the value if not empty else return default value
		
		System.out.println("===orElse===");
		System.out.println(ofc.orElse("value..."));
		System.out.println(nothing.orElse("value..."));
		
		//filter on optional
		
		Optional<String> myName=Optional.of("BINI");
		System.out.println("===filters====");
		System.out.println(myName.filter(g->g.equals("bini")));
		System.out.println(myName.filter(g->g.equals("BINI")));
		System.out.println(myName.filter(g->g.equalsIgnoreCase("bini")));
		System.out.println(nothing.filter(g->g.equals("bini")));
		
		
		
		
	}

}
