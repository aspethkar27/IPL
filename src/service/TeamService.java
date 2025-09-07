package service;
import java.util.Scanner;

import entity.Team;
import repository.TeamRepository;

public class TeamService {
	public void selectOptions() {
	Scanner sc= new Scanner(System.in);
	System.out.println("Welcome to IPL portal");
	System.out.println("Please select following options-");
	System.out.println("1.Get all team details");
	System.out.println("2.Get team details by short name");
	
	int input=sc.nextInt();
	System.err.println("You have selected option:  "+input);
	
	switch (input) {
	//get all team details
	case 1: {
		System.out.println(TeamRepository.getMIteamDetails());
		System.out.println(TeamRepository.getRCBteamDetails());
		System.out.println(TeamRepository.getCSKteamDetails());
		System.out.println(TeamRepository.getDCteamDetails());
		System.out.println(TeamRepository.getGTteamDetails());
		System.out.println(TeamRepository.getKKRteamDetails());
		System.out.println(TeamRepository.getLSGteamDetails());
		System.out.println(TeamRepository.getPBKSteamDetails());
		System.out.println(TeamRepository.getRRteamDetails());
		System.out.println(TeamRepository.getSRHteamDetails());
		
		break;
		
	}
	case 2: {
		//get team details by shortname
		System.err.println("In case 2");
		System.out.println("Please enter your favourite team's short name: ");
		String teamShortName=sc.next();
		System.err.println("Entered team's short name is: "+ teamShortName);
		getTeamByShortName(teamShortName); //a method
		
		
		break;
	}
	default:
		throw new IllegalArgumentException("Unexpected value: " + input);
	}
	
	}
	private void getTeamByShortName(String shortName) {
		// here we write a code to get team details by short name
		switch (shortName) {
		case "MI": {
			System.err.println("MI team case executed");
			System.out.println(TeamRepository.getMIteamDetails());
			break;
		}

		case "RCB" : {
			System.err.println("RCB team case executed");
			System.out.println(TeamRepository.getRCBteamDetails());
			break;
		}
		
		case "CSK" : {
			System.err.println("CSK team case executed");
			System.out.println(TeamRepository.getCSKteamDetails());
			break;
		}
		
		case "DC" : {
			System.err.println("DC team case executed");
			System.out.println(TeamRepository.getDCteamDetails());
			break;
		}
		
		case "GT" : {
			System.err.println("GT team case executed");
			System.out.println(TeamRepository.getGTteamDetails());
			break;
		}
		
		case "KKR" : {
			System.err.println("KKR team case executed");
			System.out.println(TeamRepository.getKKRteamDetails());
			break;
		}
		
		case "LSG" : {
			System.err.println("LSG team case executed");
			System.out.println(TeamRepository.getLSGteamDetails());
			break;
		}
		
		case "PBKS" : {
			System.err.println("PBKS team case executed");
			System.out.println(TeamRepository.getPBKSteamDetails());
			break;
		}
		
		case "RR" : {
			System.err.println("RR team case executed");
			System.out.println(TeamRepository.getRRteamDetails());
			break;
		}
		
		case "SRH" : {
			System.err.println("SRH team case executed");
			System.out.println(TeamRepository.getSRHteamDetails());
			break;
		}
		
		
		default:
			throw new IllegalArgumentException("Unexpected value: " + shortName);
		}
		
	}
	
}
