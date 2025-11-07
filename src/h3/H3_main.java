package h3;

public class H3_main {
    public static void main(String[] args) {
        int max = 5;
        int fix = 0;
        int wartend = 0;
        int frei = max - fix;

        if(max >= 0 && fix >= 0 && wartend >= 0) {
            if (max > fix && wartend > 0) {
                if (frei >= wartend) {
                    fix = fix + wartend;
                    wartend = 0;

                } else if (frei < wartend) {
                    fix = fix + frei;
                    wartend = wartend - frei;
                }
            }
        }
        boolean istVoll = (max == fix);
    }
}



