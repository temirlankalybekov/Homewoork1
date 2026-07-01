//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    class Main {
        public static void main(String[] args) {
            String myStringVariable;

            final int NUM = 10;

            String word = "Алтынбeк";

            myStringVariable = NUM + word;

            System.out.println("Значение myStringVariable:" + myStringVariable);
            System.out.println("Значение константы NUM:" + NUM);
            System.out.println("Значение переменной word:" + word);


            if (NUM < 0) {
                System.out.println("Вы сохранили отрицательное число");
            } else if (NUM > 0) {
                System.out.println("Вы сохранили положительное число");
            } else {
                System.out.println("Вы сохранили ноль");
            }

            Scanner Scanner = new Scanner(System.in);

            System.out.println("Алтынбек");
            String userName = Scanner.nextLine();

            System.out.println("Привeт, " + userName + "!");

            Scanner.close();
        }
    }

}
        
        
    

