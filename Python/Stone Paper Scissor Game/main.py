import random

computer = random.choice([1, -1, 0])

reverseDict = {
    1: "Stone",
    -1: "Paper",
    0: "Scissor"
}

you = int(input("Enter your choice (1 for Stone, -1 for Paper, 0 for Scissor): "))

print(f"You chose {reverseDict[you]}.")
print(f"Computer chose {reverseDict[computer]}.")

if computer == you:
    print("It is a Draw!")

elif computer == 1 and you == 0:
    print("Congratulations, you win!")

elif computer == -1 and you == 1:
    print("Congratulations, you win!")

elif computer == 0 and you == -1:
    print("Congratulations, you win!")

elif computer == 0 and you == 1:
    print("Oops, you lost!")

elif computer == 1 and you == -1:
    print("Oops, you lost!")

elif computer == -1 and you == 0:
    print("Oops, you lost!")

else:
    print("Invalid choice! Please enter 1, -1, or 0.")