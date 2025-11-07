package h1;

public class H1_main
{
	public static void main(String[] args)
	{
        double guthaben = -100;
        double monEinngang = 200;
        int rating = -2;
        boolean warnhinweis = true ;
        boolean negativ = true ;

        if(guthaben < 0 ){
            negativ = true;
        }else {
            negativ = false;
        }

        if(guthaben > 0){
            rating = rating + 3;

        }
        if(guthaben == 0){
            rating = rating + 2;
        }
        if(guthaben < 0 && Math.abs(monEinngang) >= Math.abs(guthaben) ){
            rating = rating + 1;

        }
        if(guthaben < 0 && Math.abs(monEinngang) <  Math.abs(guthaben) ){
            rating = rating -1;

        }
        if(guthaben < 0 ){
            if(Math.abs(monEinngang) < Math.abs(guthaben) && rating < 0  ){
                warnhinweis = true;
            }else{
                warnhinweis = false;
            }
        }else {
            warnhinweis = false;
        }
    }
}
