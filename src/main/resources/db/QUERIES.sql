------------------------------------------
--SEQUENCES
------------------------------------------
create sequence sq_userdb;
create sequence sq_roledb;
create sequence sq_tokendb;

create sequence sq_language;
create sequence sq_datatype;
create sequence sq_tabledb;
create sequence sq_columndb;
create sequence sq_indexdb;

alter table language modify active boolean null;

------------------------------------------
--QUERIES
------------------------------------------
UPDATE USERDB set ENABLED = true;
COMMIT;
UPDATE TOKENDB set ENABLED = TRUE WHERE id = 1;
COMMIT;


select * from DATATYPE order by 1;
select * from TABLEDB order by 1;
select * from COLUMNDB order by 1;
select * from TABLEDB_COLUMNDB order by 1,3;
select * from INDEXDB order by 1;
select * from INDEXDB_COLUMNDB order by 1,2,4;


select B.CODE, D.POSITION, C.CODE, A.CODE, C.DATA_LENGTH,
D.PRIMARY_KEY P, D.UNIQUE_INDEX U, D.MANDATORY O, D.INCREMENTAL A, BB.CODE FK_TABLEDB, CC.CODE FK_COLUMNDB, D.DEFAULT_VALUE, D.VALID_VALUE
from  DATATYPE A, TABLEDB B, COLUMNDB C, TABLEDB_COLUMNDB D, TABLEDB BB, COLUMNDB CC
where A.ID = C.DATATYPE_ID AND
      B.ID = D.TABLEDB_ID AND
      C.ID = D.COLUMNDB_ID AND
      D.FK_TABLEDB_ID = BB.ID (+) AND
      D.FK_COLUMNDB_ID = CC.ID (+)
and B.id = 6
order by B.ID, D.POSITION;



select A.CODE, D.CODE, B.POSITION, E.CODE, C.UNIQUE_INDEX U
from  INDEXDB A, INDEXDB_COLUMNDB B, TABLEDB_COLUMNDB C, TABLEDB D, COLUMNDB E
where A.ID = B.INDEXDB_ID AND
      A.TABLEDB_ID = B.TABLEDB_ID AND
      B.TABLEDB_ID = C.TABLEDB_ID AND
      B.COLUMNDB_ID = C.COLUMNDB_ID AND
      C.TABLEDB_ID = D.ID AND
      C.COLUMNDB_ID = E.ID 
order by A.ID, B.POSITION;


