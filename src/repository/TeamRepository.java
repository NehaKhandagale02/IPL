package repository;

import entity.Team;

// to store details of the Team class

public class TeamRepository {
	
	
	//this method should return MI team Details
	public static  Team getMITeamDetails() {
		//create object  team - reference var
		Team team = new Team();
		
		// set value
		
		team.setId(101);
		team.setTeamName("Mumbai Indians");
		team.setCaptainName("Hardik Pandya");
		team.setCoachName("Jaywardhan");
		team.setQualified(false);
		team.setnRR(2.3f);
		
		// we want complete details hence we return team bcz objet is non primitive
		return team;
		
		// Add similar methods for remaining 9 teams
		
		
	}
	
	public static Team getRCBTeamDetails() {
		Team team1 = new Team();
		team1.setId(102);
		team1.setTeamName("Royal Challengers Banglore");
		team1.setCaptainName("Virat Kohli");
		team1.setCoachName("ABC");
		team1.setQualified(false);
		team1.setnRR(4.2f);
		
		return team1;
	}
	
	
	public static Team getCSKTeamDetails() {
		
		Team team2 = new Team();
		
		team2.setId(103);
        team2.setTeamName("Chennai Super Kings");
        team2.setCaptainName("MS Dhoni");
        team2.setCoachName("Stephen Fleming");
        team2.setQualified(true);
        team2.setnRR(3.1f);
        
        return team2;
		
		
	}
	
	
	public static Team getKNRTeamDetails() {
		
		Team team3 = new Team();
		
		team3.setId(104);
        team3.setTeamName("Kolkata Knight Riders");
        team3.setCaptainName("Shreyas Iyer");
        team3.setCoachName("Chandrakant Pandit");
        team3.setQualified(true);
        team3.setnRR(2.9f);
        
        return team3;
		
	}	
	
	
	public static Team getSHTeamDetails() {
		
		Team team4 = new Team();
		
		team4.setId(105);
        team4.setTeamName("Sunrisers Hyderabad");
        team4.setCaptainName("Aiden Markram");
        team4.setCoachName("Brian Lara");
        team4.setQualified(false);
        team4.setnRR(1.7f);
        
        return team4;
		
	}
	
	public static Team getDCTeamDetails() {
		 
		Team team5 = new Team();
		
		team5.setId(106);
        team5.setTeamName("Delhi Capitals");
        team5.setCaptainName("Rishabh Pant");
        team5.setCoachName("Ricky Ponting");
        team5.setQualified(false);
        team5.setnRR(1.8f);
        
        return team5;
	}
	

}
