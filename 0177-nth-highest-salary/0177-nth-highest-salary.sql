CREATE FUNCTION getNthHighestSalary(N INT) RETURNS INT
BEGIN
  DECLARE pos INT;
  SET pos=N-1;
  RETURN (
      # Write your MySQL query statement below.
      SELECT DISTINCT salary 
      FROM Employee
      ORDER BY salary DESC
    --   LIMIT = How many rows do I want?
    --   OFFSET = How many rows should I skip first?
      LIMIT 1 OFFSET pos
  );
END