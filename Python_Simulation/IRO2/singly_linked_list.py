# Node class
class Node:
    def __init__(self, data):
        self.data = data
        self.next = None  

# Trigger function to convert data to uppercase
def trigger(data):
    return data.upper()

# Insert node at the end
def insert(head, value):
    value = trigger(value) 
    new_node = Node(value)
    if head is None:
        return new_node

    t = head
    while t.next is not None:
        t = t.next
    t.next = new_node
    return head

# Delete first node
def delete(head):
    return None if head is None else head.next

# Display all nodes
def retrieve(head):
    t = head
    while t is not None:
        print(t.data, end=" -> ")
        t = t.next
    print("null")

head = None
head = insert(head, "Steven")
head = insert(head, "Payapaya")
retrieve(head)  
head = insert(head, "Pagulong")
retrieve(head)       
