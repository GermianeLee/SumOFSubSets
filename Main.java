import java.util.*;

public class Main {

    public static void main(String[] args) {

        // Gift basket data
        double[] weights = {1.2, 1.5, 2.0, 1.8, 1.4, 1.7, 1.6, 2.2, 2.5, 1.3};
        int[] values = {280, 420, 530, 460, 350, 395, 375, 620, 480, 310};
        String[] names = {
            "Sweet Tooth Candy",
            "Classic Chocolate Basket",
            "Chocolate & Nut Deluxe",
            "Healthy Nut Basket",
            "Tea & Biscuit Bliss Basket",
            "Coffee & Snack Basket",
            "Dried Fruit & Nut Combo",
            "Luxury Spa & Treat Basket",
            "Breakfast Starter Basket",
            "Kids' Fun Pack Basket"
        };

        double maxWeight = 15.0;
        int targetValue = 3213;  // Updated target value

        // Pre-selected basket names
        List<String> preselectedNames = Arrays.asList(
            "Chocolate & Nut Deluxe",
            "Dried Fruit & Nut Combo",
            "Tea & Biscuit Bliss Basket",
            "Kids' Fun Pack Basket"
        );

        // Find indices of preselected baskets and calculate initial totals
        List<Integer> preselectedIndices = new ArrayList<>();
        double initialTotalWeight = 0.0;
        int initialTotalValue = 0;

        for (int i = 0; i < names.length; i++) {
            if (preselectedNames.contains(names[i])) {
                preselectedIndices.add(i);
                initialTotalWeight += weights[i];
                initialTotalValue += values[i];
            }
        }

        // Prepare remaining baskets data
        List<Integer> remainingIndices = new ArrayList<>();
        List<Double> remainingWeights = new ArrayList<>();
        List<Integer> remainingValues = new ArrayList<>();

        for (int i = 0; i < names.length; i++) {
            if (!preselectedNames.contains(names[i])) {
                remainingIndices.add(i);
                remainingWeights.add(weights[i]);
                remainingValues.add(values[i]);
            }
        }

        // Convert remaining lists to arrays
        double[] remWeightsArr = new double[remainingWeights.size()];
        for (int i = 0; i < remainingWeights.size(); i++) {
            remWeightsArr[i] = remainingWeights.get(i);
        }
        int[] remValuesArr = new int[remainingValues.size()];
        for (int i = 0; i < remainingValues.size(); i++) {
            remValuesArr[i] = remainingValues.get(i);
        }

        // Calculate remaining capacity and target
        double remainingWeightCapacity = maxWeight - initialTotalWeight;
        int remainingTarget = targetValue - initialTotalValue;

        // Find additional baskets if needed
        SumOfSubsets subsetFinder = new SumOfSubsets();
        List<Integer> selectedRemaining = new ArrayList<>();
        int addedValue = 0;
        double addedWeight = 0.0;
        List<Integer> addedOriginalIndices = new ArrayList<>();

        if (remainingWeightCapacity > 0 && remainingTarget > 0) {
            subsetFinder.findSubsets(remWeightsArr, remValuesArr, remainingWeightCapacity, remainingTarget, selectedRemaining);
            addedValue = subsetFinder.getSelectedValue();
            addedWeight = subsetFinder.getSelectedWeight();
            
            for (int idx : selectedRemaining) {
                addedOriginalIndices.add(remainingIndices.get(idx));
            }
        }

        // Calculate final totals
        double totalWeight = initialTotalWeight + addedWeight;
        int totalValue = initialTotalValue + addedValue;

        // Output results
        System.out.println("Target amount for Gift Baskets: R" + targetValue + ".00");
        System.out.println("\nInitial Preselected Gift Baskets:");
        System.out.println("Total cost: R" + initialTotalValue + ".00");
        System.out.println("Total weight: " + String.format("%.1f", initialTotalWeight) + " kg");
        System.out.println("Baskets:");
        for (int idx : preselectedIndices) {
            System.out.println("- " + names[idx] + " (Weight: " + 
                String.format("%.1f", weights[idx]) + " kg, Value: R" + values[idx] + ")");
        }

        System.out.println("\nAdditional Gift Baskets Added:");
        if (addedOriginalIndices.isEmpty()) {
            System.out.println("- None");
        } else {
            for (int idx : addedOriginalIndices) {
                System.out.println("- " + names[idx] + " (Weight: " + 
                    String.format("%.1f", weights[idx]) + " kg, Value: R" + values[idx] + ")");
            }
        }

        System.out.println("\nCombined Total:");
        System.out.println("Total cost: R" + totalValue + ".00");
        System.out.println("Total weight: " + String.format("%.1f", totalWeight) + " kg");
    }
}
