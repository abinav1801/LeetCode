# Write your MySQL query statement below
SELECT c.id
FROM Weather c
JOIN Weather y
ON y.recordDate = DATE_SUB(c.recordDate, INTERVAL 1 DAY)
WHERE c.temperature > y.temperature;
