package Laba5;

public class Task4 {
    public static void main(String[] args) {
        Task obj1 = new Task(42, 'X');
        System.out.println("pair1: " + obj1);

        Task obj2 = new Task(65.1267);
        System.out.println("pair2: " + obj2);
    }

    static class Task {
        private char charField;
        private int intField;

        public Task(int intValue, char charValue) {
            this.intField = intValue;
            this.charField = charValue;
        }

        public Task(double doubleValue) {
            int charCode = (int) doubleValue;
            this.charField = (char) charCode;

            double fractionalPart = doubleValue - charCode;
            this.intField = (int) (fractionalPart * 100);
        }

        public char getCharField() {
            return charField;
        }

        public int getIntField() {
            return intField;
        }

        public void setCharField(char charField) {
            this.charField = charField;
        }

        public void setIntField(int intField) {
            this.intField = intField;
        }

        public String toString() {
            return "CharIntPair " + "charField = " + charField +
                    " (код " + (int) charField + "), " +  "intField = " + intField;
        }
    }
}
