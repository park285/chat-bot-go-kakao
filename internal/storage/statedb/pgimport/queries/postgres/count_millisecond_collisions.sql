SELECT count(*) FROM (
    SELECT FROM {{TABLE}} WHERE {{COLUMN}} IS NOT NULL
    GROUP BY floor(extract(epoch FROM {{COLUMN}}) * 1000)
    HAVING count(DISTINCT {{COLUMN}}) > 1
) AS collided
