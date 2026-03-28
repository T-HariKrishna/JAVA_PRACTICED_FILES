
import java.util.Arrays;
import java.util.Scanner;

/*


public class DynamicProgramming {

	static int fiboRecursive(int n) {//time complexity is O(2 power n) & space complexity is O(n)

		if (n == 0) {
			return 0;
		}
		if (n == 1 || n == 2) {
			return 1;
		}
		return fiboRecursive(n - 1) + fiboRecursive(n - 2);

	}

	static int fiboMemoization(int n, int[] memo) {//time complexity is O(n) & space complexity is O(n) & O(n) for array and stack space

		if (memo[n] == -1) {
			if (n == 0) {
				memo[n] = 0;
			} else if (n == 1 || n == 2) {
				memo[n] = 1;
			} else {
				memo[n] = fiboMemoization(n - 1, memo) + fiboMemoization(n - 2, memo);
			}
		}
		return memo[n];
	}

	static int fiboTabulation(int n, int[] tabu) {//time complexity is O(n) & space complexity is O(n) only for array

		if (tabu.length == 0`) {

			return tabu[0] = 0;
		}
		if (tabu.length == 1) {
			return tabu[1] = 1;

		}
		
		tabu[0] = 0;
		tabu[1] = 1;
		
		for (int i = 2; i < tabu.length; i++) {
			tabu[i] = tabu[i - 1] + tabu[i - 2];
		}

		return tabu[n];
	}

	static int fiboBestApproach(int n) {//time complexity is O(n)  and O(1)
		
		//by only storing the results of the last two subproblems.
		
		int previous2=0;
		int previous1=1;
		int cur_i=0;
		for(int i=2;i<=n;i++) {
			cur_i=previous1+previous2;
			
			previous2=previous1;
			previous1=cur_i;
		}
		return cur_i;
	}
	
	
	
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);

		
		while(true) {
			
		System.out.println("Enter number");

		int n = scan.nextInt();
		System.out.println("fiboNormal");

		int resNormal = fiboRecursive(n);
		System.err.println(resNormal);

		int memo[] = new int[n + 1];
		Arrays.fill(memo, -1);
		System.out.println("fiboMemoization");
		int resMemoization = fiboMemoization(n, memo);
		System.err.println(resMemoization);

		int tabu[] = new int[n + 1];
		System.out.println("fiboTabulation");
		int resTabulation = fiboTabulation(n, tabu);
		System.err.println(resTabulation);

		System.out.println("fiboBestApproach");
		int resBestApproach = fiboBestApproach(n);
		System.err.println(resBestApproach);
		
		
		
//		scan.close();
		}
	}

}

*/



/*


//frog jump

class DynamicProgramming {
	public static void main(String[] args) {
		int n = 6;
		int[] energy = { 30, 10, 60, 10, 60, 50 };

		int resRecursion = findLessEnergyConsumedPathRecursion(energy, n - 1);
		System.out.println(resRecursion);

		
		int[] memo = new int[n];
		Arrays.fill(memo, -1);
		int resMemoization = findLessEnergyConsumedPathMemoization(energy, n - 1, memo);
		System.out.println(resMemoization);

		
		int resTabulation = findLessEnergyConsumedPathTabulation(energy, n - 1,n);
		System.out.println(resTabulation);
		
		int resOptimized = findLessEnergyConsumedPathOptimized(energy, n - 1);
		System.out.println(resOptimized);
	
	}
	private static int findLessEnergyConsumedPathRecursion(int[] energy, int i) {// recursion time complexity is O(2
																					// power n)
		if (i == 0) {
			return 0;
		}

		if (i == 1) {
			return Math.abs(energy[i] - energy[i - 1]);
		}

		int oneStep = findLessEnergyConsumedPathRecursion(energy, i - 1) + Math.abs(energy[i] - energy[i - 1]);
		int twoStep = findLessEnergyConsumedPathRecursion(energy, i - 2) + Math.abs(energy[i] - energy[i - 2]);

		return Math.min(oneStep, twoStep);
	}

	private static int findLessEnergyConsumedPathMemoization(int[] energy, int i, int[] memo) {

		//time complexity is O(n) & space complexity is O(n) & O(n) for array and stack space
		
		
		if (memo[i] != -1) {
			return memo[i];
		}
		if (i == 0) {
			return 0;
		}

		if (i == 1) {
			return Math.abs(energy[i] - energy[i - 1]);
		}

		int oneStep = findLessEnergyConsumedPathMemoization(energy, i - 1, memo) + Math.abs(energy[i] - energy[i - 1]);
		int twoStep = findLessEnergyConsumedPathMemoization(energy, i - 2, memo) + Math.abs(energy[i] - energy[i - 2]);

		memo[i] = Math.min(oneStep, twoStep);
		return memo[i];
	}

	
	private static int findLessEnergyConsumedPathTabulation(int[] energy, int i,int n) {
		
		//time complexity is O(n) & space complexity is O(n) for array  instead of recursion use normal iterative approach

	    if(i==0) {
	    	return 0;
	    }
	    if(i==1) {
	    	return Math.abs(energy[i]-energy[i-1]);
	    }
	    
	    int[] tabu=new int[n];
	    tabu[0]=0;
	    tabu[1]=Math.abs(energy[1]-energy[0]);	    
	    for (int j = 2; j < tabu.length; j++) {
	    	int oneStep = tabu[j-1] + Math.abs(energy[j] - energy[j - 1]);
			int twoStep = tabu[j-1]+ Math.abs(energy[j] - energy[j - 2]);
			
			tabu[j]=Math.min(oneStep, twoStep);
		}
		return tabu[i];
	}
	
private static int findLessEnergyConsumedPathOptimized(int[] energy, int i) {
		
		//time complexity is O(n) & space complexity is O(n) for array  instead of recursion use normal iterative approach

	    if(i==0) {
	    	return 0;
	    }
	    if(i==1) {
	    	return Math.abs(energy[i]-energy[i-1]);
	    }
	    
	   int current=0;
	    
	    int previous2=0;
	    int previous1=Math.abs(energy[1]-energy[0]);	    
	    for (int j = 2; j <= i; j++) {
	    	int oneStep = previous1+ Math.abs(energy[j] - energy[j - 1]);
			int twoStep = previous2+ Math.abs(energy[j] - energy[j - 2]);
			
			current=Math.min(oneStep, twoStep);
			
			previous1=current;
			previous2=previous1;
		}
		return current ;
	}

}

*/


