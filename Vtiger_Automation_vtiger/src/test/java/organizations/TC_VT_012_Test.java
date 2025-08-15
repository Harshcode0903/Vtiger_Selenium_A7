package organizations;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.vtiger.genericutility.BaseClass;
import com.crm.vtiger.genericutility.ListenerUtility;
import com.crm.vtiger.objectrepository.HomePage;
import com.crm.vtiger.objectrepository.OrganizationsPage;

@Listeners(ListenerUtility.class)
public class TC_VT_012_Test extends BaseClass {
	@Test
	public void createOrganization() throws IOException {
		HomePage hp = new HomePage(driver);
		hp.getOrganizationsLink().click();

		OrganizationsPage op = new OrganizationsPage(driver);
		op.getCreateIcon().click();
		
		int number = jutil.gatRandomNumber();
		op.getOrganizationsNameTextField().sendKeys(eutil.getStringDataFromExcel("Sheet1", 1, 1) + number);
		op.getSaveButton().click();
		Assert.assertTrue(op.getHeaderText().getText().contains(eutil.getStringDataFromExcel("Sheet1", 1, 1)));
	}

}
