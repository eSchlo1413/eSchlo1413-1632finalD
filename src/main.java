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

    //More complex rotation of shape to hug 4 sides of the package
    static double getMaxBox(int vertice, ArrayList<Integer> x, ArrayList<Integer> y)
    {
        double maxArea = 0;

        //Rotate our coords to get the same shape but at a diffrent angle, hopefully find a higher limit
        for(double angle =0; angle < 180; angle +=.1)
        {

            double rads = Math.toRadians(angle);

            ArrayList<Double> roteX = new ArrayList<>();
            ArrayList<Double> roteY = new ArrayList<>();

            //Grab the current coords to compare to rotated ones
            for (int i = 0; i < vertice; i++)
            {
                double prevX = x.get(i);
                double prevY = y.get(i);

                //Stores barely rotated coord going in both directions
                double nextX = prevX * Math.cos(rads) + prevY * Math.sin(rads);
                double nextY = prevX * Math.sin(rads)  + prevY * Math.cos(rads);
                roteX.add(nextX);
                roteY.add(nextY);
            }

            double xMin = roteX.get(0);
            double xMax = roteX.get(0);
            double yMin = roteY.get(0);
            double yMax = roteY.get(0);

            for(int i = 0; i < vertice; i++)
            {
                if(roteX.get(i) < xMin)
                {
                    xMin = roteX.get(i);
                }
                if (roteX.get(i) > xMax)
                {
                    xMax = roteX.get(i);
                }
                if(roteY.get(i) < yMin)
                {
                    yMin = roteY.get(i);
                }
                if (roteY.get(i) > yMax)
                {
                    yMax = roteY.get(i);
                }
            }

            double max = (xMax - xMin) * (yMax - yMin);

            if(max > maxArea)
            {
                //new max
                maxArea = max;
            }

        }

        return maxArea;

    }
    //Gets the min box area through max and min x/y coords indiviually
    static double getMinBox(int vertice, ArrayList<Integer> x, ArrayList<Integer> y)
    {
        //This area will be replaced by a smaller one
        double minArea = 100000000;
        double min = 0;

        //Rotate our coords to get the same shape but at a diffrent angle, hopefully find a higher limit
        for(double angle =0; angle < 180; angle +=.1) {

            double rads = Math.toRadians(angle);

            ArrayList<Double> roteX = new ArrayList<>();
            ArrayList<Double> roteY = new ArrayList<>();

            //Grab the current coords to compare to rotated ones
            for (int i = 0; i < vertice; i++) {
                double prevX = x.get(i);
                double prevY = y.get(i);

                //Stores barely rotated coord going in both directions
                double nextX = prevX * Math.cos(rads) + prevY * Math.sin(rads);
                double nextY = prevX * Math.sin(rads) + prevY * Math.cos(rads);
                roteX.add(nextX);
                roteY.add(nextY);
            }

        }

        double xMin = x.get(0);
        double xMax = x.get(0);
        double yMin = y.get(0);
        double yMax = y.get(0);

        for(int i = 1; i < vertice; i++)
        {
            if(x.get(i) < xMin)
            {
                xMin = x.get(i);
            }
            if (x.get(i) > xMax)
            {
                xMax = x.get(i);
            }
            if(y.get(i) < yMin)
            {
                yMin = y.get(i);
            }
            if (y.get(i) > yMax)
            {
                yMax = y.get(i);
            }
            min = (xMax - xMin) * (yMax - yMin);
            if(min < minArea)
            {
                minArea = min;
            }
        }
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
                    //System.out.println("Vertices: " + vertsOne);
                    //System.out.println("X's: " + x);
                    //System.out.println("Y's: " + y);
                    //Testing
                    //getCoords(3, x, y);
                    double curMin = getMinBox(vertsTwo, x, y);
                    double curMax = getMaxBox(vertsTwo, x, y);
                    System.out.print("Minimum area = ");
                    System.out.printf("%.3f%n", + curMin);
                    System.out.print("Maximum area = ");
                    System.out.printf("%.3f%n", + curMax);
                    System.out.println("");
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



            if (verts <= 100 && verts >= 3)
            {
                ArrayList<Integer> x = new ArrayList<>();
                ArrayList<Integer> y = new ArrayList<>();
                for (int i = 0; i < verts; i++)
                {
                    System.out.println("Enter coordinates of point " + (i + 1));

                    //Sets and adds coord to array list
                    int xCoord = getChoice.nextInt();
                    int yCoord = getChoice.nextInt();
                    x.add(xCoord);
                    y.add(yCoord);

                }

                double curMin = getMinBox(verts, x, y);
                double curMax = getMaxBox(verts, x, y);
                System.out.print("Minimum area = ");
                System.out.printf("%.3f%n", + curMin);
                System.out.print("Maximum area = ");
                System.out.printf("%.3f%n", + curMax);
                System.out.println("");


            }
            else
            {
                System.out.println("Invalid choice");
            }
        }


    }

}
