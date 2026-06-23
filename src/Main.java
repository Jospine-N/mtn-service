import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter("MTN service.sql"));
        writer.write("create table user_account(\n" +
                "id serial primary key,\n" +
                "user_name varchar(50) not null,\n" +
                "gender varchar(1) check (gender in('M','F')),\n" +
                "phoneNumber varchar(10) not null unique\n" +
                ")\n" +
                "create table mobileMoney(\n" +
                "id int primary key,\n" +
                "user_id int references user_account(id),\n" +
                "transaction_id varchar(25) ,\n" +
                "status varchar(25)  check (status in('completed','failed')) ,\n" +
                "transaction_time timestamp default current_timestamp,\n" +
                "balance int default 0,\n" +
                ")\n" +
                "create table momo_pay(\n" +
                "id int primary key,\n" +
                "momo_id int references mobileMoney(id),\n" +
                "merchant_code int unique,\n" +
                "amount int\n" +
                ")\n" +
                "create table mokash(\n" +
                "id int primary key,\n" +
                "momo_id int references mobileMoney(id),\n" +
                "loan_amount int,\n" +
                "loan_date date default current_date,\n" +
                "payment_status varchar(50),\n" +
                "balance_remaining int\n" +
                ")");
        writer.newLine();
        writer.write("insert into mobilemoney values\n" +
                "(101,2,'1234567','completed','2025-08-23 12:09:56',21000);\n" +
                "(202,4,'6784567','failed','2026-10-03 01:09:00',10000),\n" +
                "(303,5,'1232367','completed','2025-04-29 10:59:56',1000),\n" +
                "(404,6,'1234567','completed','2026-08-23 17:09:56',300),\n" +
                "(505,8,'1234567','failed','2026-06-23 08:09:56',2130),\n" +
                "(606,7,'1230067','completed','2026-06-20 12:39:26',71000),\n" +
                "(707,10,'9878567','completed','2026-04-23 12:49:06',2000),\n" +
                "(808,9,'9776567','failed','2025-05-26 02:09:56',800)\n" +
            ")");
        writer.newLine();
        writer.write("insert into mokash values\n" +
                "(10,15000,'2026-05-15','not paid',15000,101),\n" +
                "(20,100000,'2025-08-10',' paid 90000',10000,202),\n" +
                "(30,1000,'2026-06-20',' paid all',0,303),\n" +
                "(40,25000,'2025-10-28','paid half',12500,303),\n" +
                "(50,5000,'2026-02-05','not paid',5000,101)\n");
        writer.newLine();
        writer.write("insert into momo_pay values\n" +
                "(11,354746,6000,202),\n" +
                "(22,008746,1,505),\n" +
                "(33,358746,23000,606),\n" +
                "(44,350046,8800,808),\n" +
                "(55,309846,34560,303)");
        writer.newLine();
        //this will display all account a user have if he/she is registered as user only not having mobile money it will count zero the one
        // with account they must have mobilemoney atleast and either momopay or mokash
        writer.write("select user_name,phonenumber\n" +
                "(case when mobilemoney.id is not null then 1 else 0 end)+\n" +
                "(case when momo_pay.momo_id is not null then 1 else 0 end) +\n" +
                "(case when mokash.momo_id is not null then 1 else 0 end) as total_accounts from\n" +
                "user_account  left join mobilemoney on mobilemoney.user_id=user_account.id\n" +
                " left join momo_pay on mobilemoney.id = momo_pay.momo_id\n" +
                "  left join mokash on mobilemoney.id = mokash.momo_id\n" +
                "group by user_name,momo_pay.momo_id,mokash.momo_id,phonenumber,mobilemoney.id\n" +
                ";");
        writer.newLine();
        writer.close();





    }
}