public class Car {
    private String model;

    public Car(String model) {
        this.model = model;
    }

    //працює незалежно від об'єкта Car
    public static class Engine {
        private int horsepower;

        public Engine(int horsepower) {
            this.horsepower = horsepower;
        }

        @Override
        public String toString() {
            return "Engine with " + horsepower + " HP";
        }
    }

    public Engine spec(int hp) {
        return new Engine(hp);
    }
}


