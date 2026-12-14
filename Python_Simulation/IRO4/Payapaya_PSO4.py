# #Initializing my Profile
spp_identity_me_name  = "steven"
spp_identity_me_name_length = len(spp_identity_me_name)  # 6
spp_identity_me_month_val = 5  # May
spp_identity_me_year_key = 2005  # Birth year
spp_identity_table_size = spp_identity_me_month_val + 5  # Formula: Month + 5 = 10
 
 
# ------------------------------ CUSTOM IDENTITY-HASH MAP (SEPARATE CHAINING) OPERATION -----------------------------
# ------------ Since my birth year is 2005 so it's ODD, I implement Separate Chaining using Linked Lists ------------
 
# Node class for linked list chaining
class SPP_me_ChainNode:
    def __init__(self, spp_me_input_key):
        self.spp_llave_value = spp_me_input_key
        self.spp_me_next_link = None
 
# Manual hash table using static array of linked list heads
spp_me_vault_container = [None] * spp_identity_table_size
spp_me_input_history = []  # Track all inputs for search
 
# Custom Hash Function: Index = (User_Input + Identity_Name_Length) % Identity_Table_Size
def spp_calcular_vault_posicion(bai_user_pag_input_integer):
    return (bai_user_pag_input_integer + spp_identity_me_name_length) % spp_identity_table_size
 
# Insert into hash table using Separate Chaining
def spp_insercion_to_the_vault(bai_user_pag_input_integer):
    global spp_me_vault_container, spp_me_input_history
 
    spp_target_posicion = spp_calcular_vault_posicion(bai_user_pag_input_integer)
 
    # Create new node

    spp_fresco_entry = SPP_me_ChainNode(bai_user_pag_input_integer)
 
    # Add to linked list at computed position (Separate Chaining)
    if spp_me_vault_container[spp_target_posicion] is None:
        # No collision - first entry at this position
        spp_me_vault_container[spp_target_posicion] = spp_fresco_entry
        print(f"Data {bai_user_pag_input_integer} stored at vault position {spp_target_posicion} (No collision)")
    else:
        # Collision occurred - chain to existing entry
        spp_current_walker = spp_me_vault_container[spp_target_posicion]
        while spp_current_walker.spp_me_next_link is not None:
            spp_current_walker = spp_current_walker.spp_me_next_link
        spp_current_walker.spp_me_next_link = spp_fresco_entry
        print(f"Data {bai_user_pag_input_integer} stored at vault position {spp_target_posicion} (Collision resolved via chaining)")
 
    # Track in history for search operations
    spp_me_input_history.append(bai_user_pag_input_integer)
 
# Display the hash table structure
def spp_put_on_view_vault_structure():
    print("\n--- Vault Container Structure ---")
    for spp_index_walker in range(spp_identity_table_size):
        print(f"Position {spp_index_walker}: ", end="")
        spp_current_walker = spp_me_vault_container[spp_index_walker]
        if spp_current_walker is None:
            print("[EMPTY]", end="")
        else:
            while spp_current_walker is not None:
                print(f"[{spp_current_walker.spp_llave_value}]", end="")
                if spp_current_walker.spp_me_next_link is not None:
                    print(" -> ", end="")
                spp_current_walker = spp_current_walker.spp_me_next_link
        print()
 
# Search for a value in the hash table
def spp_search_in_vault(bai_input_search_target):
    spp_target_posicion = spp_calcular_vault_posicion(bai_input_search_target)
    spp_current_walker = spp_me_vault_container[spp_target_posicion]
 
    while spp_current_walker is not None:
        if spp_current_walker.spp_llave_value == bai_input_search_target:
            return True
        spp_current_walker = spp_current_walker.spp_me_next_link
    return False
 
 
 
# ------------------- DUAL-STRATEGY SEARCH ENGINE OPERATION -------------------
 
# Linear Search: Sequential search on unsorted input history
def spp_execute_linear_probing(bai_input_search_target):
    global spp_me_input_history
 
    print("\n--- Linear Search Execution ---")
    print(f"Searching for: {bai_input_search_target}")
 
    for spp_probing_index in range(len(spp_me_input_history)):
        spp_actual_value = spp_me_input_history[spp_probing_index]
        print(f"Index {spp_probing_index}: Checking value {spp_actual_value}")
 
        if spp_actual_value == bai_input_search_target:
            print(f"SUCCESS: Target found at index {spp_probing_index}")
            return
 
    print(f"NOT FOUND: Target {bai_input_search_target} not in search history")
 
