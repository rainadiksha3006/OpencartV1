package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{

	//Constructor 
	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
		
	}

	//Locators
	@FindBy(xpath="//input[@id='input-firstname']") WebElement firstName;
	@FindBy(xpath="//input[@id='input-lastname']") WebElement lastName;
	@FindBy(xpath="//input[@id='input-email']") WebElement txtemail;
	@FindBy(xpath="//input[@id='input-telephone']") WebElement telephone;
	@FindBy(xpath="//input[@id='input-password']") WebElement password;
	@FindBy(xpath="//input[@id='input-confirm']") WebElement confirmPassword;
	@FindBy(xpath="//input[@name='agree']") WebElement chkdPolicy;
	@FindBy(xpath="//input[@value='Continue']") WebElement btnContinue;
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") WebElement msgConfirmation;

	
	//Action methods
	public void setFirstName(String fname)
		{
		firstName.sendKeys(fname);
		}
		
    public void setLastName(String lname)
		{
    	lastName.sendKeys(lname);
		}
	
    public void setEmail(String email)
		{
    	txtemail.sendKeys(email);
		}	
	
    public void setPhone(String phone)
		{
    	telephone.sendKeys(phone);
		}
    public void setPassword(String pwd)
		{
    	password.sendKeys(pwd);
    	confirmPassword.sendKeys(pwd);
		}
	public void acceptPolicy()
		{
		chkdPolicy.click();
		}
	
	public void clickContinue()
		{
		btnContinue.click();
		}
	
	public String getConfirmationMsg()
	{
		try
		{
			return(msgConfirmation.getText());
		}
		catch(Exception e)
		{
			return e.getMessage();
		}
		
		
	}
}
