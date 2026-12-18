# Write your MySQL query statement below
SELECT N.id
FROM Weather P
JOIN Weather N
ON DATEDIFF(N.recordDate, P.recordDate) = 1
WHERE P.temperature < N.temperature;