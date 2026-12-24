-- Last updated: 12/24/2026, 9:51:08 AM
# Write your MySQL query statement below
SELECT u.name,
       SUM(t.amount) AS balance
FROM Users u
JOIN Transactions t
ON u.account = t.account
GROUP BY u.account, u.name
HAVING SUM(t.amount) > 10000;