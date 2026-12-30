# Write your MySQL query statement below
select t.id from weather as t
join weather as y
on DATEDIFF(t.recordDate, y.recordDate)=1
where t.temperature > y.temperature