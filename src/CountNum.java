void main() {

    int count = 0;
    int n = 45536;
    while (n > 0) {
        int rem = n % 10;
        if (rem == 5) {
            count ++;
        }

        n = n / 10;


    }

    IO.println(count);
}