class Node:
    def __init__(self, data):
        self.data = data
        self.next = None

class CircularLinkedList:
    def main(self):

        n1 = self.insert("car 1")
        n2 = self.insert("car 2")
        n3 = self.insert("car 3")

        # Manual Linking (The Circle)
        n1.next = n2
        n2.next = n3
        n3.next = n1

        # Printing logic
        temp = n1
        count = 1

        while count <= 6:
            print(self.trigger(temp), end=" -> ")

            if temp == n3:
                print("(BACK AGAIN) -> ", end="")

            temp = temp.next
            count += 1

        print("null")
    
    # Creating and returning new node in every data given
    def insert(self, data):
        new_node = Node(data)
        return new_node
    
    # Trigger method converting to uppercase the data
    def trigger(self, node):
        if node is None:
            return ""
        return node.data.upper()

# Run main manually
c = CircularLinkedList()
c.main()
