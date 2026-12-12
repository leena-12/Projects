import random

computer = random.choice([1, -1, 0])

names = {
    1: "Stone",
    -1: "Paper",
    0: "Scissor"
}

try:
    you = int(input("Enter your choice (1 for Stone, -1 for Paper, 0 for Scissor): "))
except ValueError:
    you = None

if you not in names:
    print("Invalid choice! Please enter 1, -1, or 0.")
else:
    print(f"You chose {names[you]}.")
    print(f"Computer chose {names[computer]}.")

    if computer == you:
        print("It is a Draw!")
    elif (you == 1 and computer == 0) or (you == 0 and computer == -1) or (you == -1 and computer == 1):
        print("Congratulations, you win!")
    else:
        print("Oops, you lost!")