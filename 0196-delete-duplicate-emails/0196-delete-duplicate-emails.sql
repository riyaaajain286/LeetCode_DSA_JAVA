# Write your MySQL query statement below
DELETE p1
FROM Person p1
JOIN Person p2
-- This matches rows having the same email.
ON p1.email=p2.email
-- Delete the row whose ID is greater than another row's ID for the same email.
AND p1.id>p2.id;