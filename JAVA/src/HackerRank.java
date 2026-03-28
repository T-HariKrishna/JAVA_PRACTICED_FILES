/*

import java.util.*;

class Student {
    private int id;
    private String name;
    private double cgpa;

    public Student(int id, String name, double cgpa) {
        this.id = id;
        this.name = name;
        this.cgpa = cgpa;
    }

    public int getID() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getCGPA() {
        return cgpa;
    }
}

class Priorities {
    public List<Student> getStudents(List<String> events) {
        PriorityQueue<Student> queue = new PriorityQueue<>(new Comparator<Student>() {
            public int compare(Student s1, Student s2) {
                if (Double.compare(s2.getCGPA(), s1.getCGPA()) != 0) {
                    return Double.compare(s2.getCGPA(), s1.getCGPA());
                } else if (!s1.getName().equals(s2.getName())) {
                    return s1.getName().compareTo(s2.getName());
                } else {
                    return Integer.compare(s1.getID(), s2.getID());
                }
            }
        });

        for (String event : events) {
            if (event.startsWith("ENTER")) {
                String[] parts = event.split(" ");
                String name = parts[1];
                double cgpa = Double.parseDouble(parts[2]);
                int id = Integer.parseInt(parts[3]);
                queue.add(new Student(id, name, cgpa));
            } else if (event.equals("SERVED")) {
                queue.poll();
            }
        }

        List<Student> result = new ArrayList<>();
        while (!queue.isEmpty()) {
        	System.err.println(queue.peek().getName());
            result.add(queue.poll());
        }

        return result;
    }
}

public class HackerRank {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int totalEvents = Integer.parseInt(in.nextLine());
        List<String> events = new ArrayList<>();

        while (totalEvents-- > 0) {
            events.add(in.nextLine());
        }

        Priorities priorities = new Priorities();
        List<Student> students = priorities.getStudents(events);

        if (students.isEmpty()) {
            System.out.println("EMPTY");
        } else {
            for (Student st : students) {
                System.out.println(st.getName());
            }
        }
    }
}


*/

/*

//Duplicate Words-HACKER RANK

import java.util.*;

public class HackerRank {

	public static void main(String[] args) {
       Scanner scan=new Scanner(System.in);
       System.out.print("Enter no. of sentences to take :");
       int n=scan.nextInt();
       scan.nextLine();
       String[] sentences=new String[n];
       for(int i=0;i<n;i++) {
    	   sentences[i]=scan.nextLine();
       }
       
       for(int i=0;i<n;i++) {
    	   String[] words=sentences[i].split(" "); 

    	   Set<String> seenLowerCase = new LinkedHashSet<String>();
    	   List<String> result = new ArrayList<String>();
    	   
    	   for(int j=0;j<words.length;j++) {
    		   if(!seenLowerCase.contains(words[j].toLowerCase())) {
        		   seenLowerCase.add(words[j].toLowerCase());
        		   result.add(words[j]);
        	   }
    	   }
    	   
    	   System.out.println(String.join(" " ,result));

       }
       
       
    }

}



*/





import java.util.*;

public class HackerRank {
	private static final int[] dx = { -1, 0, 1, 0 };
	private static final int[] dy = { 0, 1, 0, -1 };

	public int coronavirus(int[][] grid) {
		int m=grid.length, n=grid[0].length;
		int totalWalls = 0;
		while (true) {
			boolean[][] visited = new boolean[m][n];
			List<Set<Integer>> regions = new ArrayList<>();
			List<Set<Integer>> borders = new ArrayList<>();
			List<Integer> walls = new ArrayList<>();

			for (int i = 0; i < m; i++)
				for (int j = 0; j < n; j++)
					if (grid[i][j] == 1 && !visited[i][j])
						collect(grid, visited, i, j, regions, borders, walls, m, n);

			if (regions.isEmpty())
				break;

			int idx = 0;
			for (int i = 1; i < borders.size(); i++)
				if (borders.get(i).size() > borders.get(idx).size())
					idx = i;

			totalWalls += walls.get(idx);
			for (int pos : regions.get(idx))
				grid[pos / n][pos % n] = -1;
			for (int i = 0; i < regions.size(); i++)
				if (i != idx)
					for (int pos : borders.get(i))
						grid[pos / n][pos % n] = 1;
		}
		return totalWalls;
	}

