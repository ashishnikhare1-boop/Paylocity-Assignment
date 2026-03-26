package stepdefinitions;

import base.BaseHooks;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.BenefitsDashboardPage;
import pages.LoginPage;
import utils.TestContext;

public class EmployeeStepDefinitions {
    private final TestContext testContext = BaseHooks.TEST_CONTEXT;
    private final LoginPage loginPage = new LoginPage(testContext.page());
    private final BenefitsDashboardPage dashboardPage = new BenefitsDashboardPage(testContext.page());

    @Given("I log in as an employer")
    public void iLogInAsAnEmployer() {
        loginPage.open();
        loginPage.login();
    }

    @And("I am on the Benefits Dashboard page")
    public void iAmOnTheBenefitsDashboardPage() {
        dashboardPage.waitForDashboard();
    }

    @When("I add an employee with first name {string}, last name {string}, and {int} dependents")
    public void iAddAnEmployeeWithFirstNameLastNameAndDependents(String firstName, String lastName, Integer dependents) {
        dashboardPage.addEmployee(firstName, lastName, dependents);
        testContext.setCurrentFirstName(firstName);
        testContext.setCurrentLastName(lastName);
        testContext.setCurrentDependents(dependents);
        testContext.setEmployeeSaveAttempted(true);
    }

    @Then("the employee should be saved successfully")
    public void theEmployeeShouldBeSavedSuccessfully() {
        if (!testContext.isEmployeeSaveAttempted()) {
            throw new AssertionError("Employee save was not attempted.");
        }
        dashboardPage.verifyEmployeeVisible(testContext.getCurrentFirstName(), testContext.getCurrentLastName());
    }

    @And("I should see employee {string} {string} in the table")
    public void iShouldSeeEmployeeInTheTable(String firstName, String lastName) {
        dashboardPage.verifyEmployeeVisible(firstName, lastName);
    }

    @And("the benefit cost calculations should be correct for {int} dependents")
    public void theBenefitCostCalculationsShouldBeCorrectForDependents(Integer dependents) {
        dashboardPage.verifyBenefitCostCalculations(testContext.getCurrentFirstName(), testContext.getCurrentLastName(), dependents);
    }

    @When("I select the first employee row and click edit")
    public void iSelectTheFirstEmployeeRowAndClickEdit() {
        dashboardPage.clickEditOnFirstRow();
    }

    @When("I update the employee details to first name {string}, last name {string}, and {int} dependents")
    public void iUpdateTheEmployeeDetails(String firstName, String lastName, Integer dependents) {
        dashboardPage.updateEmployeeDetails(firstName, lastName, dependents);
    }

    @Then("I click on update button")
    public void iClickOnUpdateButton() {
        dashboardPage.clickUpdateButton();
    }

    @When("I select employee {string} {string} and click delete")
public void iSelectEmployeeAndClickDelete(String firstName, String lastName) {
    dashboardPage.clickDeleteForEmployee(firstName, lastName);
}

    @Then("I click on delete button")
    public void iClickOnDeleteButton() {
        dashboardPage.clickConfirmDeleteButton();
    }

    @Then("I should not see employee {string} {string} in the table")
    public void iShouldNotSeeEmployeeInTheTable(String firstName, String lastName) {
        dashboardPage.verifyEmployeeNotPresentInTable(firstName, lastName);
    }
}
