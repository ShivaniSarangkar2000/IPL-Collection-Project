package dao;

import java.util.ArrayList;
import java.util.List;

import entity.Player;

public class IPLDao {

	public List<Player> getCSKTeam() {

		System.out.println("In Dao");

		List<Player> csk = new ArrayList<>();

		csk.add(new Player(7, "M S Dhoni", 5423, 10, "CSK"));
		csk.add(new Player(8, "Ravindra Jadeja", 3238, 168, "CSK"));
		csk.add(new Player(25, "Shivam Dubey", 1803, 5, "CSK"));
		csk.add(new Player(35, "Noor Ahmad", 2342, 44, "CSK"));
		csk.add(new Player(81, "Matheesha Pathirana", 5678, 64, "CSK"));
		csk.add(new Player(88, "Devon Conway", 4683, 0, "CSK"));
		csk.add(new Player(99, "Ravichandra Ashwin", 7000, 185, "CSK"));
		csk.add(new Player(17, "Rachin Ravindra", 8433, 230, "CSK"));
		csk.add(new Player(27, "Sam Curran", 54393, 423, "CSK"));
		csk.add(new Player(11, "Ayush Mhatre", 2000, 829, "CSK"));
		csk.add(new Player(57, "Deepak Hooda", 903, 22, "CSK"));

		return csk;
	}

