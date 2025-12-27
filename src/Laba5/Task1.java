package Laba5;

public class Task1 {
    public static void main(String[] args) {

        Task task1 = new Task();

        task1.setCh1('k');

        System.out.printf("getCodeSymbol " + task1.getCodeSymbol() + "\n");

        task1.showCodeAndValue();
    }

    static class Task {
        private char ch1;

        public void setCh1(char ch1) {
            this.ch1 = ch1;
        }

        public int getCodeSymbol() {
            return ch1;
        }

        public void showCodeAndValue() {
            System.out.printf("Value = " + ch1 + "\n");
            System.out.printf("Code = " + (int) ch1);
        }
    }
}
