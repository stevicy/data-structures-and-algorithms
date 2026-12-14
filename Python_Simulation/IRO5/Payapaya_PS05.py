# Personalized BST Node
class SPP_Node:
    def __init__(self, spp_input_key, spp_input_data):
        self.spp_node_key = spp_input_key
        self.spp_node_data = spp_input_data
        self.spp_left = None
        self.spp_right = None

# Insert Node
def spp_insert_node(spp_current_root, spp_insert_key, spp_insert_data):

    if spp_current_root is None:
        return SPP_Node(spp_insert_key, spp_insert_data)

    if spp_insert_key < spp_current_root.spp_node_key:
        spp_current_root.spp_left = spp_insert_node(spp_current_root.spp_left, spp_insert_key, spp_insert_data)
    elif spp_insert_key > spp_current_root.spp_node_key:
        spp_current_root.spp_right = spp_insert_node(spp_current_root.spp_right, spp_insert_key, spp_insert_data)
    else:
        print("\nKey already exists. Data updated.")
        spp_current_root.spp_node_data = spp_insert_data

    return spp_current_root

# Search Node
def spp_search_node(spp_current_root, spp_key):

    if spp_current_root is None:
        print("SPP ERROR: Key not found.")
        return

    if spp_key < spp_current_root.spp_node_key:
        spp_search_node(spp_current_root.spp_left, spp_key)

    elif spp_key > spp_current_root.spp_node_key:
        spp_search_node(spp_current_root.spp_right, spp_key)

    else:
        print("\nKey Found!")
        print("Key:", spp_current_root.spp_node_key)
        print("Data:", spp_current_root.spp_node_data)

# Find Minimum Node
def spp_find_min(spp_root):

    while spp_root.spp_left is not None:
        spp_root = spp_root.spp_left

    return spp_root

# Delete Node
def spp_delete_node(spp_current_root, spp_key):

    if spp_current_root is None:
        print("SPP ERROR: Key not found.")
        return None

    if spp_key < spp_current_root.spp_node_key:
        spp_current_root.spp_left = spp_delete_node(
            spp_current_root.spp_left,
            spp_key
        )
    elif spp_key > spp_current_root.spp_node_key:
        spp_current_root.spp_right = spp_delete_node(
            spp_current_root.spp_right,
            spp_key
        )
    else:
        # no left child
        if spp_current_root.spp_left is None:
            return spp_current_root.spp_right

        # no right child
        elif spp_current_root.spp_right is None:
            return spp_current_root.spp_left

        # two children
        spp_successor = spp_find_min(spp_current_root.spp_right)

        spp_current_root.spp_node_key = spp_successor.spp_node_key
        spp_current_root.spp_node_data = spp_successor.spp_node_data

        spp_current_root.spp_right = spp_delete_node(
            spp_current_root.spp_right,
            spp_successor.spp_node_key
        )

    return spp_current_root

# Inorder Traversal
def spp_inorder_traversal(spp_current_root):

    if spp_current_root is not None:

        spp_inorder_traversal(spp_current_root.spp_left)

        print(spp_current_root.spp_node_key, end=" ")

        spp_inorder_traversal(spp_current_root.spp_right)

# User Data Input
def spp_get_data_from_user():
    spp_content = input("Enter content: ")
    spp_status = input("Enter status: ")

    return {
        "content": spp_content,
        "status": spp_status
    }


# MAIN PROGRAM
print("=== SPP BST PROGRAM ===")

# Root Node
spp_root_key = int(input("Enter root key (integer): "))

print("\n-Information Root Data-")
spp_root_data = spp_get_data_from_user()

spp_current_root = SPP_Node(spp_root_key, spp_root_data)  # create root node (constructor)

# Insert Loop
while True:
    spp_choice = input("\nInsert another node? [Yes/No]: ").lower()

    if spp_choice == "no":
        break
    elif spp_choice == "yes":

        spp_key = int(input("Enter root key to insert (integer): "))

        print("\n-Information Root Data-")
        spp_data = spp_get_data_from_user()

        spp_current_root = spp_insert_node(spp_current_root, spp_key, spp_data)

        print("Node inserted.")
    else:
        print("Invalid input.")

# Display Tree
print("\nBST Inorder Traversal:")
spp_inorder_traversal(spp_current_root)

# Search
spp_search_key = int(input("\nEnter root key to search: "))
spp_search_node(spp_current_root, spp_search_key)

# Delete
spp_delete_key = int(input("\nEnter root key to delete (-1 to skip): "))

if spp_delete_key != -1:
    spp_current_root = spp_delete_node(spp_current_root, spp_delete_key)

    print("\nUpdated BST:")
    spp_inorder_traversal(spp_current_root)

print("\n=== Program Ended ===.")