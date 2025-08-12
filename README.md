This program is designed to solve a subset selection problem similar to the knapsack problem, applied to selecting gift baskets under certain constraints.
The goal is to meet or get as close as possible to a target total value without exceeding a maximum weight limit. The program starts with a list of gift baskets,
each having a name, weight, and cost (value). Some baskets are preselected and automatically included in the solution, so their total weight and value are calculated first. 
The remaining baskets become candidates for selection. The program then determines how much weight capacity and value are still available after accounting for the preselected baskets.

The selection of additional baskets is handled by the SumOfSubsets class, which uses a recursive backtracking algorithm to explore all possible combinations of remaining baskets. 
It keeps track of the best subset found (highest total value without exceeding limits) and returns it to the main program. Finally, the program outputs the preselected baskets, 
the additional baskets chosen, and the combined totals for weight and value, effectively producing the optimal basket combination that satisfies the constraints.

