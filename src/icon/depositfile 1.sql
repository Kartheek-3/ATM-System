SELECT * FROM bankingsystem.deposit;
delete  from bankingsystem.deposit where amount='10,000';
SET SQL_SAFE_UPDATES = 0;
commit;