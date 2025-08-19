public class Roman{
    public static String intToRoman(int num) {
        String[] romans = {"M","D","C","L","X","V","I"};
        int[] values = {1000,500,100,50,10,5,1};
        StringBuilder result = new StringBuilder();
                for (int i = 0; i < values.length; i++) {
            while (num >= values[i]) {
                num -= values[i];   
                result.append(romans[i]);
            }
        }
        return result.toString();
    }
    public static void main(String[] args) {
        int number =12; 
        System.out.println("Integer: " + number);
        System.out.println("Roman numeral: " + intToRoman(number));
    }
}