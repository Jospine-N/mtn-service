create table user_account(
id serial primary key,
user_name varchar(50) not null,
gender varchar(1) check (gender in('M','F')),
phoneNumber varchar(10) not null unique
)
create table mobileMoney(
id int primary key,
user_id int references user_account(id),
transaction_id varchar(25) ,
status varchar(25)  check (status in('completed','failed')) ,
transaction_time timestamp default current_timestamp,
balance int default 0,
)
create table momo_pay(
id int primary key,
momo_id int references mobileMoney(id),
merchant_code int unique,
amount int
)
create table mokash(
id int primary key,
momo_id int references mobileMoney(id),
loan_amount int,
loan_date date default current_date,
payment_status varchar(50),
balance_remaining int
)
insert into mobilemoney values
(101,2,'1234567','completed','2025-08-23 12:09:56',21000);
(202,4,'6784567','failed','2026-10-03 01:09:00',10000),
(303,5,'1232367','completed','2025-04-29 10:59:56',1000),
(404,6,'1234567','completed','2026-08-23 17:09:56',300),
(505,8,'1234567','failed','2026-06-23 08:09:56',2130),
(606,7,'1230067','completed','2026-06-20 12:39:26',71000),
(707,10,'9878567','completed','2026-04-23 12:49:06',2000),
(808,9,'9776567','failed','2025-05-26 02:09:56',800)
)
insert into mokash values
(10,15000,'2026-05-15','not paid',15000,101),
(20,100000,'2025-08-10',' paid 90000',10000,202),
(30,1000,'2026-06-20',' paid all',0,303),
(40,25000,'2025-10-28','paid half',12500,303),
(50,5000,'2026-02-05','not paid',5000,101)

insert into momo_pay values
(11,354746,6000,202),
(22,008746,1,505),
(33,358746,23000,606),
(44,350046,8800,808),
(55,309846,34560,303)
select user_name,phonenumber
(case when mobilemoney.id is not null then 1 else 0 end)+
(case when momo_pay.momo_id is not null then 1 else 0 end) +
(case when mokash.momo_id is not null then 1 else 0 end) as total_accounts from
user_account  left join mobilemoney on mobilemoney.user_id=user_account.id
 left join momo_pay on mobilemoney.id = momo_pay.momo_id
  left join mokash on mobilemoney.id = mokash.momo_id
group by user_name,momo_pay.momo_id,mokash.momo_id,phonenumber,mobilemoney.id
;
