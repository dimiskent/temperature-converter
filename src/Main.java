public class Main {
    public static void main(String[] args) {
        Temperature temp = new Temperature();
        UserInput input = new UserInput();
        do {
            char myType = input.getTempType();
            char oppositeType = myType == 'C' ? 'F' : 'C';
            System.out.println("Your temperature will be converted to " + oppositeType);
            double myTemp = input.getDouble();
            double resultTemp;
            switch (myType) {
                case 'C':
                    resultTemp = temp.celToFahr(myTemp);
                    break;
                case 'F':
                    resultTemp = temp.fahrToCel(myTemp);
                    break;
                default:
                    // this should never happen as it is handled on the getTempType function!
                    throw new IllegalArgumentException("No valid option has been defined!");
            }
            System.out.printf("%.2f°%c is %.2f°%c\n", myTemp, myType, resultTemp, oppositeType);
        } while (!input.exitPrompt());
        input.closeInput();
    }
}