class SPP_Record:
    def __init__(self, spp_id, spp_grade, spp_name):
        self.spp_id = spp_id
        self.spp_grade = spp_grade
        self.spp_name = spp_name
    def __str__(self):
        return f"ID: {self.spp_id} | Grade: {self.spp_grade} | Name: {self.spp_name}"

# Insertion Sort (Ascending by ID)
def spp_insertion_sort(spp_list):
    for spp_i in range(1, len(spp_list)):
        spp_key = spp_list[spp_i]
        spp_j = spp_i - 1

        while spp_j >= 0 and spp_list[spp_j].spp_id > spp_key.spp_id:
            spp_list[spp_j + 1] = spp_list[spp_j]
            spp_j -= 1

        spp_list[spp_j + 1] = spp_key

    print("\n[!] Sorted by ID Successfully.")

# Merge Sort (Descending by Grade)
def spp_merge_sort(spp_list):
    if len(spp_list) > 1:
        spp_mid = len(spp_list) // 2

        spp_left = spp_list[:spp_mid]
        spp_right = spp_list[spp_mid:]

        spp_merge_sort(spp_left)
        spp_merge_sort(spp_right)

        spp_i = spp_j = spp_k = 0

        while spp_i < len(spp_left) and spp_j < len(spp_right):

            if spp_left[spp_i].spp_grade >= spp_right[spp_j].spp_grade:
                spp_list[spp_k] = spp_left[spp_i]
                spp_i += 1
            else:
                spp_list[spp_k] = spp_right[spp_j]
                spp_j += 1

            spp_k += 1

        while spp_i < len(spp_left):
            spp_list[spp_k] = spp_left[spp_i]
            spp_i += 1
            spp_k += 1

        while spp_j < len(spp_right):
            spp_list[spp_k] = spp_right[spp_j]
            spp_j += 1
            spp_k += 1

def spp_display(spp_list):
    print("\n--- Current Dataset ---")
    for spp_item in spp_list:
        print(spp_item)
    print("-----------------------")

def spp_main():
    # 7 Pre-filled Records
    spp_data = [
        SPP_Record(105, 88.5, "Steven"),
        SPP_Record(101, 92.0, "Kyle"),
        SPP_Record(107, 75.5, "Karl"),
        SPP_Record(103, 95.0, "Jherick"),
        SPP_Record(106, 84.0, "Ceejay"),
        SPP_Record(102, 90.5, "Timothy"),
        SPP_Record(104, 79.0, "Crasco")
    ]
    while True:
        spp_display(spp_data)

        print("[1] Sort by ID (Quadratic)")
        print("[2] Sort by Grade (Merge)")
        print("[3] Add Record")
        print("[4] Exit")
        spp_choice = input("Choice: ").strip()

        if spp_choice == "1":
            spp_insertion_sort(spp_data)
        elif spp_choice == "2":
            spp_merge_sort(spp_data)
            print("\n[!] Sorted by Grade Successfully.")
        elif spp_choice == "3":
            try:
                spp_id = int(input("Enter ID: "))
                spp_grade = float(input("Enter Grade: "))
                spp_name = input("Enter Name: ")

                spp_data.append(SPP_Record(spp_id, spp_grade, spp_name))

                print("Record Added Successfully.")
            except:
                print("Invalid Input.")
        elif spp_choice == "4":
            print("\n---Program Ended.---")
            break
        else:
            print("Invalid Choice.")
spp_main()