package GIFASH;

import db.DbConnection;
import formmasuk.loading.loadingframe;
import formmasuk.mulai.mulaiframe;


public class GIFASH {
    public static void main(String[] args) {
        DbConnection conn = new DbConnection();
        loadingframe lf = new loadingframe();
        lf.setVisible(true);
        try{
            for(int i=0; i<=100; i++){
                Thread.sleep(40);
                lf.loadingbar.setValue(i);
            }
        }
        catch(Exception e){
        }
        mulaiframe mf = new mulaiframe();
        mf.setVisible(true);
        lf.dispose();
    }
}
