class SPP_Valuable:
    def __init__(self, spp_name, spp_weight, spp_value):
        self.spp_name = spp_name
        self.spp_weight = spp_weight
        self.spp_value  = spp_value
        self.spp_ratio= spp_value / spp_weight if spp_weight > 0 else 0

    def __str__(self):
        return f"{self.spp_name} | Weight:{self.spp_weight} | Value:{self.spp_value} | Ratio:{self.spp_ratio:.2f}"

def spp_display_inventory(spp_inventory):
    print("\n========== CLOTHES INVENTORY ==========")
    for spp_item in spp_inventory:
        print(spp_item)
def spp_execute_greedy(spp_inventory,spp_max_capacity):
    print("\n========== GREEDY RESULT ==========")
    spp_sorted = sorted(
        spp_inventory,
        key = lambda x:x.spp_ratio,
        reverse = True
    )

    spp_total_value = 0
    spp_remaining = spp_max_capacity

    for spp_item in spp_sorted:
        if spp_remaining == 0:
            break
        if spp_item.spp_weight <= spp_remaining:
            print(f"100% of {spp_item.spp_name}")

            spp_total_value += spp_item.spp_value
            spp_remaining -= spp_item.spp_weight
        else:
            spp_fraction = spp_remaining/spp_item.spp_weight

            print(f"{spp_fraction * 100:.2f}% of {spp_item.spp_name}")

            spp_total_value += spp_item.spp_value * spp_fraction
            spp_remaining = 0
    print("Maximum Value:", spp_total_value)

def spp_build_tabulation(spp_inventory, spp_max_capacity):
    print("\n========== DP RESULT ==========")
    spp_n = len(spp_inventory)

    spp_dp_matrix = [
        [0 for _ in range(spp_max_capacity + 1)]
        for _ in range(spp_n + 1)
    ]

    for spp_i in range(1, spp_n + 1):
        spp_weight = int(spp_inventory[spp_i-1].spp_weight)
        spp_value = int(spp_inventory[spp_i-1].spp_value)

        for spp_w in range(1, spp_max_capacity + 1):
            if spp_weight <= spp_w:
                spp_take = spp_value + spp_dp_matrix[spp_i - 1][spp_w - spp_weight]
                spp_leave = spp_dp_matrix[spp_i - 1][spp_w]

                spp_dp_matrix[spp_i][spp_w] = max(spp_take, spp_leave)
            else:
                spp_dp_matrix[spp_i] [spp_w] = spp_dp_matrix[spp_i - 1] [spp_w]

    print("Maximum Value: ", spp_dp_matrix[spp_n] [spp_max_capacity])
    print("Items Taken: ")

    spp_w_tracker = spp_max_capacity

    for spp_i in range(spp_n, 0 , - 1):
        if spp_dp_matrix[spp_i] [spp_w_tracker] != spp_dp_matrix[spp_i - 1] [spp_w_tracker]:
            print("100% of", spp_inventory[spp_i - 1].spp_name)
            spp_w_tracker -= int(spp_inventory[spp_i - 1].spp_weight)

spp_inventory_list = [
    SPP_Valuable("Jacket", 4, 5000),
    SPP_Valuable("Tshirt", 1, 1200),
    SPP_Valuable("Jeans", 3, 3000),
    SPP_Valuable("Hoodie", 2, 2500),
    SPP_Valuable("Sneakers", 5, 6000),
    SPP_Valuable("Cap", 1, 800)
]

while True:
    print("\n========== SPP ALGORITHM SIMULATOR ==========")
    print("[1] View Inventory")
    print("[2] Add New Item")
    print("[3] Run Greedy")
    print("[4] Run DP")
    print("[5] Exit")
    spp_choice = input("Choice: ")

    if spp_choice == "1":
        spp_display_inventory(spp_inventory_list)
    elif spp_choice == "2":
        spp_new_name = input("Item Name: ")
        spp_new_weight = float(input("Weight: "))
        spp_new_value = float(input("Value: "))

        spp_inventory_list.append(
            SPP_Valuable(
                spp_new_name,
                spp_new_weight,
                spp_new_value
            )
        )
        print("Item Added.")
    elif spp_choice == "3":
        spp_capacity = float(input("Enter Capacity: "))

        spp_execute_greedy(
            spp_inventory_list,
            spp_capacity
        )
    elif spp_choice == "4":
        spp_capacity = int(input("Enter Capacity: "))

        spp_build_tabulation(
            spp_inventory_list,
            spp_capacity
        )
    elif spp_choice == "5":
        print("\n=== Program Ended. ===")
        break
    else:
        print("Invalid Choice.")