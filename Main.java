public class Main {
    public static void main(String[] args) {
        

        String start = IO.readln("Would you like to start a project?");
        if (start.equals("yes")) {
            String name = IO.readln("What is the name of your project?");
            IO.println("Starting project: " + name);
            int count = Integer.parseInt(IO.readln("How many stiches do you want to make?"));
            for (i = 0; i < count; i++) {
                String decision = IO.readln("What would you like to do? Add sticth (s) Add row (r) or Stop (stop)?");
                String letter = decision.toLowerCase();
                int rows = 0;
                int stitches = 0;
                if (decision.equals("s")) {
                    stitches++;
                    IO.println("Stitches: " + stitches);
                    IO.println("Rows: " + rows);
                } else if (decision.equals("r")) {
                    rows++;
                    IO.println("Stitches: " + stitches);
                    IO.println("Rows: " + rows);
                } else if (decision.equals("stop")) {
                    IO.println("Project" + name + "stopped.");
                    IO.println("Stitches: " + stitches);
                    IO.println("Rows: " + rows);
                    return;
                } else {
                    IO.println("Invalid input.");
                }
        } else {
            IO.println("Project not started.");
            return;
        }
    }
}