/*

//frog jump in k jumps


import java.util.Arrays;

class DynamicProgramming {
    public static void main(String[] args) {
        int n = 6;
        int k = 3; // Maximum number of steps you can jump
        int[] energy = {30, 10, 60, 10, 60, 50};
        
        // Recursion
        int resRecursion = findLessEnergyConsumedPathRecursion(energy, n - 1, k);
        System.out.println(resRecursion);

        // Memoization
        int[] memo = new int[n];
        Arrays.fill(memo, -1);
        int resMemoization = findLessEnergyConsumedPathMemoization(energy, n - 1, k, memo);
        System.out.println(resMemoization);

        // Tabulation
        int resTabulation = findLessEnergyConsumedPathTabulation(energy, n, k);
        System.out.println(resTabulation);

        // Optimized space solution
        int resOptimized = findLessEnergyConsumedPathOptimized(energy, n - 1, k);
        System.out.println(resOptimized);
    }

    // Recursion with up to k jumps
    private static int findLessEnergyConsumedPathRecursion(int[] energy, int i, int k) {
        if (i == 0) {
            return 0;
        }

        int minEnergy = Integer.MAX_VALUE;
        // Try all jumps from i-k to i-1
        for (int j = 1; j <= k; j++) {
            if (i - j >= 0) {
                int energyCost = Math.abs(energy[i] - energy[i - j]);
                minEnergy = Math.min(minEnergy, findLessEnergyConsumedPathRecursion(energy, i - j, k) + energyCost);
            }
        }
        return minEnergy;
    }

    // Memoization with up to k jumps
    private static int findLessEnergyConsumedPathMemoization(int[] energy, int i, int k, int[] memo) {
        if (memo[i] != -1) {
            return memo[i];
        }

        if (i == 0) {
            return 0;
        }

        int minEnergy = Integer.MAX_VALUE;
        // Try all jumps from i-k to i-1
        for (int j = 1; j <= k; j++) {
            if (i - j >= 0) {
                int energyCost = Math.abs(energy[i] - energy[i - j]);
                minEnergy = Math.min(minEnergy, findLessEnergyConsumedPathMemoization(energy, i - j, k, memo) + energyCost);
            }
        }

        memo[i] = minEnergy;
        return minEnergy;
    }

    // Tabulation with up to k jumps
    private static int findLessEnergyConsumedPathTabulation(int[] energy, int n, int k) {
        if (n == 0) return 0;
        if (n == 1) return Math.abs(energy[1] - energy[0]);

        int[] tabu = new int[n];
        tabu[0] = 0;
        tabu[1] = Math.abs(energy[1] - energy[0]);

        for (int i = 2; i < n; i++) {
            int minEnergy = Integer.MAX_VALUE;
            // Try all jumps from i-k to i-1
            for (int j = 1; j <= k; j++) {
                if (i - j >= 0) {
                    int energyCost = Math.abs(energy[i] - energy[i - j]);
                    minEnergy = Math.min(minEnergy, tabu[i - j] + energyCost);
                }
            }
            tabu[i] = minEnergy;
        }

        return tabu[n - 1];
    }

    // Optimized space solution with up to k jumps
    private static int findLessEnergyConsumedPathOptimized(int[] energy, int n, int k) {
        if (n == 0) return 0;
        if (n == 1) return Math.abs(energy[1] - energy[0]);

        int prev2 = 0; // dp[0]
        int prev1 = Math.abs(energy[1] - energy[0]); // dp[1]
        int current = 0;

        for (int i = 2; i <= n; i++) {
            int minEnergy = Integer.MAX_VALUE;
            // Try all jumps from i-k to i-1
            for (int j = 1; j <= k; j++) {
                if (i - j >= 0) {
                    int energyCost = Math.abs(energy[i] - energy[i - j]);
                    minEnergy = Math.min(minEnergy, prev1 + energyCost);
                }
            }

            prev2 = prev1;
            prev1 = minEnergy;
        }

        return prev1;
    }
}



*/


class DynamicProgramming{
	
	
	public static void main(String[] args) {
		int[] weight= {3,2,5};
		int[] values= {30,40,60};
		int capacity=6;
		
		int res=knapsack(values,weight,weight.length-1,capacity);
		System.out.println(res);
	}
	
	
	private static int knapsack(int[] values, int[] weight, int n, int capacity) {
		// Base case: No items left or capacity is 0
		if(n<0 || capacity==0) {
			return 0;
		}
		
		// If the weight of the current item is greater than the current capacity
		if(weight[n]>capacity) {
			return knapsack(values, weight, n-1, capacity);
		}
		
		int pick=knapsack(values, weight, n-1, capacity);
		int notPick=values[n]+knapsack(values, weight, n-1, capacity-weight[n]);
		
		return Math.max(pick, notPick);
	}
	
	
}


