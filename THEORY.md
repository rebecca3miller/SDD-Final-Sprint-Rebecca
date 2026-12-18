# Application Theory Questions

## Binary Search Tree

### 1. Why does an inorder traversal of a BST return sorted results?

An inorder traversal starts by going through the left side of
the tree, then visits the current node and then the right side.

Since the smaller values are stored on the left and the larger
values are stored on the right, this allows my orders to be
returned from the lowest to highest priority level.

### 2. What happens if you insert values in order (1,2,3,4,5)?

If I insert the values in order, each new value will be placed
on the right side of the previous node.

This makes the tree unbalanced and causes it to act more like
a linked list. This affects performance because it may have
to go through every node to find a specific value.

### 3. What is the difference between average and worst-case time complexity for a BST?

The average time complexity for searching and inserting is
O(log n) when the tree is reasonably balanced.

The worst-case time complexity is O(n) when the tree becomes
unbalanced because it may have to go through every node.

An inorder traversal is O(n) because it visits every node
regardless of whether the tree is balanced or not.

### 4. Where would you place duplicate priority values in your tree?

In my project, I placed duplicate priority values on the
right side of the tree.

I did this because multiple orders can have the same priority
level. I still want each order to be included in the tree
without losing any information.

## Sorting Algorithm

### 1. Explain how your sorting algorithm works using a small example.

For my project, I used insertion sort to sort my products
based on their price and stock.

Insertion sort works by taking each value and comparing it
to the values before it. It moves the values over until the
current value is in the correct position.

For example, if I have the following product prices:

- 50
- 30
- 40

First, 30 is compared to 50 and moved before it.

The list is now:

- 30
- 50
- 40

Next, 40 is compared to 50 and moved before it.

The final sorted list is:

- 30
- 40
- 50

I used ascending order for price and descending order
for stock.

### 2. What is the time complexity of your algorithm?

The best-case time complexity of insertion sort is O(n)
when the values are already sorted.

The average and worst-case time complexity is O(n²)
because it may have to compare and move multiple values
for each item in the list.

### 3. When would your sorting algorithm perform well?

Insertion sort works well with smaller datasets or when
the data is already mostly sorted.

Since my project only uses a small number of products,
insertion sort works well for what I am doing.

### 4. Why is your sorting algorithm ideal or not ideal for very large datasets?

Insertion sort would not be ideal for very large datasets
because the number of comparisons and movements increases
as more items are added.

If my application had thousands of products, an algorithm
such as merge sort would be a better option because it
would generally be more efficient.

## System Design

### 1. Why might you choose to sort data in your application instead of the database?

Sorting data in my application gives me more control over
how the sorting is done.

For this project, it also allowed me to implement my own
sorting algorithm instead of relying on PostgreSQL to
sort the information for me.

For larger datasets, sorting directly in the database
may be more efficient.

### 2. What is one advantage of using a BST in this system?

One advantage of using a BST in my system is that it
allows me to organize orders based on their priority levels.

It also makes it easier to retrieve orders in sorted order
and find the highest and lowest priority levels.

### 3. What is one limitation of your current design?

One limitation of my current design is that my binary
search tree does not automatically balance itself.

If orders are inserted in priority order, the tree can
become unbalanced and less efficient.

If I were to continue working on this project, I could
look into using a self-balancing binary search tree.

## Use of AI During Development

Throughout this project, I used ChatGPT as a tool to help
with the development process. I mainly used it to help
break down the project requirements, troubleshoot errors
and better understand certain parts of my code.

I also used AI to help with implementing some of the
backend functionality, writing unit tests and completing
repetitive coding tasks to make the development process
more efficient.

I tested my code throughout the project using Postman
and JUnit to make sure everything was working as expected.
AI was also helpful when organizing my documentation
and explaining some of the concepts used in my project.