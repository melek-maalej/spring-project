Feature: Order

Scenario: valid order
  Given total 100
  When discount 10 applied
  Then result should be 90
