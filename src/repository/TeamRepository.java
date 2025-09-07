package repository;

import entity.Team;

public class TeamRepository {
	
	//this method should return MI team details
	public static Team getMIteamDetails() { //method ko static banaaya so that object creation is not needed, direct class name se method lo call kar sakte hai from main method in Test class
	Team team= new Team();// return type of this method is non primitve i.e object type
	
	team.setId(101);
	team.setTeamName("Mumbai Indians");
	team.setCaptainName("Hardik Pandya");
	team.setCoachName("Jayawardhane");
	team.setQualified(false);
	team.setnRR(2.3f);
	team.setShortName("MI");
	return team; // object returned	
	}
	
	public static Team getRCBteamDetails() { 
		Team team= new Team();
		
		team.setId(102);
		team.setTeamName("Royal Challengers Bangalore");
		team.setCaptainName("Virat Kohli");
		team.setCoachName("abc");
		team.setQualified(false);
		team.setnRR(4.3f);
		team.setShortName("RCB");
		return team; 
	}
	
	public static Team getCSKteamDetails() { 
		Team team= new Team();
		
		team.setId(103);
		team.setTeamName("Chennai Super Kings");
		team.setCaptainName("Ruturaj Gaikwad");
		team.setCoachName("idli");
		team.setQualified(false);
		team.setnRR(4.5f);
		team.setShortName("CSK");
		return team; 
	}
	
	public static Team getDCteamDetails() { 
		Team team= new Team();
		
		team.setId(104);
		team.setTeamName("Delhi Capitals");
		team.setCaptainName("KL Rahul");
		team.setCoachName("Sunil Shetty");
		team.setQualified(false);
		team.setnRR(4.6f);
		team.setShortName("DC");
		return team; 
	}
	
	public static Team getGTteamDetails() { 
		Team team= new Team();
		
		team.setId(105);
		team.setTeamName("Gujarat Titans");
		team.setCaptainName("Shubhman Gill");
		team.setCoachName("Modi");
		team.setQualified(false);
		team.setnRR(2.4f);
		team.setShortName("GT");
		return team; 
	}
	
	public static Team getKKRteamDetails() { 
		Team team= new Team();
		
		team.setId(106);
		team.setTeamName("Kolkata Knight Riders");
		team.setCaptainName("Ajinkya Rahane");
		team.setCoachName("SRK");
		team.setQualified(false);
		team.setnRR(4.0f);
		team.setShortName("KKR");
		return team; 
	}
	
	public static Team getLSGteamDetails() { 
		Team team= new Team();
		
		team.setId(107);
		team.setTeamName("Lucknow Super Giants");
		team.setCaptainName("Rishab Pant");
		team.setCoachName("Akhtar");
		team.setQualified(false);
		team.setnRR(3.0f);
		team.setShortName("LSG");
		return team; 
	}
	
	public static Team getPBKSteamDetails() { 
		Team team= new Team();
		
		team.setId(108);
		team.setTeamName("Punjab Kings");
		team.setCaptainName("Shreyas Iyer");
		team.setCoachName("Zinta");
		team.setQualified(false);
		team.setnRR(3.6f);
		team.setShortName("PBKS");
		return team; 
	}
	
	public static Team getRRteamDetails() { 
		Team team= new Team();
		
		team.setId(109);
		team.setTeamName("Rajasthan Royals");
		team.setCaptainName("Sanju Samson");
		team.setCoachName("Dal baati");
		team.setQualified(false);
		team.setnRR(3.9f);
		team.setShortName("RR");
		return team; 
	}
	
	public static Team getSRHteamDetails() { 
		Team team= new Team();
		
		team.setId(110);
		team.setTeamName("Sunrisers Hyderabad");
		team.setCaptainName("Aiden Markram");
		team.setCoachName("Biryani");
		team.setQualified(false);
		team.setnRR(8.0f);
		team.setShortName("SRH");
		return team; 
	}

}
