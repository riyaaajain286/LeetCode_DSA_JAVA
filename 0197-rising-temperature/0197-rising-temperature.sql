# Write your MySQL query statement below
SELECT current.id
FROM Weather current
JOIN Weather previous
ON DATEDIFF(current.recordDate,previous.recordDate)=1
WHERE previous.temperature<current.temperature
ORDER BY id;