# Global array and size
arr = [None] * 5
size = 0

# Trigger function
def trigger(data):
    return data.upper()

# Insert with RIGHT shift
def insert(index, data):
    global size
    if index <= size:
        # Shift elements to the right
        for i in range(size, index, -1):
            arr[i] = arr[i - 1]
        arr[index] = trigger(data)
        size += 1

# Retrieve existing elements
def retrieve():
    print("\nRetrieve:")
    for i in range(size):
        print(f"Index {i} : {arr[i]}")

# Delete with LEFT shift
def delete(index):
    global size
    if index < size:
        print(f"\nDeleted: {arr[index]}")
        for i in range(index, size - 1):
            arr[i] = arr[i + 1]
        size -= 1

# Main program
insert(0, "Steven")
insert(0, "Jherick")
insert(1, "Kyle")

retrieve()
delete(0)
retrieve()
