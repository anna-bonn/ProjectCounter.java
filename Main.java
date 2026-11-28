public class Main {
    public static void main(String[] args) {
        

        String start = IO.readln("Would you like to start a project?");
        if (start.equals("yes")) {
            String name = IO.readln("What is the name of your project?");
            IO.println("Starting project: " + name);
            int count = Integer.parseInt(IO.readln("How many stiches do you want to make?"));
            for (i = 0; i < count; i++) {
                String decision = IO.readln("What would you like to do? Add sticth (s) Add row (r) or Stop (stop)?");

        } else {
            IO.println("Project not started.");
            return;
        }
    }
}
