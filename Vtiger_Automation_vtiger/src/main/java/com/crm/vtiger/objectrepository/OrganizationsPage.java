package com.crm.vtiger.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationsPage {
	
	@FindBy(xpath="//img[@alt='Create Organization...']")
	private WebElement createIcon;
	
	@FindBy(name="accountname")
	private WebElement organizationsNameTextField;
	
	@FindBy(xpath="(//input[@name='button'])[1]")
	private WebElement saveButton;
	
	@FindBy(xpath = "//span[contains(text(),'Organization Information')]")
	private WebElement headerText;
	
	
	
	public OrganizationsPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getCreateIcon() {
		return createIcon;
	}

	public WebElement getOrganizationsNameTextField() {
		return organizationsNameTextField;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}

	public WebElement getHeaderText() {
		return headerText;
	}

	
	
	

}
