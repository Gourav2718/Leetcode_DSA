/* Write your T-SQL query statement below */
SELECT
Department,
Employee,
Salary
FROM
(
    SELECT
    d.name AS Department,
    e.name AS Employee,
    e.salary AS Salary,
    DENSE_RANK() OVER(PARTITION BY d.name ORDER BY e.salary DESC) AS HighestSalary
    FROM Employee e
    LEFT JOIN Department d
    ON e.departmentId = d.id
)t
WHERE HighestSalary = 1