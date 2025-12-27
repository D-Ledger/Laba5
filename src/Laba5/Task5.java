package Laba5;

public class Task5 {
    public static void main(String[] args) {
        Task obj = new Task(26);
        System.out.println("Число: " + obj.getValue());

        obj.setValue(10);
        System.out.println("Число: " + obj.getValue());

        obj.setValue(130);
        System.out.println("Число: " + obj.getValue());

        obj.setValue(-10);
        System.out.println("Число: " + obj.getValue());

        obj.setValue();
        System.out.println("Число: " + obj.getValue());
    }

    static class Task {
        private int value;

        public Task() {
            this.value = 0;
        }

        public Task(int initialValue) {
            setValue(initialValue);
        }

        public void setValue() {
            this.value = 0;
        }

        public void setValue(int newValue) {
            if (newValue > 100) {
                this.value = 100;
            } else {
                this.value = newValue;
            }
        }

        public int getValue() {
            return this.value;
        }
    }
}
