-- 1. Display stores with regionID equal to 'C'
SELECT  
    storeid,
    storezip,
    regionid
FROM store
WHERE regionid LIKE 'C';
-- 'storeid','storezip','regionid'
-- 'S1','60600','C'
-- 'S2','60605','C'

-- 2. Display customers whose names end with 'y'
SELECT
    customerid,
    customername,
    customerzip
FROM customer
WHERE customername LIKE '%y';
-- 'customerid','customername','customerzip'
-- '2-3-444','Tony','60611'


-- 3. Display all unique dates of transactions and rename column
SELECT tdate AS 'All Sales Dates'
FROM salestransaction
GROUP BY tdate;
-- 'All Sales Dates'
-- '2020-01-01'
-- '2020-01-02'


-- 4. Display list of items that are sold and their quantities in a single column,
--    also display corresponding transactionID
SELECT
    CONCAT(productid,'-',quantity) AS 'Prod-Q',
    tid AS 'Transaction'
FROM includes;
-- 'Prod-Q','Transaction'
-- '1X1-1','T111'
-- '1X1-1','T333'
-- '2X2-1','T222'
-- '2X2-2','T444'
-- '3X3-5','T333'
-- '4X4-1','T444'
-- '4X4-4','T555'
-- '5X5-2','T555'
-- '6X6-1','T555'


-- 5. On which weekdays did customer '1-2-333' shop?
SELECT 
    customerid,
    tid, 
    DAYNAME(tdate) AS 'Weekday'
FROM salestransaction
WHERE customerid LIKE '1-2-333';
-- 'customerid','tid','Weekday'
-- '1-2-333','T111','Wednesday'
-- '1-2-333','T333','Thursday'


-- 6. Display all products that have both categoryid as CP and vendorid as PG
SELECT
    productid,
    productname,
    productprice,
    vendorid,
    categoryid
FROM product
WHERE
    categoryid LIKE 'CP' AND
    vendorid LIKE 'PG';
-- 'productid','productname','productprice','vendorid','categoryid'
-- '1X1','Zzz Bag','100.00','PG','CP'


-- 7. Display all products that either have letter 't' or
--    letter 's' in their name but definiately priced less than 99$
SELECT
    productid,
    productname,
    productprice
FROM product
WHERE
    productprice < 99 AND
    (productname LIKE '%t%' OR
    productname LIKE '%s%');
-- answer not shown
