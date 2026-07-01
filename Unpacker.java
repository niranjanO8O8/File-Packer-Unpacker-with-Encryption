import java.util.*;
import java.io.*; 

class MarvellousUnpacker
{
    private String PackName;

    public MarvellousUnpacker(String A)
    {
        this.PackName = A;
    }

    public void UnpackingActivity()
    {
        try
        {
            System.out.println("-------------------------------------------------------------------------------------------------------");
            System.out.println("-----------------------------------Marvellous Packer Unpacker------------------------------------------");
            System.out.println("-------------------------------------------------------------------------------------------------------");
            System.out.println("--------------------------------------Unpacking Activity-----------------------------------------------");
            System.out.println("-------------------------------------------------------------------------------------------------------");

            int FileSize = 0, iRet = 0, iCountFile = 0;
            String Header = null;
            File fobjnew = null;

            File fobj = new File(PackName);

            // if packed file is not present
            if(!fobj.exists())
            {
                System.out.println("Unable to Access packed File.");
                return;
            }

            System.out.println("Packed File Succesfully Opened.");

            FileInputStream fiobj = new FileInputStream(fobj);

            //Buffer to read the Header
            byte HeaderBuffer[] = new byte[100];

            //Scan the Packed File to extract the Files from it
            while((iRet = fiobj.read(HeaderBuffer,0,100)) != -1)
            {
                //Convert byte array to stream
                Header = new String(HeaderBuffer);

                Header = Header.trim();

                //Tokenize the Header into 2 parts
                String Tokens[] = Header.split(" ");

                fobjnew = new File(Tokens[0]);

                //Create new file to extract
                fobjnew.createNewFile();

                FileSize = Integer.parseInt(Tokens[1]);

                //Create new Buffer to store Files Data
                byte Buffer[] = new byte[FileSize];

                FileOutputStream foobj = new FileOutputStream(fobjnew);

                //Read the Data from Packed File
                fiobj.read(Buffer,0,FileSize);

                //Write the Data into Extracted File
                foobj.write(Buffer,0,FileSize);

                System.out.println("File Unpack with name : " + Tokens[0] + " Having Size " + FileSize);

                iCountFile++;

                foobj.close();
            }   //End of while

            System.out.println("Unpacking Activity Done.");

            System.out.println("-------------------------------------------------------------------------------------------------------");
            System.out.println("-----------------------------------------Statistical Report--------------------------------------------");
            System.out.println("-------------------------------------------------------------------------------------------------------");

            System.out.println("Total Number of Files Unpacked : " + iCountFile);

            System.out.println("-------------------------------------------------------------------------------------------------------");
            System.out.println("----------------------------------Thank You for using our Apllication----------------------------------");
            System.out.println("-------------------------------------------------------------------------------------------------------");

            fiobj.close();
        }
        catch(Exception eobj)
        {}
    }
}

class program477
{
    public static void main(String A[])
    {
        try
        {
            Scanner sobj = new Scanner(System.in);

            System.out.println("Enter the Name of File which Contains Packed Data : ");
            String PackName = sobj.nextLine();

            MarvellousUnpacker mobj = new MarvellousUnpacker(PackName);

            mobj.UnpackingActivity();
        }
        catch(Exception eobj)
        {}
    }   //End of main
}   //End of program467 class
