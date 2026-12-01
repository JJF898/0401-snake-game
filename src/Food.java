/*
 * Created on 2026-11-18
 *
 * Copyright (c) 2026 Nadine von Frankenberg
 */

import java.util.Random;

public abstract class Food {
    public abstract Position getPosition();

    public abstract String getIcon();

    public static Food randomFood(Position position) {
        int numFoodTypes = 3; // The number of food types to pick from

        int randomNumber = new Random().nextInt(numFoodTypes);

        switch (randomNumber) {
            // TODO: Add two more food items!
            case 0:
                return new Cherry(position);
            case 1:
                return new Apple(position);
            case 2:
                return new Lemon(position);
            default:
                return null;

        }

    }
}
