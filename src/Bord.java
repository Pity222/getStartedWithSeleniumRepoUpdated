public class Bord {



    // variabler
    private int Rows,Cells,Bombs;
    private String Firstname,Lastname;


    // Getter and setter


    void setRows(int rows) {
        Rows = rows;
    }

    void setCells(int cells) {

        Cells = cells;
    }

    void setFirstname(String firstname) {
        Firstname = firstname;
    }

    void setLastname(String lastname) {
        Lastname = lastname;
    }

    void setBombs(int bombs){

        Bombs=bombs;
    }

    //

    int getRows() {
        return Rows;
    }

    int getCells() {

        return Cells;
    }

    String getFirstname() {
        return Firstname;
    }

    String getLastname() {
        return Lastname;
    }

    int getBombs(){

        return Bombs;
    }


    // Metoder och kontrötörer


    Bord() {
    }
    Bord(int rows, int cells, String firstname, String lastname) {
        Rows = rows;
        Cells = cells;
        Firstname = firstname;
    }

    public void function(String message,int number){

        System.out.println("Your message is : "+message);
        System.out.println("Your number is : "+number);

    }

    public static int add(int a, int b) {
        return a + b;
    }



}
