def user_info():
    name = input("Enter a name: ")
    age = int(input("Enter age: "))
    program = input("Enter program: ")

    print("\n--- Personal Profile ---")
    print("Name: ", name)
    print("Age: ", age)
    
    if program == "BSIT":
        print(f"Program: {program} 2nd year student.")
    elif program == "BSCpE":
        print(f"Program: {program} 2nd year student.")
    else:
        print(f"Program: {program}")

def user_scores(num_scores):
    grade = []

    for i in range(num_scores):
        score = int(input("Enter scores: "))

        if score >= 90:
            letter = "A"
        elif score >= 85:
            letter = "B"
        elif score >= 70:
            letter = "C"
        elif score >= 60:
            letter = "D"
        else:
            letter = "F"
        
        grade.append(letter)

    print("Score Result: ", grade)

for run in range(2):
    print(f"\n===== SIMULATION {run + 1} =====")

    user_info()
    num_scores = int(input("\nHow many score do you want to enter? "))
    user_scores(num_scores)