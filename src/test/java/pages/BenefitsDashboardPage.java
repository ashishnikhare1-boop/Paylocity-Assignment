package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.assertions.PlaywrightAssertions;
import com.microsoft.playwright.options.AriaRole;

public class BenefitsDashboardPage {
    private final Page page;

    public BenefitsDashboardPage(Page page) {
        this.page = page;
    }

    public Locator getFirstEmployeeRow() {
        return page.locator("#employeesTable tbody tr").first();
    }

    public void waitForDashboard() {
        page.waitForLoadState();
        page.locator("body").waitFor();
        PlaywrightAssertions.assertThat(page.locator("body")).containsText("Benefits Dashboard");
    }

    public void clickAddEmployee() {
        Locator addEmployeeButton = page.locator("#add");

        if (addEmployeeButton.count() == 0) {
            addEmployeeButton = page.getByRole(
                    AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName("Add Employee")
            );
        }

        addEmployeeButton.first().waitFor();
        addEmployeeButton.first().scrollIntoViewIfNeeded();
        addEmployeeButton.first().click();
    }

    public void addEmployee(String firstName, String lastName, int dependents) {
        clickAddEmployee();
        waitForEmployeeModalOrForm();
        fillEmployeeForm(firstName, lastName, dependents);
        clickSave();
    }

    private void waitForEmployeeModalOrForm() {
        Locator firstNameInput = page.locator(
                "#firstName, input[name='firstName'], input[id='FirstName']"
        ).first();
        firstNameInput.waitFor();
    }

    public void fillEmployeeForm(String firstName, String lastName, int dependents) {
        Locator firstNameInput = page.locator(
                "#firstName, input[name='firstName'], input[id='FirstName']"
        ).first();
        Locator lastNameInput = page.locator(
                "#lastName, input[name='lastName'], input[id='LastName']"
        ).first();
        Locator dependentsInput = page.locator(
                "#dependants, #dependents, input[name='dependants'], input[name='dependents'], input[type='number']"
        ).first();

        firstNameInput.waitFor();
        firstNameInput.fill(firstName);
        lastNameInput.fill(lastName);
        dependentsInput.fill(String.valueOf(dependents));
    }

    public void clickSave() {
        Locator modalSaveButton = page.locator(
                ".modal.show button[type='submit'], " +
                ".modal.show button:has-text('Add'), " +
                ".modal.show button:has-text('Save')"
        ).first();

        if (modalSaveButton.count() == 0) {
            modalSaveButton = page.locator(
                    "form button[type='submit'], " +
                    "form button:has-text('Add'), " +
                    "form button:has-text('Save')"
            ).last();
        }

        modalSaveButton.waitFor();
        modalSaveButton.scrollIntoViewIfNeeded();
        modalSaveButton.click();
    }

    public boolean isEmployeeVisibleInTable(String firstName, String lastName) {
        return findEmployeeRow(firstName, lastName).count() > 0;
    }

    public void verifyEmployeeVisible(String firstName, String lastName) {
        PlaywrightAssertions.assertThat(findEmployeeRow(firstName, lastName).first()).isVisible();
    }

    public void verifyEmployeeNotVisible(String firstName, String lastName) {
        PlaywrightAssertions.assertThat(findEmployeeRow(firstName, lastName)).hasCount(0);
    }

    public void editEmployee(String existingFirstName, String existingLastName,
                             String newFirstName, String newLastName, int newDependents) {
        Locator row = findEmployeeRow(existingFirstName, existingLastName).first();
        Locator editButton = row.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Edit"));

        if (editButton.count() == 0) {
            editButton = row.locator("button[aria-label='Edit'], button:has-text('Edit')").first();
        }

        editButton.click();
        waitForEmployeeModalOrForm();
        fillEmployeeForm(newFirstName, newLastName, newDependents);
        clickSave();
    }

