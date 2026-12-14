#Initializing my Profile
spp_me_name = "steven"
spp_daybirth = 15 
spp_monthbirth = 5
spp_yearbirth = 2005

stack_LFlimitacion = len(spp_me_name) + 2
queue_FFlimitacion = spp_monthbirth + 3

#-------------------- LIFO OPERATION --------------------
#---------------Identit y-Locked Stack (LIFO)--------------
spp_LF_array = [None] * stack_LFlimitacion
spp_LF_topmost_marcador = -1

def spp_LF_letter_CheckingPush(bai_pag_input_og_stringDataType):
    global spp_LF_topmost_marcador

    if spp_LF_topmost_marcador == stack_LFlimitacion - 1:
        print("The STACK is now FULL bro.")
        return
    
    # Loop through input letters
    for letter_you_input_bro in bai_pag_input_og_stringDataType:
        if letter_you_input_bro in spp_me_name:

            # If at least one letter matches my name, INSERTION immediately
            spp_LF_topmost_marcador += 1
            spp_LF_array[spp_LF_topmost_marcador] = bai_pag_input_og_stringDataType
            print("Data is successfully inserted. Because it is in my name.")
            break  # stop checking further letters
    else:
        print("Data is not inserted. Because it is not in my name.")

def spp_LF_transformation_remove_for_data():
    global spp_LF_topmost_marcador

    if spp_LF_topmost_marcador == -1:
        print("The STACK is now EMPTY bro.")
        return None
    
    remove_the_data = spp_LF_array[spp_LF_topmost_marcador]
    spp_LF_topmost_marcador -= 1

    if spp_daybirth % 2 == 0: #Transformation Logic 
        return remove_the_data.upper()
    else:
        return remove_the_data[::-1] + str(spp_yearbirth)
    
#-------------------- FIFO OPERATION --------------------
#---------------Cyclic-Profile Queue (FIFO)--------------
spp_FF_array = [None] * queue_FFlimitacion
spp_FF_headman = 0
spp_FF_tailman = 0
spp_FF_remaining_slots = 0
spp_FF_running_total = 0

def spp_FF_add_data(bai_pag_input_og_integerDataType):
    global spp_FF_headman, spp_FF_remaining_slots

    if spp_FF_remaining_slots >= queue_FFlimitacion:
        print("The QUEUE is now FULL bro.")
        return
    
    # Circular logic using Modulo (%) 
    bai_value = bai_pag_input_og_integerDataType
    spp_FF_array[spp_FF_headman] = bai_value
    spp_FF_headman = (spp_FF_headman + 1) % queue_FFlimitacion
    spp_FF_remaining_slots += 1
    print("Data now is Inserted Successfully.")

def spp_FF_remove_data():
    global spp_FF_tailman, spp_FF_running_total, spp_FF_remaining_slots
    
    if spp_FF_remaining_slots == 0:
        print("The QUEUE is now EMPTY bro.")
        return None
    
    bai_remove_data = spp_FF_array[spp_FF_tailman]
    spp_FF_tailman = (spp_FF_tailman + 1) % queue_FFlimitacion
    spp_FF_remaining_slots -= 1
    spp_FF_running_total += bai_remove_data

    print("Processed Value: ", bai_remove_data)
    print("Running Total: ", spp_FF_running_total)
    print(f"Remaining Slots: {queue_FFlimitacion - spp_FF_remaining_slots} ")


#------------- Main Method --------------
while True:
    print("\n=== Bai Select Opción ===")
    print("[S] - Stack Operación (LIFO)")
    print("[Q] - Queue Operación (FIFO)")
    print("[E] - Exit the Programa")

    bai_select_og_option = input("Select an opción:").upper()

    if bai_select_og_option == "S":
        while True:
            print("\n--- Bai Select Stack Operador ---")
            print("[A] - Mag Add Data")
            print("[R] - Mag Remove Data")
            print("[B] - Mag Back to Main Menu")

            bai_select_og_operator = input("Select an operador: ").upper()

            if bai_select_og_operator == "A":
                bai_pag_input_og_stringDataType = input("\nEnter a text for adding/storing: ")
                spp_LF_letter_CheckingPush(bai_pag_input_og_stringDataType)

            elif bai_select_og_operator == "R":
                valid_result = spp_LF_transformation_remove_for_data()
                if valid_result:
                    print("Removed to Transformed Data: ", valid_result)

            elif bai_select_og_operator == "B":
                break
            else:
                print("Invalid Operador.")
    
    elif bai_select_og_option == "Q":
        while True:
            print("\n--- Bai Select .Queue Operador ---")
            print("[A] - Mag Add Data")
            print("[R] - Mag Remove Data")
            print("[B] - Mag Back to Menu")

            bai_select_og_operator = input("Select an operador: ").upper()

            if bai_select_og_operator == "A":
                bai_pag_input_og_integerDataType = int(input("\nEnter a number for adding/storing: "))
                spp_FF_add_data(bai_pag_input_og_integerDataType)
                
            elif bai_select_og_operator == "R":
                spp_FF_remove_data()

            elif bai_select_og_operator == "B":
                break
            else:
                print("Invalid Operador.")

    elif bai_select_og_option == "E":
        for e in range(5):
            print("\nEXIT THE PROGRAMA.")
        break
    else:
        print("Invalid Opción.")






    





