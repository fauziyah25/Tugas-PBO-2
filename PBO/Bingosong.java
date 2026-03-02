class Bingosong {
    
    public Bingosong(){

        String[] huruf = {"B", "I", "N", "G", "O"};

        for (int i = 0; i <= 5; i++) {

            System.out.println("There was a farmer who had a dog,");
            System.out.println("And Bingo was his name-o.");

            for (int j = 0; j < 3; j++) {

                for (int k = 0; k < 5; k++) {
                    if (k < i) {
                        System.out.print("(clap)");
                    } else {
                        System.out.print(huruf[k]);
                    }

                    if (k < 4) {
                        System.out.print("-");
                    }
                }
                System.out.println();
            }

            System.out.println("And Bingo was his name-o.");
            System.out.println();
        }
    }
}

