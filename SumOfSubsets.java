import java.util.*;

public class SumOfSubsets {

    private int bestValue = 0;
    private double bestWeight = 0.0;
    private List<Integer> bestSet = new ArrayList<>();

    public void findSubsets(double[] weights, int[] values, double maxWeight, int maxValue, List<Integer> selectedItems) {
        // Reset state
        bestValue = 0;
        bestWeight = 0.0;
        bestSet.clear();

        // Find best subset
        findSubsetsRec(weights, values, maxWeight, maxValue, weights.length, 0, 0.0, 0, new ArrayList<>());

        // Set selected items to best found combination
        selectedItems.clear();
        selectedItems.addAll(bestSet);
    }

    private void findSubsetsRec(double[] weights, int[] values, double maxWeight, int maxValue, int n, int index,
                               double currWeight, int currValue, List<Integer> currentSet) {
        // Base case: processed all items
        if (index == n) {
            // Check if current combination meets constraints
            if (currValue <= maxValue && currWeight <= maxWeight) {
                // Update best solution if current value is higher
                if (currValue > bestValue) {
                    bestValue = currValue;
                    bestWeight = currWeight;
                    bestSet = new ArrayList<>(currentSet);
                }
            }
            return;
        }

        // Exclude current item
        findSubsetsRec(weights, values, maxWeight, maxValue, n, index + 1, currWeight, currValue, currentSet);

        // Include current item if within constraints
        if (currValue + values[index] <= maxValue && currWeight + weights[index] <= maxWeight) {
            currentSet.add(index);
            findSubsetsRec(weights, values, maxWeight, maxValue, n, index + 1,
                          currWeight + weights[index], currValue + values[index], currentSet);
            currentSet.remove(currentSet.size() - 1);
        }
    }

    public int getSelectedValue() {
        return bestValue;
    }

    public double getSelectedWeight() {
        return bestWeight;
    }
}
