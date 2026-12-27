-- ========================================================
-- 1378. Replace Employee ID With The Unique Identifier
-- Difficulty : Easy
-- Language   : MySQL
-- Solution   : #3
-- Runtime    : 1351 ms (Beats 59%)
-- Memory     : 0B (Beats 100%)
-- Link       : https://leetcode.com/problems/replace-employee-id-with-the-unique-identifier/
-- ========================================================


select u.unique_id,e.name from Employees as e Left Join  EmployeeUNI as u on u.id=e.id;