/* Write your T-SQL query statement below */
SELECT
FirstName,
LastName,
city,
state
FROM Person p
LEFT JOIN Address a
ON p.personId = a.personId