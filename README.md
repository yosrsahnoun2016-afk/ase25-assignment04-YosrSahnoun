# SmartCater – Ingredient Ordering Service

## Project Description
SmartCater is a simplified catering ingredient-ordering service. Users can browse meals, view required ingredients, place orders, and track their order status. This prototype demonstrates the core functionality of placing an ingredient order while preserving reliability during the program runtime.

## Requirements
- Java 17+ 
- No external libraries required

## Demo Run Example

This demo shows placing an order for a meal and viewing the current orders.

- Demo Walkthrough

1. On start, a menu is displayed with options: View Meals, Place Order, View Orders, Exit.

2. Option 1 displays available meals with ingredients.

3. Option 2 allows placing an order for a selected meal.

4. Option 3 shows all orders placed in the session.

5. Option 4 exits the program.
```text
## Demo Run Example

Welcome to SmartCater!

Menu:
1. View Meals
2. Place Order
3. View Orders
4. Exit
Select an option: 1

Available Meals:
- Rice (Ingredients: Rice, Vegetables, Soy Sauce, Egg)
- Salad (Ingredients: Lettuce, Tomato, Avocado, Dressing)
- Vegan Burger (Ingredients: Vegan Patty, Bun, Lettuce, Mayo)

Menu:
1. View Meals
2. Place Order
3. View Orders
4. Exit
Select an option: 2

Select a meal to order:
1. Rice
2. Salad
3. Vegan Burger
Enter meal number: 1
Order placed successfully for Rice!

Menu:
1. View Meals
2. Place Order
3. View Orders
4. Exit
Select an option: 3

Current Orders:
Order for Rice | Status: CREATED

Menu:
1. View Meals
2. Place Order
3. View Orders
4. Exit
Select an option: 4
Goodbye!

