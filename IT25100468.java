class Calculator 
{

    int add(int a, int b) 
	{
        return a + b;
    }

    int multiply(int a, int b) 
	{
        return a * b;
    }

    int square(int a) 
	{
        return a * a;
    }
}

public class IT25100468 
{
    public static void main(String[] args) 
	{

        Calculator cal = new Calculator();

        //(3 * 4 + 5 * 7)^2
        int exp1 = cal.add(cal.multiply(3, 4), cal.multiply(5, 7));
		
        int result1 = cal.square(exp1);

        System.out.println("Result 1: " + result1);

        //(4 + 7)^2 + (8 + 3)^2
        int part1 = cal.square(cal.add(4, 7));
        int part2 = cal.square(cal.add(8, 3));
        int result2 = cal.add(part1, part2);

        System.out.println("Result 2: " + result2);
    }
}
