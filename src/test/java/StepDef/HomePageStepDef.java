package StepDef;

import org.openqa.selenium.chrome.ChromeDriver;

import Helper.Config;
import Helper.Utils;
import Pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;


public class HomePageStepDef {

	@Given("user is on home page")
	public void user_is_on_home_page() throws Exception {

		Config.driver = new ChromeDriver();
		Config.maximizewindow();

		Config.driver.get(Utils.getProperty("Decathlon_link"));
	}
	
	@When("user click on {string} and the submenu {string}")
	public void user_click_on_and_the_submenu(String menuName, String submenuName) {

		HomePage home = new HomePage();
		home.clicOnMenu(menuName, submenuName);
	}
		
	@Then("user is on the page {string}")
	public void user_is_on_the_page(String submenuName) {

		HomePage home = new HomePage();
		home.verifProduit(submenuName);
	}


}
