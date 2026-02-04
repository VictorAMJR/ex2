//Victor M. CSCI 1660 2/3/20206//
public class Main {
    public static void main(String[] args) {
        int[] highTemp = {45,29,10,22,41,28,33};
        int[] precip = {95,60,25,5,0,75,90};
        String[] days = {"Monday","tuesday","wednesday","thursday","friday","saturday","sunday"};
        String snowDays = "Days that snow is likely:";

        for(int i = 0; i<highTemp.length; i++){
            System.out.println("On "+days[i]+", the highest temperture will be "+highTemp[i]+" and the probability of precipitation is  "+precip[i]);
            if ((highTemp[i]<=32) & (precip[i]>50)){
                System.out.println("It is likely to snow on this day");
                String day = days[i];
                snowDays = snowDays+" "+ day;
            } else {
                System.out.println("It isn't likely to snow on this day");
            }

        }
        System.out.println(snowDays);
    }
}
