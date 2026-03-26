Feature: Employee management on Benefits Dashboard

  Background:
    Given I log in as an employer
    And I am on the Benefits Dashboard page

  Scenario: Add Employee
    When I add an employee with first name "TestFN", last name "TestLN", and 2 dependents
    Then the employee should be saved successfully
    And I should see employee "TestFN" "TestLN" in the table
    And the benefit cost calculations should be correct for 2 dependents

  Scenario: Edit Employee
    When I select the first employee row and click edit
    And I update the employee details to first name "TestFNUpdated", last name "TestLNUpdated", and 3 dependents
    Then I click on update button
    And I should see employee "TestFNUpdated" "TestLNUpdated" in the table

  Scenario: Delete Employee
    When I select employee "TestFNUpdated" "TestLNUpdated" and click delete
    Then I click on delete button
    Then I should not see employee "TestFNUpdated" "TestLNUpdated" in the table
