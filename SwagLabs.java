package SwagLabTestCases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SwagLabs {

	WebDriver driver;

	@BeforeMethod
	public void launch() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");
	}

	// Test Case - 1
	@Test(priority = 1)
	public void loginWithValidCredentials() {
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.name("login-button")).click();

		String url = driver.getCurrentUrl();
		if (url.contains("inventory")) {
			System.out.println("Login successful with valid credentials");
		} else {
			System.out.println("Login failed with valid credentials");
		}
	}

	// Test Case 2
	@Test(priority = 2)
	public void loginWithInvalidCredential() {
		driver.findElement(By.id("user-name")).sendKeys("standard");
		driver.findElement(By.id("password")).sendKeys("sauce");
		driver.findElement(By.name("login-button")).click();

		String url = driver.getCurrentUrl();
		if (url.contains("inventory")) {
			System.out.println("Login successful with invalid credentials");
		} else {
			System.out.println("Login failed with invalid credentials");
		}
	}

	// Test Case 3
	@Test(priority = 3)
	public void loginWithBlankCredentials() {
		driver.findElement(By.id("user-name")).sendKeys("");
		driver.findElement(By.id("password")).sendKeys("");
		driver.findElement(By.name("login-button")).click();

		String url = driver.getCurrentUrl();
		if (url.contains("inventory")) {
			System.out.println("Login successful with blank credentials");
		} else {
			System.out.println("Login failed with blank credentials");
		}
	}

	// Test Case 4
	@Test(priority = 4)
	public void loginWithProblemUser() {
		driver.findElement(By.id("user-name")).sendKeys("problem_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.name("login-button")).click();

		String url = driver.getCurrentUrl();
		if (url.contains("inventory")) {
			System.out.println("Login successful with problem user");
		} else {
			System.out.println("Login failed with problem user ");
		}
	}

	// Test Case 5
	@Test(priority = 5)
	public void loginWithLockedOutUser() {
		driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.name("login-button")).click();

		String url = driver.getCurrentUrl();
		if (url.contains("inventory")) {
			System.out.println("Login successful with lockedout user");
		} else {
			System.out.println("Login failed with lockedout user ");
		}
	}

	// Test Case 6
	@Test(priority = 6)
	public void loginWithErrorUser() {
		driver.findElement(By.id("user-name")).sendKeys("error_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.name("login-button")).click();

		String url = driver.getCurrentUrl();
		if (url.contains("inventory")) {
			System.out.println("Login successful error user");
		} else {
			System.out.println("Login failed with error user ");
		}
	}

	// Test Case 7
	@Test(priority = 7)
	public void loginWithValidUNAndInvalidPwd() {
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("sauce");
		driver.findElement(By.name("login-button")).click();

		String url = driver.getCurrentUrl();
		if (url.contains("inventory")) {
			System.out.println("Login successful valid user name and inavlid password");
		} else {
			System.out.println("Login failed with valid user name and inavlid password ");
		}
	}

	// Test Case 8
	@Test(priority = 8)
	public void loginWithInvalidUNAndValidPwd() {
		driver.findElement(By.id("user-name")).sendKeys("user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.name("login-button")).click();

		String url = driver.getCurrentUrl();
		if (url.contains("inventory")) {
			System.out.println("Login successful with invalid username and valid password");
		} else {
			System.out.println("Login failed with invalid username and valid password");
		}
	}

	// Test Case 9
	@Test(priority = 9)
	public void loginWithBlankUNAndValidPwd() {
		driver.findElement(By.id("user-name")).sendKeys("");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.name("login-button")).click();

		String url = driver.getCurrentUrl();
		if (url.contains("inventory")) {
			System.out.println("Login successful with blank username and valid password");
		} else {
			System.out.println("Login failed with blank username and valid password");
		}
	}

	// Test Case 10
	@Test(priority = 10)
	public void loginWithValidUNAndBlankPwd() {
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("");
		driver.findElement(By.name("login-button")).click();

		String url = driver.getCurrentUrl();
		if (url.contains("inventory")) {
			System.out.println("Login successful with valid username and blank password ");
		} else {
			System.out.println("Login failed with valid username and blank password");
		}
	}

	// Test Case 11
	@Test(priority = 11)
	public void loginWithInvalidUNAndBlankPwd() {
		driver.findElement(By.id("user-name")).sendKeys("user");
		driver.findElement(By.id("password")).sendKeys("");
		driver.findElement(By.name("login-button")).click();

		String url = driver.getCurrentUrl();
		if (url.contains("inventory")) {
			System.out.println("Login successful with invalid username and blank password");
		} else {
			System.out.println("Login failed with invalid username and blank password");
		}
	}

	// Test Case 12
	@Test(priority = 12)
	public void loginWithBlankUNAndInvalidPwd() {
		driver.findElement(By.id("user-name")).sendKeys("");
		driver.findElement(By.id("password")).sendKeys("sauce");
		driver.findElement(By.name("login-button")).click();

		String url = driver.getCurrentUrl();
		if (url.contains("inventory")) {
			System.out.println("Login successful with blank username and invalid password");
		} else {
			System.out.println("Login failed with blank username and invalid password");
		}
	}

	// Test Case 13
	@Test(priority = 13)
	public void loginWithSpecialCharacters() {
		driver.findElement(By.id("user-name")).sendKeys("@standard_user");
		driver.findElement(By.id("password")).sendKeys("@secret_sauce");
		driver.findElement(By.name("login-button")).click();

		String url = driver.getCurrentUrl();
		if (url.contains("inventory")) {
			System.out.println("Login successful with special characters");
		} else {
			System.out.println("Login failed with special characters");
		}
	}

	// Test Case 14
	@Test(priority = 14)
	public void loginWithNumerics() {
		driver.findElement(By.id("user-name")).sendKeys("12345");
		driver.findElement(By.id("password")).sendKeys("12345");
		driver.findElement(By.name("login-button")).click();

		String url = driver.getCurrentUrl();
		if (url.contains("inventory")) {
			System.out.println("Login successful numerics");
		} else {
			System.out.println("Login failed with numerics");
		}
	}

	// Test Case 15
	@Test(priority = 15)
	public void checkPwdMasked() {
		String type = driver.findElement(By.id("password")).getAttribute("type");

		if (type.equals("password")) {
			System.out.println("Password field is masked");
		} else {
			System.out.println("Password field is not masked");
		}
	}

	// Test Case 16
	@Test(priority = 16)
	public void liginWithMultipleUser() {

		String[] users = { "standard_user", "problem_user", "error_user" };

		for (String user : users) {
			driver.get("https://www.saucedemo.com/");
			driver.findElement(By.id("user-name")).sendKeys(user);
			driver.findElement(By.id("password")).sendKeys("secret_sauce");
			driver.findElement(By.name("login-button")).click();

			String url = driver.getCurrentUrl();
			if (url.contains("inventory")) {
				System.out.println(user + " login successful");
			} else {
				System.out.println(user + " login failed");
			}
		}
	}

	// Test Case 17
	@Test(priority = 17)
	public void checkLoginButtonDisplayed() {
		boolean displayed = driver.findElement(By.name("login-button")).isDisplayed();

		if (displayed) {
			System.out.println("Login button is displayed");
		} else {
			System.out.println("Login button is not displayed");
		}
	}

	// Test Case 18
	@Test(priority = 18)
	public void checkUsernameEnabled() {
		boolean enabled = driver.findElement(By.id("user-name")).isEnabled();

		if (enabled) {
			System.out.println("Username field is enabled");
		} else {
			System.out.println("Username field is NOT enabled");
		}
	}

	// Test Case 19
	@Test(priority = 19)
	public void checkPasswordEnabled() {
		boolean enabled = driver.findElement(By.id("password")).isEnabled();

		if (enabled) {
			System.out.println("Password field is enabled");
		} else {
			System.out.println("Username field is not enabled");
		}
	}

	// Test Case 20
	@Test(priority = 20)
	public void checkLogoDisplayed() {
		boolean displayed = driver.findElement(By.className("login_logo")).isDisplayed();

		if (displayed) {
			System.out.println("Swag Labs logo is displayed");
		} else {
			System.out.println("Swag Labs logo is NOT displayed");
		}
	}

	@AfterMethod
	void tearDown() {
		if (driver != null) {
			driver.quit();
		}
	}
}