    public void deleteEmployee(String firstName, String lastName) {
        Locator row = findEmployeeRow(firstName, lastName).first();
        Locator deleteButton = row.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Delete"));

        if (deleteButton.count() == 0) {
            deleteButton = row.locator("button[aria-label='Delete'], button[title='Delete'], button:has-text('X')").first();
        }

        deleteButton.click();
    }

    public void verifyBenefitCostCalculations(String firstName, String lastName, int dependents) {
        double expectedAnnualCost = 1000 + (dependents * 500);
        double expectedPerPaycheck = expectedAnnualCost / 26.0;
        double expectedNetPay = 2000 - expectedPerPaycheck;

        Locator row = findEmployeeRow(firstName, lastName).first();
        String rowText = row.textContent();

        if (rowText == null) {
            throw new AssertionError("Employee row text is empty");
        }

        assertContainsNumber(rowText, expectedAnnualCost, "annual benefit cost");
        assertContainsNumber(rowText, expectedPerPaycheck, "per paycheck deduction");
        assertContainsNumber(rowText, expectedNetPay, "net pay");
    }

    private void assertContainsNumber(String rowText, double value, String fieldName) {
        String twoDecimals = String.format("%.2f", value);
        String oneDecimal = String.format("%.1f", value);
        String wholeNumber = String.format("%.0f", value);

        if (!(rowText.contains(twoDecimals) || rowText.contains(oneDecimal) || rowText.contains(wholeNumber))) {
            throw new AssertionError(
                    "Expected " + fieldName + " value not found in row. Expected around: "
                            + twoDecimals + ", row text: " + rowText
            );
        }
    }

    private Locator findEmployeeRow(String firstName, String lastName) {
        return page.locator("table tr")
                .filter(new Locator.FilterOptions().setHasText(firstName))
                .filter(new Locator.FilterOptions().setHasText(lastName));
    }

    public void clickEditOnFirstRow() {
        Locator firstRow = getFirstEmployeeRow();
        firstRow.waitFor();
        firstRow.scrollIntoViewIfNeeded();
        firstRow.locator("i.fas.fa-edit").click();
    }

    public void updateEmployeeDetails(String firstName, String lastName, Integer dependents) {
        page.locator("#firstName, input[name='firstName'], input[id='FirstName']").first().fill(firstName);
        page.locator("#lastName, input[name='lastName'], input[id='LastName']").first().fill(lastName);
        page.locator("#dependants, #dependents, input[name='dependants'], input[name='dependents'], input[type='number']").first().fill(String.valueOf(dependents));
    }

    public void clickUpdateButton() {
        page.locator("#updateEmployee").waitFor();
        page.locator("#updateEmployee").scrollIntoViewIfNeeded();
        page.locator("#updateEmployee").click();
    }

    public void clickDeleteForEmployee(String firstName, String lastName) {
        Locator matchingRow = page.locator("#employeesTable tbody tr")
            .filter(new Locator.FilterOptions().setHasText(firstName))
            .filter(new Locator.FilterOptions().setHasText(lastName))
            .first();

        matchingRow.waitFor();
        matchingRow.scrollIntoViewIfNeeded();
        matchingRow.locator("i.fas.fa-times").click();
    }

    public void clickConfirmDeleteButton() {
        Locator deleteButton = page.locator("#deleteEmployee");

        deleteButton.waitFor();
        deleteButton.scrollIntoViewIfNeeded();
        deleteButton.click();
    }

    public void verifyEmployeeNotPresentInTable(String firstName, String lastName) {
        page.waitForLoadState();
        page.waitForTimeout(1000);

        Locator rows = page.locator("#employeesTable tbody tr");

        for (int i = 0; i < rows.count(); i++) {
            String rowText = rows.nth(i).textContent();

            if (rowText != null &&
                rowText.contains(firstName) &&
                rowText.contains(lastName)) {
                throw new AssertionError("Employee still present in table: " + firstName + " " + lastName);
            }
        }
    }

}