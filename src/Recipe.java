import java.util.LinkedList;

public class Recipe {

    public static void main(String[] args) {

        LinkedList<String> recipeSteps = new LinkedList<>();

        recipeSteps.add("Milk");
        recipeSteps.add("Bread");
        recipeSteps.add("Eggs");
        recipeSteps.add("Butter");
        recipeSteps.add("Tomatoes");

        System.out.println("Recipe steps is: " + recipeSteps);

        recipeSteps.set(1,"Whole wheat bread");
        System.out.println("Recipe steps after update is: " + recipeSteps);

        recipeSteps.remove(3);
        System.out.println("Recipe steps after removing is: " + recipeSteps);

        recipeSteps.add("Cheese");
        System.out.println("Recipe steps after adding is: " + recipeSteps);
    }
}
