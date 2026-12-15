import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class main {
    static void main() {
        //Gets user input (either as a file or direct integer inputs
        Scanner getChoice = new Scanner(System.in);
        System.out.println("For input: Enter 1 for file, Enter 2 for line by line input");
        int choice = getChoice.nextInt();

        if (choice == 1)
        {
            System.out.println("Enter the file name: ");
            getChoice.nextLine();
            String filename = getChoice.nextLine();

            //Prints the number of vertices (first line of file)
            try
            {
                Scanner getFile = new Scanner(new File(filename));
                int vertsOne = Integer.parseInt(getFile.next().replace("\uFEFF", ""));
                ArrayList<Integer> x  = new ArrayList<>();
                ArrayList<Integer> y = new ArrayList<>();

                while (vertsOne != 0)
                {
                    x  = new ArrayList<>();
                    y = new ArrayList<>();
                    //Searched up how to remove invisible spaces from file input
                    //int vertsOne = Integer.parseInt(getFile.next().replace("\uFEFF", ""));
                    System.out.println("Vertices: " + vertsOne);

                    for (int i = 0; i < vertsOne; i++)
                    {
                        int xCoord = getFile.nextInt();
                        int yCoord = getFile.nextInt();
                        x.add(xCoord);
                        y.add(yCoord);
                    }

                    if (getFile.hasNextInt())
                    {
                        vertsOne = getFile.nextInt();
                    }
                    else
                    {
                        continue;
                    }
                }

                System.out.println("X's: " + x);
                System.out.println("Y's: " + y);
                getFile.close();

            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }

        }
        else if (choice == 2)
        {
            System.out.println("Enter the number of vertices that make the gift");
            int verts = getChoice.nextInt();

            ArrayList<Integer> x  = new ArrayList<>();
            ArrayList<Integer> y = new ArrayList<>();

            if (verts <= 100 && verts >= 3) {
                while (verts >= 3) {
                    System.out.println("Enter coordinates of point " + verts);

                    //Sets and adds coord to array list
                    int xCoord = getChoice.nextInt();
                    int yCoord = getChoice.nextInt();
                    x.add(xCoord);
                    y.add(yCoord);

                    verts--;
                }
            } else {
                System.out.println("Invalid choice");
            }
        }

    }
}
