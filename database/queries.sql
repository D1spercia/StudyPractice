-- Примеры запросов к studio.db

-- 1. Заказы с клиентом, позицией прайс-листа и этапом
SELECT o.order_id, c.client_name, p.asset_type, p.complexity, o.quantity,
       o.total_price, s.stage_name, o.status, o.deadline
FROM customer_order o
JOIN client c      ON c.client_id = o.client_id
JOIN price_list p  ON p.price_id  = o.price_id
JOIN order_stage s ON s.stage_id  = o.stage_id;

-- 2. Количество заказов на каждом этапе
SELECT s.stage_name, COUNT(o.order_id) AS orders_count
FROM order_stage s
LEFT JOIN customer_order o ON o.stage_id = s.stage_id
GROUP BY s.stage_id, s.stage_name;

-- 3. Результат последней проверки по критериям
SELECT cr.criterion_name, r.result_status, r.comment
FROM check_result r
JOIN criterion cr ON cr.criterion_id = r.criterion_id
WHERE r.check_id = (SELECT MAX(check_id) FROM asset_check);
