import random
import secrets
import string


def check_strength(password):
    score = 0
    tips = []

    if len(password) >= 8:
        score += 1
    else:
        tips.append("Use at least 8 characters.")

    if len(password) >= 12:
        score += 1
    else:
        tips.append("Use 12 or more characters for extra safety.")

    if any(ch.isupper() for ch in password):
        score += 1
    else:
        tips.append("Add an uppercase letter.")

    if any(ch.islower() for ch in password):
        score += 1
    else:
        tips.append("Add a lowercase letter.")

    if any(ch.isdigit() for ch in password):
        score += 1
    else:
        tips.append("Add a number.")

    if any(ch in string.punctuation for ch in password):
        score += 1
    else:
        tips.append("Add a symbol like @ # $ %.")

    if score <= 2:
        level = "Weak"
    elif score <= 4:
        level = "Medium"
    else:
        level = "Strong"

    return level, score, tips


def generate_password(length):
    lower = string.ascii_lowercase
    upper = string.ascii_uppercase
    digits = string.digits
    symbols = "@#$%&*!?"

    chars = [
        secrets.choice(lower),
        secrets.choice(upper),
        secrets.choice(digits),
        secrets.choice(symbols),
    ]

    all_chars = lower + upper + digits + symbols
    for _ in range(length - 4):
        chars.append(secrets.choice(all_chars))

    random.SystemRandom().shuffle(chars)
    return "".join(chars)


def main():
    while True:
        print("\n===== PASSWORD TOOL =====")
        print("1. Check password strength")
        print("2. Generate a strong password")
        print("3. Exit")
        choice = input("Enter your choice: ").strip()

        if choice == "1":
            password = input("Enter a password to check: ")
            level, score, tips = check_strength(password)
            print(f"\nStrength: {level} ({score}/6)")
            if tips:
                print("Suggestions:")
                for tip in tips:
                    print(f"- {tip}")
            else:
                print("Great! Nothing to improve.")

        elif choice == "2":
            try:
                length = int(input("Password length (8 to 32): "))
            except ValueError:
                print("Please enter a valid number.")
                continue

            if length < 8 or length > 32:
                print("Length must be between 8 and 32.")
            else:
                print("Generated password:", generate_password(length))

        elif choice == "3":
            print("Goodbye!")
            break

        else:
            print("Invalid choice! Enter 1, 2 or 3.")


main()