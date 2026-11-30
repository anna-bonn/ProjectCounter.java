public class Main {
    public static void main(String[] args) {
        

        String start = IO.readln("Would you like to start a project? ");
        String n = start.trim().toLowerCase();
        if (n.equals("yes")) {
            String name = IO.readln("What is the name of your project? ");
            IO.println("Starting project: " + name);
            
            int rows = 0;
            int stitches = 0;
            
            while (true) {
                String decision = IO.readln("What would you like to do? Add stitch (s) Add row (r) Undo (u) or Stop (stop)? ");
                String letter = decision.trim().toLowerCase();
                
                if (letter.equals("s")) {
                    stitches++;
                } else if (letter.equals("r")) {
                    rows++;
                } else if (letter.equals("u")) {
                    stitches--;
                } else if (letter.equals("stop")) {
                    IO.println("Project " + name + " stopped.");
                    IO.println("Stitches: " + stitches);
                    IO.println("Rows: " + rows);
                    return;
                } else {
                    IO.println("Invalid input.");
                    continue;
                }
                IO.println("Stitches: " + stitches);
                IO.println("Rows: " + rows);
            }
        } else {
            IO.println("Project not started.");
        }
    }
}
