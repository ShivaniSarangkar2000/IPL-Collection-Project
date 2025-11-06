package service;

import java.util.ArrayList;
import java.util.List;

import dao.IPLDao;
import entity.Player;

//Business Logic
//Filter data as per the need
public class IPLService {
	public List<Player> getCSKTeam() {
		System.out.println("In Service");

		IPLDao ipldao = new IPLDao();
		List<Player> csk = ipldao.getCSKTeam();
		return csk;
	}

	public List<Player> getCSKbatters() {
		List<Player> cskbatters = new ArrayList<>();
		List<Player> csk = this.getCSKTeam();

		for (Player player : csk) {
			if (player.getRuns() > 2000) {
				cskbatters.add(player);
			}
		}
		return cskbatters;
	}

	public List<Player> getTeam(String tn) {
		List<Player> team = new ArrayList<>();
		IPLDao ipldao = new IPLDao();

		List<Player> allteams = ipldao.getAllTeams();
		for (Player player : allteams) {
			if (player.getTname().equals(tn))
				team.add(player);
		}
		return team;
	}
}