	private void collect(int[][] grid, boolean[][] vis, int x, int y, List<Set<Integer>> regs, List<Set<Integer>> bords,
			List<Integer> walls, int m, int n) {
		Set<Integer> reg = new HashSet<>(), bord = new HashSet<>();
		int[] wall = new int[1];
		dfs(grid, vis, x, y, reg, bord, wall, m, n);
		regs.add(reg);
		bords.add(bord);
		walls.add(wall[0]);
	}

	private void dfs(int[][] g, boolean[][] vis, int x, int y, Set<Integer> reg, Set<Integer> bord, int[] wall, int m,
			int n) {
		vis[x][y] = true;
		reg.add(x * n + y);
		for (int d = 0; d < 4; d++) {
			int nx = x + dx[d], ny = y + dy[d];
			if (nx >= 0 && ny >= 0 && nx < m && ny < n) {
				if (g[nx][ny] == 0) {
					wall[0]++;
					bord.add(nx * n + ny);
				} else if (g[nx][ny] == 1 && !vis[nx][ny])
					dfs(g, vis, nx, ny, reg, bord, wall, m, n);
			}
		}
	}

	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows: ");
        int m = sc.nextInt();
        System.out.print("Enter columns: ");
        int n = sc.nextInt();
        int[][] grid = new int[m][n];
        System.out.println("Enter grid values (only 0 and 1):");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                grid[i][j] = sc.nextInt();
            }
        }
		HackerRank sol = new HackerRank();
		int result = sol.coronavirus(grid);
		System.out.println("Total walls built: " + result);
	}
}


















/*

import java.util.*;

class Region {
   public Set<Integer> infected = new HashSet<>();
  public Set<Integer> noninfected = new HashSet<>();
  public int wallsRequired = 0;
}
class HackerRank {
  public int containVirus(int[][] isInfected) {
    final int m = isInfected.length;
    final int n = isInfected[0].length;
    int ans = 0;

    while (true) {
      List<Region> regions = new ArrayList<>();
      boolean[][] seen = new boolean[m][n];

      for (int i = 0; i < m; ++i) {
        for (int j = 0; j < n; ++j) {
          if (isInfected[i][j] == 1 && !seen[i][j]) {
            Region region = new Region();
            dfs(isInfected, i, j, region, seen);
            if (!region.noninfected.isEmpty())
              regions.add(region);
          }
        }
      }
      if (regions.isEmpty())
        break;
      Collections.sort(regions, (a, b) -> a.noninfected.size() - b.noninfected.size());

     Region mostInfectedRegion = regions.get(regions.size() - 1);
      regions.remove(regions.size() - 1);
      ans += mostInfectedRegion.wallsRequired;

      for (final int neighbor : mostInfectedRegion.infected) {
        final int i = neighbor / n;
        final int j = neighbor % n;
       isInfected[i][j] = 2;
      }

      for (final Region region : regions)
        for (final int neighbor : region.noninfected) {
          final int i = neighbor / n;
          final int j = neighbor % n;
          isInfected[i][j] = 1;
        }
    }
    return ans;
  }
  private void dfs(int[][] isInfected, int i, int j, Region region, boolean[][] seen) {
    if (i < 0 || i == isInfected.length || j < 0 || j == isInfected[0].length)
      return;
    if (seen[i][j] || isInfected[i][j] == 2)
      return;
    if (isInfected[i][j] == 0) {
      region.noninfected.add(i * isInfected[0].length + j);
      ++region.wallsRequired;
      return;
    }
    seen[i][j] = true;
    region.infected.add(i * isInfected[0].length + j);
    dfs(isInfected, i + 1, j, region, seen);
    dfs(isInfected, i - 1, j, region, seen);
    dfs(isInfected, i, j + 1, region, seen);
    dfs(isInfected, i, j - 1, region, seen);
  }
  
  
  
  public static void main(String[] args) {

	int[][] grid = {
		    {1, 1, 1},
		    {1, 0, 1},
		    {1, 1,  1}
		};
	HackerRank sol = new HackerRank();
	int result = sol.containVirus(grid);
	System.out.println("Total walls built: " + result);
  }
  
  
}

*/
