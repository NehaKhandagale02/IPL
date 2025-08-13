package service;

import entity.Team;
import repository.TeamRepository;

public class TeamService {
	
	public void printTeamDetails() {
		
		// call getMITeamDetails() method from the TeamRepository class and store the returned object in a variable of type Team
		
	Team team = TeamRepository.getMITeamDetails();
	
	System.out.println(team.getId());
	System.out.println(team.getTeamName());
	System.out.println(team.getCaptainName());
	System.out.println(team.getCoachName());
	System.out.println(team.getnRR());
	System.out.println(team.isQualified());
	System.out.println("------------------------");
	
	
	Team team1 = TeamRepository.getRCBTeamDetails();
	
	System.out.println(team1.getId());
	System.out.println(team1.getTeamName());
	System.out.println(team1.getCaptainName());
	System.out.println(team1.getCoachName());
	System.out.println(team1.getnRR());
	System.out.println(team1.isQualified());
	System.out.println("-------------------------");
	
	
	Team team2 = TeamRepository.getCSKTeamDetails();
	
	System.out.println(team2.getId());
	System.out.println(team2.getTeamName());
	System.out.println(team2.getCaptainName());
	System.out.println(team2.getCoachName());
	System.out.println(team2.getnRR());
	System.out.println(team2.isQualified());
	System.out.println("-------------------------");
	
	
	Team team3 = TeamRepository.getKNRTeamDetails();
	
	System.out.println(team3.getId());
	System.out.println(team3.getTeamName());
	System.out.println(team3.getCaptainName());
	System.out.println(team3.getCoachName());
	System.out.println(team3.getnRR());
	System.out.println(team3.isQualified());
	System.out.println("-------------------------");
	
	
	Team team4 = TeamRepository.getSHTeamDetails();
	
	System.out.println(team4.getId());
	System.out.println(team4.getTeamName());
	System.out.println(team4.getCaptainName());
	System.out.println(team4.getCoachName());
	System.out.println(team4.getnRR());
	System.out.println(team4.isQualified());
	System.out.println("-------------------------");
	
	
	Team team5 = TeamRepository.getDCTeamDetails();
	
	System.out.println(team5.getId());
	System.out.println(team5.getTeamName());
	System.out.println(team5.getCaptainName());
	System.out.println(team5.getCoachName());
	System.out.println(team5.getnRR());
	System.out.println(team5.isQualified());
	System.out.println("-------------------------");
	
	}

}
