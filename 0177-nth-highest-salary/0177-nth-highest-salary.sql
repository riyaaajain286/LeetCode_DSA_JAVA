CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN
  RETURN (
      # Write your MySQL query statement below.
      SELECT salary
      FROM(
      SELECT salary,
      DENSE_RANK() OVER(
        ORDER BY salary DESC
      )AS drnk
      FROM Employee
      )AS t
      WHERE drnk=N
      LIMIT 1
  );
END