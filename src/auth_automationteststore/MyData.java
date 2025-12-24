package auth_automationteststore;

import java.util.Random;

import org.openqa.selenium.WebDriver;

public class MyData {
	

	WebDriver driver;
	String TheWebSite ="https://automationteststore.com/";
	String TheLoginPage="https://automationteststore.com/index.php?rt=account/login";
	
	String userFirstName="Juman";
	String userLastName="Momani";
	String userLoginName=userFirstName+userLastName;
	String userPassword=userFirstName+"77";
	
	Random rand=new Random();
	int randomLoginNameNumber=rand.nextInt(1,1000);
	String randomLoginName =userFirstName+randomLoginNameNumber;
	
	int randomEmailNumber=rand.nextInt(1,1000);
	String randomEmail=userFirstName+randomEmailNumber+"@gmail.com";
	
	String welcomeBackMssg="Welcome back "+userFirstName;

}
