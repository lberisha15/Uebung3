package h2;

public class H2_main {
    public static void main(String[] args) {
        int jahr = 2800;
        boolean schalt = true;
        if(jahr % 4 == 0) {
            if (jahr % 100 != 0 || jahr % 400 == 0) {
                schalt = true;
            } else {
                schalt = false;
            }
        }else{
            schalt = false;
        }
    }
}
