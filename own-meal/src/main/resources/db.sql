use own_meal_manager;

insert into users (id, email, password, username, notification)
VALUES  (1,'vhh@gmail.com', '$2a$12$ftz/0T9QzPtWW775AvONzuTnIulH0DFcXw4/yLLQlsqzKIdHaCW/m', 'vhh', true);
insert into users (id, email, password, username, notification)
VALUES  (2,'nts@gmail.com', '$2a$12$H9G6gtJeSTw/0o/cn17qbeNc8vTjB42gf/hKBd7y5SJrCAyjn1mC6', 'nts', true);

SELECT
    u.id AS userId,
    u.height,
    u.height_unit,
    u.user_goal,
    u.body_fat,
    u.activity_level,
    u.bmr_index,
    u.bmi_index,
    u.calories_index
FROM users u
WHERE u.id = :userId;
INSERT INTO foods (avatar, name, rating_index, verify, protein, fat, sat_fat, trans_fat, carb, sugar, fiber, salt, potassium, calcium, iron, sodium, calories)
VALUES
    ('https://example.com/rice.jpg', 'Rice', 5, TRUE, 6, 0, 0, 0, 50, 0, 0, 0, 0, 0, 0, 0, 260),
    ('https://example.com/egg.jpg', 'Egg', 4, FALSE, 6, 5, 1, 0, 1, 0, 0, 0, 0, 0, 0, 0, 78),
    ('https://example.com/chicken.jpg', 'Chicken', 4, TRUE, 30, 10, 3, 1, 0, 0, 0, 0, 0, 2, 0, 0, 250);

select * from meal_food as mf join foods as f on mf.food_id = f.id join users as u on f.created_by = u.id
where u.username = ? and mf.meal_id = ?;
select * from meal_food as mf join foods as f on mf.food_id = f.id join meals as m on mf.meal_id = m.id
where m.id = ?;

select * from users u join meals m on u.id = m.user_id
where u.username = ?;

select * from meal_food mf join foods f on mf.food_id = f.id join meals m on mf.meal_id = m.id join users u on m.user_id = u.id
where u.username = ?;

select sum(m.calories) as totalCaloriesAllMeal, u.calories_index, sum(m.carb) as totalCarbAllMeal, sum(m.protein) as totalProteinAllMeal, sum(m.fat) as totalFatAllMeal, u.carb_index, u.protein_index, u.fat_index from meals as m join users as u on m.user_id = u.id
where u.username = ? AND m.meal_date = ?;

select * from users u left join weight_log wl on u.id = wl.user_id
where u.username = ? order by wl.log_date desc limit 1;

select mf.id, m.id, f.id FROM meal_food mf left join meals m ON mf.meal_id = m.id left join foods f on mf.food_id = f.id WHERE m.meal_date = ?;
select mf.id, m.id, mf.food_id from meals m left join meal_food mf on m.id = mf.meal_id where m.meal_date = ?;

