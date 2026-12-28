show databases;

use mydb;

show tables;

select * from customer;
select * from customer_entity;

use jobproof;                       -- JobProof DB로 이동
show tables;                        -- 테이블 목록 보기
desc posting_skill;                 -- posting_skill의 칸 구성 보기
show create table posting_skill;    -- UNIQUE, 외래키까지 전부 보기