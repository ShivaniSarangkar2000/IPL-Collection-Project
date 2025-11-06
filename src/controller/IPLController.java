package controller;

import java.util.List;

import entity.Player;
import service.IPLService;
//Demand service class
public class IPLController {
	public static void main(String[] args) {
		System.out.println("In Controller");
		IPLService iplservice = new IPLService();
//		List<Player> csk = iplservice.getCSKTeam();
//		System.out.println(csk);
		
//		for (Player player : csk) { //ctrl + space +  foreach - iterate over an array or iterable
//			System.out.println(player.getName() + "-->"  + player.getRuns());
//		
//		List<Player> cskbatters = iplservice.getCSKbatters();
//		//System.out.println(cskbatters);
//		for (Player player : cskbatters) {
//			System.out.println(player);
//		}
		List<Player> team = iplservice.getTeam("MI");
		System.out.println(team);
		}
	}

