# Write your MySQL query statement below
select a.name
FROM Employee a
JOIN Employee b ON a.id = b.managerId
GROUP BY a.id HAVING COUNT(*) > 4;