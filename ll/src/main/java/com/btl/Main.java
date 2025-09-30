package com.btl;


import com.btl.Controller.Firebaseinitialize;
/*import com.btl.View.AdvocateBiography;
import com.btl.View.LD;
import com.btl.View.aboutus;
import com.btl.View.lawyerClientSignup;*/
//import com.btl.Controller.SceneManager;
//import com.btl.View.landingPage;
//import com.btl.View.loginPage;
//import com.btl.View.AdvocateGrid;
//import com.btl.View.notificationPage;
import com.btl.View.loginPage;
//import com.btl.Controller.LD;

import javafx.application.Application;

//import com.btl.View.lawyer1;
//import com.btl.View.lawyer2;
//import com.btl.View.lawyer3;
//import com.btl.View.lawyer4;
//import com.btl.View.lawyer5;
//import com.btl.View.lawyer6;


public class Main {
    public static void main(String[] args) {
        Firebaseinitialize.initialize();
        System.out.println("Hello world!");
        //Application.launch(lawyerClientSignup.class,args);
      Application.launch(loginPage.class,args);
       //Application.launch(AdvocateGrid.class,args);
       //Application.launch(AdvocateBiography.class,args);

       //Application.launch(lawyer1.class,args);
       //Application.launch(lawyer2.class,args);
       //Application.launch(lawyer3.class,args);
       //Application.launch(lawyer4.class,args);
       //Application.launch(lawyer5.class,args);
       //Application.launch(lawyer6.class,args);
       //Application.launch(landingPage.class,args);
       //Application.launch(aboutus.class,args);
       //Application.launch(LD.class,args);

    }

    //FirebaseManager.setAuthenticatedUser();


}





