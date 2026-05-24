--get highest salary
select * from employee order by salary desc limit 1;

--find duplicate email records in a table
select email, count(*) from user
group by email
having count(*)>1

--delete duplicate records from users keeping records from lowest id
delete u1 from user u1
join user u2
where u1.id >u2.id
and u1.email=u2.email

--find all employees who dont have managers

--calculate running total if sales
SELECT sale_date,amount,SUM(amount) OVER (ORDER BY sale_date) AS running_total
FROM sales;

-- find customers who never placed an order
SELECT c from customers c
left join orders o
on o.customerid=c.customerid
where o.customerid is null

--3rd highest salary
select distinct salary
from employee
order by salary desc
limit 1
offset 2

--count number of employees in each department.show department with zero employees too
select d.departmentName, count(e.employeeId) as employeecount
from department d
left join employee e
on d.departmentId = e.departmentId
group by d.departmentId,d.departmentName
order by employeecount desc

--find employee earning more than their manager
select e1.employee
from employee e1
join employee e2
on e1.managerId=e2.id
where e1.sal>e2.sal

--find all dates that appear for 3 or more consecutive days in the login logs table
WITH cte AS (
    SELECT
        login_date,
        ROW_NUMBER() OVER (ORDER BY login_date) AS rn,
        DATE_SUB(login_date, INTERVAL ROW_NUMBER() OVER (ORDER BY login_date) DAY) AS grp
    FROM logins
    GROUP BY login_date  -- remove duplicate dates if any
)
SELECT login_date
FROM cte
WHERE grp IN (
    SELECT grp
    FROM cte
    GROUP BY grp
    HAVING COUNT(*) >= 3
);

--convert rows to columns show sales product for each month
SELECT
    product,
    SUM(CASE WHEN MONTH(sale_date) = 1  THEN amount ELSE 0 END) AS Jan,
    SUM(CASE WHEN MONTH(sale_date) = 2  THEN amount ELSE 0 END) AS Feb,
    SUM(CASE WHEN MONTH(sale_date) = 3  THEN amount ELSE 0 END) AS Mar,
    SUM(CASE WHEN MONTH(sale_date) = 4  THEN amount ELSE 0 END) AS Apr,
    SUM(CASE WHEN MONTH(sale_date) = 5  THEN amount ELSE 0 END) AS May,
    SUM(CASE WHEN MONTH(sale_date) = 6  THEN amount ELSE 0 END) AS Jun,
    SUM(CASE WHEN MONTH(sale_date) = 7  THEN amount ELSE 0 END) AS Jul,
    SUM(CASE WHEN MONTH(sale_date) = 8  THEN amount ELSE 0 END) AS Aug,
    SUM(CASE WHEN MONTH(sale_date) = 9  THEN amount ELSE 0 END) AS Sep,
    SUM(CASE WHEN MONTH(sale_date) = 10 THEN amount ELSE 0 END) AS Oct,
    SUM(CASE WHEN MONTH(sale_date) = 11 THEN amount ELSE 0 END) AS Nov,
    SUM(CASE WHEN MONTH(sale_date) = 12 THEN amount ELSE 0 END) AS Dec
FROM sales
GROUP BY product;

--calculate the avg salary
select avg (salary) from employee

--retrieve n random records
SELECT * FROM employees
ORDER BY RAND()
LIMIT 5;  -- replace 5 with n

-- Find common records between two tables
SELECT * FROM table1
INTERSECT
SELECT * FROM table2;

--Count employees per department with zero
SELECT d.departmentName, COUNT(e.employeeId) AS cnt
FROM department d
LEFT JOIN employee e
ON d.departmentId = e.departmentId
GROUP BY d.departmentId, d.departmentName;

--What is the difference between RANK, DENSE_RANK and ROW_NUMBER?
SELECT name, salary,
    ROW_NUMBER() OVER (ORDER BY salary DESC) AS row_num,
    RANK()       OVER (ORDER BY salary DESC) AS rnk,
    DENSE_RANK() OVER (ORDER BY salary DESC) AS dense_rnk
FROM employee;
<--
ROW_NUMBER — always unique, no ties
RANK — ties get same rank, skips next rank (1,1,3)
DENSE_RANK — ties get same rank, no skip (1,1,2)
-->

--Find top 3 earners per department
WITH cte AS (
    SELECT *,
        DENSE_RANK() OVER (PARTITION BY departmentId ORDER BY salary DESC) AS rnk
    FROM employee
)
SELECT * FROM cte WHERE rnk <= 3;

-- Find running total reset per month (partitioned)
SELECT sale_date, amount,
    SUM(amount) OVER (
        PARTITION BY MONTH(sale_date)
        ORDER BY sale_date
    ) AS monthly_running_total
FROM sales;

--Write a query to find the second highest salary from an Employee table.
   SELECT salary
   FROM (
        SELECT salary , dense_rank() over (order by salary desc)) as rnk
        from employees
        ) t
        where rnk=2;


