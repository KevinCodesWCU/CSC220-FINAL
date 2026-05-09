---Project Summary
This project is a simple mini expression compiler written in Java.
This project tokenizes user input, in form of an expression, and checks whether the input follows correct grammer rules using recursive descent parsing


---Example Inputs
Depending on what your IDE is, just hit some "run" button, or just bash it like I do with javac compiler.java and then java compiler while in the directory of the file

test expression = 3 + 5 * (2-1)

Ouput:

Tokens:[3, +, 5, *, (, 2, -, 1, )]
--Tree will appear here
Evaluation Result: 8

---Output (if error)

test expression = 2 +

Output:
Expected number or '(' at position 2

I formatted this project so it catches several issues. Its possible Ive missed some.