	public List<Player> getAllTeams() {
		
		List<Player> allteams = new ArrayList();
		allteams.add(new Player(7, "M S Dhoni", 5423, 10, "MI"));
		allteams.add(new Player(8, "Ravindra Jadeja", 3238, 168, "MI"));
		allteams.add(new Player(25, "Shivam Dubey", 1803, 5, "MI"));
		allteams.add(new Player(35, "Noor Ahmad", 2342, 44, "CSK"));
		allteams.add(new Player(81, "Matheesha Pathirana", 5678, 64, "MI"));
		allteams.add(new Player(88, "Devon Conway", 4683, 0, "MI"));
		allteams.add(new Player(99, "Ravichandra Ashwin", 7000, 185, "MI"));
		allteams.add(new Player(17, "Rachin Ravindra", 8433, 230, "MI"));
		allteams.add(new Player(27, "Sam Curran", 54393, 423, "MI"));
		allteams.add(new Player(11, "Ayush Mhatre", 2000, 829, "MI"));
		allteams.add(new Player(57, "Deepak Hooda", 903, 22, "MI"));
		
		
		allteams.add(new Player(7, "M S Dhoni", 5423, 10, "MI"));
		allteams.add(new Player(8, "Ravindra Jadeja", 3238, 168, "MI"));
		allteams.add(new Player(25, "Shivam Dubey", 1803, 5, "MI"));
		allteams.add(new Player(35, "Noor Ahmad", 2342, 44, "CSK"));
		allteams.add(new Player(81, "Matheesha Pathirana", 5678, 64, "MI"));
		allteams.add(new Player(88, "Devon Conway", 4683, 0, "MI"));
		allteams.add(new Player(99, "Ravichandra Ashwin", 7000, 185, "MI"));
		allteams.add(new Player(17, "Rachin Ravindra", 8433, 230, "MI"));
		allteams.add(new Player(27, "Sam Curran", 54393, 423, "MI"));
		allteams.add(new Player(11, "Ayush Mhatre", 2000, 829, "MI"));
		allteams.add(new Player(57, "Deepak Hooda", 903, 22, "MI"));
		
		allteams.add(new Player(7, "M S Dhoni", 5423, 10, "MI"));
		allteams.add(new Player(8, "Ravindra Jadeja", 3238, 168, "MI"));
		allteams.add(new Player(25, "Shivam Dubey", 1803, 5, "MI"));
		allteams.add(new Player(35, "Noor Ahmad", 2342, 44, "CSK"));
		allteams.add(new Player(81, "Matheesha Pathirana", 5678, 64, "MI"));
		allteams.add(new Player(88, "Devon Conway", 4683, 0, "MI"));
		allteams.add(new Player(99, "Ravichandra Ashwin", 7000, 185, "MI"));
		allteams.add(new Player(17, "Rachin Ravindra", 8433, 230, "MI"));
		allteams.add(new Player(27, "Sam Curran", 54393, 423, "MI"));
		allteams.add(new Player(11, "Ayush Mhatre", 2000, 829, "MI"));
		allteams.add(new Player(57, "Deepak Hooda", 903, 22, "MI"));
		
		allteams.add(new Player(7, "M S Dhoni", 5423, 10, "MI"));
		allteams.add(new Player(8, "Ravindra Jadeja", 3238, 168, "MI"));
		allteams.add(new Player(25, "Shivam Dubey", 1803, 5, "MI"));
		allteams.add(new Player(35, "Noor Ahmad", 2342, 44, "CSK"));
		allteams.add(new Player(81, "Matheesha Pathirana", 5678, 64, "MI"));
		allteams.add(new Player(88, "Devon Conway", 4683, 0, "MI"));
		allteams.add(new Player(99, "Ravichandra Ashwin", 7000, 185, "MI"));
		allteams.add(new Player(17, "Rachin Ravindra", 8433, 230, "MI"));
		allteams.add(new Player(27, "Sam Curran", 54393, 423, "MI"));
		allteams.add(new Player(11, "Ayush Mhatre", 2000, 829, "MI"));
		allteams.add(new Player(57, "Deepak Hooda", 903, 22, "MI"));
		
		allteams.add(new Player(7, "M S Dhoni", 5423, 10, "MI"));
		allteams.add(new Player(8, "Ravindra Jadeja", 3238, 168, "MI"));
		allteams.add(new Player(25, "Shivam Dubey", 1803, 5, "MI"));
		allteams.add(new Player(35, "Noor Ahmad", 2342, 44, "CSK"));
		allteams.add(new Player(81, "Matheesha Pathirana", 5678, 64, "MI"));
		allteams.add(new Player(88, "Devon Conway", 4683, 0, "MI"));
		allteams.add(new Player(99, "Ravichandra Ashwin", 7000, 185, "MI"));
		allteams.add(new Player(17, "Rachin Ravindra", 8433, 230, "MI"));
		allteams.add(new Player(27, "Sam Curran", 54393, 423, "MI"));
		allteams.add(new Player(11, "Ayush Mhatre", 2000, 829, "MI"));
		allteams.add(new Player(57, "Deepak Hooda", 903, 22, "MI"));
		
		allteams.add(new Player(7, "M S Dhoni", 5423, 10, "MI"));
		allteams.add(new Player(8, "Ravindra Jadeja", 3238, 168, "MI"));
		allteams.add(new Player(25, "Shivam Dubey", 1803, 5, "MI"));
		allteams.add(new Player(35, "Noor Ahmad", 2342, 44, "CSK"));
		allteams.add(new Player(81, "Matheesha Pathirana", 5678, 64, "MI"));
		allteams.add(new Player(88, "Devon Conway", 4683, 0, "MI"));
		allteams.add(new Player(99, "Ravichandra Ashwin", 7000, 185, "MI"));
		allteams.add(new Player(17, "Rachin Ravindra", 8433, 230, "MI"));
		allteams.add(new Player(27, "Sam Curran", 54393, 423, "MI"));
		allteams.add(new Player(11, "Ayush Mhatre", 2000, 829, "MI"));
		allteams.add(new Player(57, "Deepak Hooda", 903, 22, "MI"));
		
		allteams.add(new Player(7, "M S Dhoni", 5423, 10, "MI"));
		allteams.add(new Player(8, "Ravindra Jadeja", 3238, 168, "MI"));
		allteams.add(new Player(25, "Shivam Dubey", 1803, 5, "MI"));
		allteams.add(new Player(35, "Noor Ahmad", 2342, 44, "CSK"));
		allteams.add(new Player(81, "Matheesha Pathirana", 5678, 64, "MI"));
		allteams.add(new Player(88, "Devon Conway", 4683, 0, "MI"));
		allteams.add(new Player(99, "Ravichandra Ashwin", 7000, 185, "MI"));
		allteams.add(new Player(17, "Rachin Ravindra", 8433, 230, "MI"));
		allteams.add(new Player(27, "Sam Curran", 54393, 423, "MI"));
		allteams.add(new Player(11, "Ayush Mhatre", 2000, 829, "MI"));
		allteams.add(new Player(57, "Deepak Hooda", 903, 22, "MI"));
		
		allteams.add(new Player(7, "M S Dhoni", 5423, 10, "MI"));
		allteams.add(new Player(8, "Ravindra Jadeja", 3238, 168, "MI"));
		allteams.add(new Player(25, "Shivam Dubey", 1803, 5, "MI"));
		allteams.add(new Player(35, "Noor Ahmad", 2342, 44, "CSK"));
		allteams.add(new Player(81, "Matheesha Pathirana", 5678, 64, "MI"));
		allteams.add(new Player(88, "Devon Conway", 4683, 0, "MI"));
		allteams.add(new Player(99, "Ravichandra Ashwin", 7000, 185, "MI"));
		allteams.add(new Player(17, "Rachin Ravindra", 8433, 230, "MI"));
		allteams.add(new Player(27, "Sam Curran", 54393, 423, "MI"));
		allteams.add(new Player(11, "Ayush Mhatre", 2000, 829, "MI"));
		allteams.add(new Player(57, "Deepak Hooda", 903, 22, "MI"));
		
		allteams.add(new Player(7, "M S Dhoni", 5423, 10, "MI"));
		allteams.add(new Player(8, "Ravindra Jadeja", 3238, 168, "MI"));
		allteams.add(new Player(25, "Shivam Dubey", 1803, 5, "MI"));
		allteams.add(new Player(35, "Noor Ahmad", 2342, 44, "CSK"));
		allteams.add(new Player(81, "Matheesha Pathirana", 5678, 64, "MI"));
		allteams.add(new Player(88, "Devon Conway", 4683, 0, "MI"));
		allteams.add(new Player(99, "Ravichandra Ashwin", 7000, 185, "MI"));
		allteams.add(new Player(17, "Rachin Ravindra", 8433, 230, "MI"));
		allteams.add(new Player(27, "Sam Curran", 54393, 423, "MI"));
		allteams.add(new Player(11, "Ayush Mhatre", 2000, 829, "MI"));
		allteams.add(new Player(57, "Deepak Hooda", 903, 22, "MI"));
		
		return allteams;
	}

}
