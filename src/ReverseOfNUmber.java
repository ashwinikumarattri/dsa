void main() {
    IO.print("Enter the Number = ");
    Scanner input = new Scanner(System.in);

    int num = input.nextInt();

    int ans = 0;

    while (num > 0) {
        int rem = num %10;
        num /= 10;

        ans = ans * 10 + rem;
    }

    IO.println("Reverse Number is " + ans);
}