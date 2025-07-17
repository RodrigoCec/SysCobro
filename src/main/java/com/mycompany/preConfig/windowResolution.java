
package com.mycompany.preConfig;

/**
 *
 * @author rs216
 */

import javafx.scene.layout.AnchorPane;

import static com.mycompany.preConfig.sizes.sizeWindow.*;

public class windowResolution {
    
    
    
    double screenWidth = getScreenWidth();
    double screenHeigth = getScreenHeight();
    
    public double setWindowWidth(){
        
        double width =  screenWidth - (screenWidth * .10);
        
        return width;
        
    }
    
    public double setWindowHeigth(){
        
        double heigth =  screenHeigth - (screenHeigth * .10);;
        
        return heigth;
    }
    
    
    public void test(){
        
        System.out.println(screenWidth);
        System.out.println(screenHeigth);
    }
    
}