# Binary Search: Iterative binary search on sorted data
def spp_execute_binary_probing(bai_input_search_target):
    global spp_me_input_history
 
    print("\n--- Binary Search Execution ---")
    print(f"Searching for: {bai_input_search_target}")
 
    # Create sorted copy of history
    spp_sorted_data = sorted(spp_me_input_history)
 
    if not spp_sorted_data:
        print("Search history is empty. Cannot perform binary search.")
        return
 
    print(f"Sorted Data: {spp_sorted_data}")
 
    spp_low_boundary_limit = 0
    spp_high_boundary_limit = len(spp_sorted_data) - 1
    spp_el_paso_counter = 1
 
    while spp_low_boundary_limit <= spp_high_boundary_limit:
        spp_mid_el_puntero = spp_low_boundary_limit + (spp_high_boundary_limit - spp_low_boundary_limit) // 2
        spp_mid_value = spp_sorted_data[spp_mid_el_puntero]
 
        print(f"\nStep {spp_el_paso_counter}:")
        print(f"  Low pointer: {spp_low_boundary_limit} (value: {spp_sorted_data[spp_low_boundary_limit]})")
        print(f"  Mid pointer: {spp_mid_el_puntero} (value: {spp_mid_value})")
        print(f"  High pointer: {spp_high_boundary_limit} (value: {spp_sorted_data[spp_high_boundary_limit]})")
 
        if spp_mid_value == bai_input_search_target:
            print(f"SUCCESS: Target found at sorted index {spp_mid_el_puntero}")
            return
 
        if spp_mid_value < bai_input_search_target:
            print(f"  Target > Mid value: Move Low to {spp_mid_el_puntero + 1}")
            spp_low_boundary_limit = spp_mid_el_puntero + 1
        else:
            print(f"  Target < Mid value: Move High to {spp_mid_el_puntero - 1}")
            spp_high_boundary_limit = spp_mid_el_puntero - 1
 
        spp_el_paso_counter += 1
 
    print(f"\nNOT FOUND: Target {bai_input_search_target} not in sorted data")
 
 
 
# ------------------- MENU SYSTEM -------------------
def maneuver_Hash_Operador():
    while True:
        print("\n--- Bai Select Hash Operador ---")
        print("[I] - Mag Insert Data (to Vault)")
        print("[D] - Mag Display Vault Structure")
        print("[F] - Mag Find Data in Vault")
        print("[B] - Mag Back to Main Menu")
        bai_select_hash_operador = input("Select an operador: ").upper()
 
        if bai_select_hash_operador == "I":
            try:
                bai_user_pag_input_integer = int(input("\nEnter integer for vault insertion: "))
                spp_insercion_to_the_vault(bai_user_pag_input_integer)
            except ValueError:
                print("Please enter a valid integer.")
 
        elif bai_select_hash_operador == "D":
            spp_put_on_view_vault_structure()
 
        elif bai_select_hash_operador == "F":
            try:
                bai_input_search_target = int(input("\nEnter integer to search in vault: "))
                spp_found_out = spp_search_in_vault(bai_input_search_target)
                if spp_found_out:
                    print(f"Data {bai_input_search_target} FOUND in vault!")
                else:
                    print(f"Data {bai_input_search_target} NOT FOUND in vault.")
            except ValueError:
                print("Please enter a valid integer.")
 
        elif bai_select_hash_operador == "B":
            break
        else:
            print("Invalid Operador.")
 
def maneuver_Search_Operador():
    global spp_me_input_history
 
    while True:
        print("\n--- Bai Select Search Operador ---")
        print("[L] - Mag Linear Search - (Unsorted History)")
        print("[B] - Mag Binary Search - (Sorted Data with Pointer Tracking)")
        print("[M] - Mag Back to Main Menu")
        bai_select_search_operator = input("Select an operador: ").upper()
 
        if bai_select_search_operator == "L":
            if not spp_me_input_history:
                print("Search history is empty. Insert data via Hashing first.")
            else:
                try:
                    bai_input_search_target = int(input("\nEnter integer to search: "))
                    spp_execute_linear_probing(bai_input_search_target)
                except ValueError:
                    print("Please enter a valid integer.")
 
        elif bai_select_search_operator == "B":
            if not spp_me_input_history:
                print("Search history is empty. Insert data via Hashing first.")
            else:
                try:
                    bai_input_search_target = int(input("\nEnter integer to search: "))
                    spp_execute_binary_probing(bai_input_search_target)
                except ValueError:
                    print("Please enter a valid integer.")
 
        elif bai_select_search_operator == "M":
            break
        else:
            print("Invalid Operador.")
 
 
 
# ------------------------- MAIN PROGRAM -------------------------
while True:
    print("\n=== Bai Select Main Opcion ===")
    print("[H] - Hashing Operacion (Custom Identity-Hash Map)")
    print("[S] - Search Operacion (Dual-Strategy Search Engine)")
    print("[E] - Exit the Programa")
    bai_main_selection = input("Select an opcion: ").upper()
 
    if bai_main_selection == "H":
        maneuver_Hash_Operador()
    elif bai_main_selection == "S":
        maneuver_Search_Operador()
    elif bai_main_selection == "E":
        for exit in range(5):
            print("\nEXIT THE PROGRAMA.")
        break
    else:
        print("Invalid Opcion.")