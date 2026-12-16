import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

//Main gets choice to read in a file or plug in coordiantes and vertices
public class main
{
    static void main() {
        //Gets user input (either as a file or direct integer inputs
        Scanner getChoice = new Scanner(System.in);
        System.out.print("For input: Enter 1 for file, Enter 2 for line by line input: ");
        int choice = getChoice.nextInt();
        fillMatrix(choice, getChoice);
    }

    static void getCoords(int vertice, ArrayList<Integer> x, ArrayList<Integer> y)
    {
        x.get(vertice);
        y.get(vertice);
    }

    static int getMinBox(int vertice, ArrayList<Integer> x, ArrayList<Integer> y)
    {
        int xMin = x.get(0);
        int xMax = x.get(0);
        int yMin = y.get(0);
        int yMax = y.get(0);

        for(int i = 1; i < vertice; i++)
        {
            if(x.get(i) < xMin)
            {
                xMin = x.get(i);
            }
            else if (x.get(i) > xMax)
            {
                xMax = x.get(i);
            }
            if(y.get(i) < yMin)
            {
                yMin = y.get(i);
            }
            else if (y.get(i) > yMax)
            {
                yMax = y.get(i);
            }
        }

        int min = (xMax - xMin) * (yMax - yMin);
        return min;
    }

    //Fills array lists with x coords and y coords from a file or direct input
    static void fillMatrix(int choice, Scanner getChoice)
    {
        if (choice == 1)
        {
            System.out.print("Enter the file name: ");
            getChoice.nextLine();
            String filename = getChoice.nextLine();

            try
            {
                //Uses verts one and verts two to track how many points on the coordinate plane to loop through
                Scanner getFile = new Scanner(new File(filename));
                //Removed awkward spaces in file input searching it up
                int vertsOne = Integer.parseInt(getFile.next().replace("\uFEFF", ""));
                int vertsTwo = vertsOne;
                ArrayList<Integer> x  = new ArrayList<>();
                ArrayList<Integer> y = new ArrayList<>();
                int count = 1;

                //As long as the line isn't 0 we continue making gift boxes
                while (vertsOne != 0)
                {
                    x  = new ArrayList<>();
                    y = new ArrayList<>();

                    //Adds coordinates to seperate arrays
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
                        break;
                    }
                    System.out.println("Gift " + count);
                    System.out.println("Vertices: " + vertsOne);
                    System.out.println("X's: " + x);
                    System.out.println("Y's: " + y);
                    //Testing
                    //getCoords(3, x, y);

                    int curMin = getMinBox(vertsTwo, x, y);
                    System.out.println("Minimum area = " + curMin);
                    count++;
                }


                getFile.close();


            } catch (FileNotFoundException e) {
                throw new RuntimeException(e);
            }

        }
        else if (choice == 2) {
            System.out.println("Enter the number of vertices that make the gift");
            int verts = getChoice.nextInt();

            ArrayList<Integer> x = new ArrayList<>();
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
