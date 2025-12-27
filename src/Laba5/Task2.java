package Laba5;

public class Task2 {
    public static void main(String[] args) {

        Task task2 = new Task();
        task2.setCh('A', 'Z');
        task2.showCharArray();
    }

    static class Task {
        private char ch1;
        private char ch2;

        public void setCh(char ch1, char ch2) {
            this.ch1 = ch1;
            this.ch2 = ch2;
        }

        public String showCharArray() {
            int intCh1 = (int) ch1;
            int intCh2 = (int) ch2;

            // Определяем границы диапазона
            int start = Math.min(intCh1, intCh2);
            int end = Math.max(intCh1, intCh2);

            StringBuilder result = new StringBuilder();

            for (int i = start; i <= end; i++) {
                char currentChar = (char) i;
                result.append(currentChar);
                if (i < end) {
                    result.append(" ");
                }
            }
            System.out.println(result.toString());

            return result.toString();
        }
    }
}
