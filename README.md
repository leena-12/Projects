Projects
Small programs in Python and Java that I wrote while learning programming and object-oriented design. Each project has its own folder and runs on its own.

Contents
Project overview

Python projects

Java projects

Repo structure

About me

Project overview
Project	Language	What it does
Stone Paper Scissor Game	Python	Play Stone Paper Scissor against the computer
Password Checker	Python	Rates password strength, gives tips and generates strong passwords
ATM Machine	Java	Menu-driven ATM with balance check, deposit and withdrawal
Student Manager	Java	Stores student marks, finds students by roll number and shows the topper
Text Analyzer	Java	Counts vowels, consonants and words, reverses text and checks for palindromes
Python projects
Stone Paper Scissor Game
You pick a move, the computer picks one at random, and the program tells you whether you won, lost or drew.

Features

The computer's move is chosen randomly

Shows both your choice and the computer's choice

Announces a win, loss or draw: Stone beats Scissor, Scissor beats Paper, Paper beats Stone

Handles invalid input (letters, or numbers other than 1, -1 and 0) without crashing

Example

text
Enter your choice (1 for Stone, -1 for Paper, 0 for Scissor): 1
You chose Stone.
Computer chose Scissor.
Congratulations, you win!
Run

text
cd "Python/Stone Paper Scissor Game"
python main.py
Concepts used: the random module, dictionaries, conditionals, and input handling with try / except.

Password Checker
Checks how strong a password is, explains how to improve it, and can generate a strong random password.

Features

Scores a password on length, uppercase, lowercase, digits and symbols

Labels it Weak, Medium or Strong and lists what is missing

Generates random passwords of 8 to 32 characters, always including one of each character type

Uses the secrets module, which is designed for security-sensitive randomness

Example

text
===== PASSWORD TOOL =====
1. Check password strength
2. Generate a strong password
3. Exit
Enter your choice: 1
Enter a password to check: leena123

Strength: Medium (3/6)
Suggestions:
- Use 12 or more characters for extra safety.
- Add an uppercase letter.
- Add a symbol like @ # $ %.
Run

text
cd "Python/Password Checker"
python password_tool.py
Concepts used: functions and return values, loops, string methods such as isupper and isdigit, any(), the string and secrets modules, and menu loops with break and continue.

Java projects
ATM Machine
A menu-driven ATM simulation built around a BankAccount class.

Features

Check balance, deposit and withdraw from a menu

Rejects zero or negative amounts

Blocks withdrawals larger than the balance

Keeps running until you choose Exit

Example

text
===== ATM MENU =====
1. Check balance
2. Deposit
3. Withdraw
4. Exit
Enter your choice: 3
Enter amount to withdraw: 5000
Insufficient balance!
Run

text
cd "Java/ATM machine"
javac Main.java
java Main
Concepts used: classes and objects, constructors, encapsulation with private fields, do-while loops and switch.

Student Manager
Stores student records in a list and calculates totals, percentages and grades.

Features

Add a student with a roll number, name and marks in three subjects

Rejects duplicate roll numbers and marks outside 0 to 100

View all students, or search for one by roll number

Show the topper

Grades: A (80% and above), B (60% and above), C (40% and above), F (below 40%)

Example

text
===== STUDENT MANAGER =====
Enter your choice: 1
Roll number: 1
Name: Leena
Marks in subject 1: 85
Marks in subject 2: 90
Marks in subject 3: 78
Student added.

Enter your choice: 2
Roll: 1 | Name: Leena | Total: 253 | Percentage: 84.33% | Grade: A
Run

text
cd "Java/Student Manager"
javac Main.java
java Main
Concepts used: ArrayList of objects, searching and finding a maximum, input checking with try / catch, and reusable helper methods.

Text Analyzer
Reads a word or sentence and reports simple facts about it.

Features

Counts vowels, consonants and words

Prints the text reversed

Checks whether the text is a palindrome

Example

text
Enter a word or sentence: Madam

Vowels     : 2
Consonants : 3
Words      : 1
Reversed   : madaM
Palindrome : Yes
Run

text
cd "Java/Text Analyzer"
javac Main.java
java Main
Concepts used: String methods such as charAt and toLowerCase, loops over characters, and string reversal.

How to run
Python projects

Install Python 3 from python.org.

Open a terminal in the repo folder and use the cd and python commands shown under each project.

Java projects

Install the JDK (Java Development Kit).

Open a terminal in the repo folder and use the cd, javac and java commands shown under each project.

The class name Main is case-sensitive, so type java Main with a capital M.

Repo structure
text
Projects/
├── Java/
│   ├── ATM machine/
│   │   └── Main.java
│   ├── Student Manager/
│   │   └── Main.java
│   └── Text Analyzer/
│       └── Main.java
├── Python/
│   ├── Password Checker/
│   │   └── password_tool.py
│   └── Stone Paper Scissor Game/
│       └── main.py
├── .gitignore
└── README.md
About me
I'm Leena Kinkar, a B.Tech Computer Science student at J D College of Engineering & Management, Nagpur. I'm building my programming and problem-solving skills, and this repo is where I keep what I build.

GitHub: github.com/leena-12 | LinkedIn: linkedin.com/in/leena-kinkar
