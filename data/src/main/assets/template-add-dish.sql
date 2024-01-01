-- Inserting new dish
INSERT INTO "Dish" ("dishId", "name", "description", "url", "isSelected") VALUES (43, 'Pittige kippensoep', 'kippenbouillon, kippenvlees, rode peper, gember, knoflook, lente-ui, sojasaus, sesamolie', NULL, 0);

-- Inserting new ingredients if needed
INSERT INTO "Ingredient" ("ingredientId", "name")
SELECT COALESCE((SELECT MAX("ingredientId") FROM "Ingredient")+1, 164), 'kippenbouillon'
WHERE NOT EXISTS (SELECT 1 FROM "Ingredient" WHERE LOWER("name") = 'kippenbouillon');

INSERT INTO "Ingredient" ("ingredientId", "name")
SELECT COALESCE((SELECT MAX("ingredientId") FROM "Ingredient")+1, 165), 'kippenvlees'
WHERE NOT EXISTS (SELECT 1 FROM "Ingredient" WHERE LOWER("name") = 'kippenvlees');

INSERT INTO "Ingredient" ("ingredientId", "name")
SELECT COALESCE((SELECT MAX("ingredientId") FROM "Ingredient")+1, 166), 'rode peper'
WHERE NOT EXISTS (SELECT 1 FROM "Ingredient" WHERE LOWER("name") = 'rode peper');

INSERT INTO "Ingredient" ("ingredientId", "name")
SELECT COALESCE((SELECT MAX("ingredientId") FROM "Ingredient")+1, 167), 'gember'
WHERE NOT EXISTS (SELECT 1 FROM "Ingredient" WHERE LOWER("name") = 'gember');

INSERT INTO "Ingredient" ("ingredientId", "name")
SELECT COALESCE((SELECT MAX("ingredientId") FROM "Ingredient")+1, 168), 'knoflook'
WHERE NOT EXISTS (SELECT 1 FROM "Ingredient" WHERE LOWER("name") = 'knoflook');

INSERT INTO "Ingredient" ("ingredientId", "name")
SELECT COALESCE((SELECT MAX("ingredientId") FROM "Ingredient")+1, 169), 'lente-ui'
WHERE NOT EXISTS (SELECT 1 FROM "Ingredient" WHERE LOWER("name") = 'lente-ui');

INSERT INTO "Ingredient" ("ingredientId", "name")
SELECT COALESCE((SELECT MAX("ingredientId") FROM "Ingredient")+1, 170), 'sojasaus'
WHERE NOT EXISTS (SELECT 1 FROM "Ingredient" WHERE LOWER("name") = 'sojasaus');

INSERT INTO "Ingredient" ("ingredientId", "name")
SELECT COALESCE((SELECT MAX("ingredientId") FROM "Ingredient")+1, 171), 'sesamolie'
WHERE NOT EXISTS (SELECT 1 FROM "Ingredient" WHERE LOWER("name") = 'sesamolie');

-- Inserting or retrieving existing ingredients for new dish in cross reference table
INSERT INTO "DishIngredientCrossRef" ("dishId", "ingredientId")
VALUES
  ((SELECT "dishId" FROM "Dish" WHERE "name" = 'Pittige kippensoep'),
   COALESCE((SELECT "ingredientId" FROM "Ingredient" WHERE LOWER("name") = 'kippenbouillon'), (SELECT MAX("ingredientId") FROM "Ingredient")+1)),

  ((SELECT "dishId" FROM "Dish" WHERE "name" = 'Pittige kippensoep'),
   COALESCE((SELECT "ingredientId" FROM "Ingredient" WHERE LOWER("name") = 'kippenvlees'), (SELECT MAX("ingredientId") FROM "Ingredient")+2)),

  ((SELECT "dishId" FROM "Dish" WHERE "name" = 'Pittige kippensoep'),
   COALESCE((SELECT "ingredientId" FROM "Ingredient" WHERE LOWER("name") = 'rode peper'), (SELECT MAX("ingredientId") FROM "Ingredient")+3)),

  ((SELECT "dishId" FROM "Dish" WHERE "name" = 'Pittige kippensoep'),
   COALESCE((SELECT "ingredientId" FROM "Ingredient" WHERE LOWER("name") = 'gember'), (SELECT MAX("ingredientId") FROM "Ingredient")+4)),

  ((SELECT "dishId" FROM "Dish" WHERE "name" = 'Pittige kippensoep'),
   COALESCE((SELECT "ingredientId" FROM "Ingredient" WHERE LOWER("name") = 'knoflook'), (SELECT MAX("ingredientId") FROM "Ingredient")+5)),

  ((SELECT "dishId" FROM "Dish" WHERE "name" = 'Pittige kippensoep'),
   COALESCE((SELECT "ingredientId" FROM "Ingredient" WHERE LOWER("name") = 'lente-ui'), (SELECT MAX("ingredientId") FROM "Ingredient")+6)),

  ((SELECT "dishId" FROM "Dish" WHERE "name" = 'Pittige kippensoep'),
   COALESCE((SELECT "ingredientId" FROM "Ingredient" WHERE LOWER("name") = 'sojasaus'), (SELECT MAX("ingredientId") FROM "Ingredient")+7)),

  ((SELECT "dishId" FROM "Dish" WHERE "name" = 'Pittige kippensoep'),
   COALESCE((SELECT "ingredientId" FROM "Ingredient" WHERE LOWER("name") = 'sesamolie'), (SELECT MAX("ingredientId") FROM "Ingredient")+8));