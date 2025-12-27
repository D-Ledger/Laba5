package Laba5;

public class Task6 {
    public static void main(String[] args) {
        Task argument1 = new Task(30);
        System.out.print("После конструктора с одним аргументом (50): ");
        argument1.display();

        Task argument2 = new Task(40, 60);
        System.out.print("После конструктора с двумя аргументами (40, 60): ");
        argument2.display();

        argument1.setValues(15);
        System.out.print("После setValues(15): ");
        argument1.display();

        argument2.setValues(75, 10);
        System.out.print("После setValues(75, 10): ");
        argument2.display();
    }

    static class Task {
        private int min;
        private int max;

        public Task(int value) {
            setValues(value);
        }

        public Task(int val1, int val2) {
            setValues(val1, val2);
        }

        public void setValues(int value) {
            int currentMin = Math.min(this.min, value);
            int currentMax = Math.max(this.max, value);
            this.min = currentMin;
            this.max = currentMax;
        }

        public void setValues(int val1, int val2) {
            int[] allValues = {this.min, this.max, val1, val2};
            int newMin = Integer.MAX_VALUE;
            int newMax = Integer.MIN_VALUE;

            for (int v : allValues) {
                if (v < newMin) newMin = v;
                if (v > newMax) newMax = v;
            }

            this.min = newMin;
            this.max = newMax;
        }

        public void display() {
            System.out.println("min = " + min + ", max = " + max);
        }
    }
}
