import java.util.Calendar;
import java.util.Scanner;

public class CalendarGenerator
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int year;
        boolean valid=false;
        System.out.print("Enter the year: ");
        year = in.nextInt();
        while(!valid)
        {
            System.out.print("Enter the month: ");
            int month = in.nextInt();
            if(month < 1 || month > 12)
            {
                System.out.println("Invalid Input");
            }
            else
            {
                valid=true;
            }
            MonthCalendar(year,month);
        }
    }
    public static void MonthCalendar(int year, int month)
    {
        Calendar cal = Calendar.getInstance();
        cal.set(year,month-1,1);
        int startofweek=cal.get(Calendar.DAY_OF_WEEK)-1;
        int daysofmonth =cal.getActualMaximum(Calendar.DAY_OF_MONTH);
        String[] Months= {"January","February","March","April","May","June","July","August","September",
                          "October","November","December"};
        System.out.println("MonthCalendar for the month of "+ Months[month-1] + " in year " + year);
        System.out.println("Su\tMo\tTu\tWe\tTh\tFr\tSa");
        for(int i=0; i<startofweek;i++)
        {
            System.out.print("\t");
        }
        for(int i = 1; i<= daysofmonth; i++)
        {
            System.out.print(i+"\t");
            if((startofweek+i)%7==0)
            {
                System.out.println();
            }
        }
    }
}