-- Last updated: 12/24/2026, 9:51:35 AM
# Write your MySQL query statement below
SELECT stock_name,
       SUM(
           CASE
               WHEN operation = 'Buy' THEN -price
               WHEN operation = 'Sell' THEN price
           END
       ) AS capital_gain_loss
FROM Stocks
GROUP BY stock_name;