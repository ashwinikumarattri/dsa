void main() {
    Scanner input = new Scanner(System.in);
    IO.print("Please enter temp in C: ");
    float tempC = input.nextFloat();

    float tempF = (tempC * 9/5) + 32;
    IO.println(tempF);
}