# segment-intersection-checker
# Segment Intersection Detection (Algebraic Approach)

## 1. Requirement

Given a set of **N** line segments in a 2D plane defined by their endpoints $[A_i, B_i]$, the objective is to identify all points of intersection between them. 

The algorithm iterates through every pair of segments $([A_i B_i], [A_j B_j])$ to verify if they intersect and, if so, calculates the exact coordinates of the intersection point.



---

## 2. Methodology: Algebraic Solver

The algorithm treats each segment as part of an infinite line and then constrains the solution to the segment's boundaries.

### Step 1: Line Equations
For each segment defined by points $A(x_1, y_1)$ and $B(x_2, y_2)$, the general equation of the line $ax + by + c = 0$ is derived using the determinant:
* $a = y_1 - y_2$
* $b = x_2 - x_1$
* $c = x_1 y_2 - x_2 y_1$

### Step 2: Solving the System
To find the intersection of two lines $L_i$ and $L_j$, we solve the system of linear equations:
$$\begin{cases} a_i x + b_i y + c_i = 0 \\ a_j x + b_j y + c_j = 0 \end{cases}$$

Using **Cramer's Rule**, we calculate the determinants:
* $\Delta = a_i b_j - a_j b_i$
* $\Delta_x = b_i c_j - b_j c_i$
* $\Delta_y = c_i a_j - c_j a_i$

If $\Delta \neq 0$, the lines are not parallel, and the intersection point $C(x_c, y_c)$ is:
$$x_c = \frac{\Delta_x}{\Delta}, \quad y_c = \frac{\Delta_y}{\Delta}$$

### Step 3: Boundary Validation
Since the solution $(x_c, y_c)$ is for infinite lines, we must verify if the point lies strictly within the bounds of **both** original segments:
$$\min(x_{A_i}, x_{B_i}) \le x_c \le \max(x_{A_i}, x_{B_i})$$
$$\min(y_{A_i}, y_{B_i}) \le y_c \le \max(y_{A_i}, y_{B_i})$$
*(The same check is applied for segment $j$)*

---

## 3. Complexity
* **Time Complexity:** $O(N^2)$ – The algorithm performs a brute-force check for every possible pair of segments.
* **Space Complexity:** $O(N)$ – To store the input segments and $O(K)$ for the $K$ intersection points found.
