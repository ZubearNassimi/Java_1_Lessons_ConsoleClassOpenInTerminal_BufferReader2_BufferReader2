package Lessons.ConsoleClassOpenInTerminal.BufferReader2;

import java.io.*;
class BufferReader2
{
    public static void main (String args [ ] ) throws Exception
    {
        BufferedReader reader = new    BufferedReader(new InputStreamReader(System.in));
        System.out.print("please enter the sales amount ");
        String name = reader.readLine();
        double sa1 = Double.parseDouble(name);
        System.out.println("Your first Sales Amount is: $" + sa1);

        System.out.print("please enter another sales amount ");
        name = reader.readLine();
        double sa2 = Double.parseDouble(name);
        System.out.println("Your Second Sales Amount is: $" + sa2);

        System.out.println("Your Total Sales Amount is: $" + (sa1 + sa2) );

    }
}
