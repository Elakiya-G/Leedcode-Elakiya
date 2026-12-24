-- Last updated: 12/24/2026, 9:51:12 AM
# Write your MySQL query statement below
SELECT patient_id,
       patient_name,
       conditions
FROM Patients
WHERE conditions LIKE 'DIAB1%'
   OR conditions LIKE '% DIAB1%';