class SPP_NetworkMap:
    def __init__(self):
        self.spp_networkmap = {}

    # Add Connection
    def spp_add_connection(self, spp_source, spp_destination, spp_distance):
        if spp_source not in self.spp_networkmap:
            self.spp_networkmap[spp_source] = {}
        if spp_destination not in self.spp_networkmap:
            self.spp_networkmap[spp_destination] = {}

        self.spp_networkmap[spp_source][spp_destination] = spp_distance
        self.spp_networkmap[spp_destination][spp_source] = spp_distance

    # View Network
    def spp_view_network(self):
        print("\n========== CABADBARAN CITY RIVER RESIDENT NETWORK ==========")
        for spp_place in self.spp_networkmap:
            print(f"\n{spp_place}")
            for spp_neighbor, spp_distance in self.spp_networkmap[spp_place].items():
                print(f" -> {spp_neighbor} = {spp_distance} km")

    # BFS Traversal
    def spp_bfs(self, spp_start):
        if spp_start not in self.spp_networkmap:
            print("Location not found.")
            return
        
        spp_visited = set()
        spp_queue = [spp_start]

        spp_visited.add(spp_start)

        print("\n========== BFS TRAVERSAL ==========")
        while spp_queue:
            spp_current = spp_queue.pop(0)
            print("Visited:", spp_current)

            for spp_neighbor in self.spp_networkmap[spp_current]:

                if spp_neighbor not in spp_visited:
                    spp_visited.add(spp_neighbor)
                    spp_queue.append(spp_neighbor)

    # Dijkstra Algorithm
    def spp_dijkstra(self, spp_start, spp_target):
        if spp_start not in self.spp_networkmap or spp_target not in self.spp_networkmap:
            print("Invalid Location.")
            return

        spp_distance = {}

        for spp_place in self.spp_networkmap:
            spp_distance[spp_place] = float("inf")

        spp_distance[spp_start] = 0

        spp_unvisited = list(self.spp_networkmap.keys())

        while spp_unvisited:
            spp_current = None
            spp_smallest = float("inf")

            for spp_place in spp_unvisited:
                if spp_distance[spp_place] < spp_smallest:
                    spp_smallest = spp_distance[spp_place]
                    spp_current = spp_place

            spp_unvisited.remove(spp_current)

            for spp_neighbor, spp_weight in self.spp_networkmap[spp_current].items():
                spp_new_distance = spp_distance[spp_current] + spp_weight

                if spp_new_distance < spp_distance[spp_neighbor]:
                    spp_distance[spp_neighbor] = spp_new_distance

        print("\n========== SHORTEST PATH ==========")
        print("Start :", spp_start)
        print("Target:", spp_target)
        print("Distance:", spp_distance[spp_target], "km")

# MAIN PROGRAM
spp_data = SPP_NetworkMap()

# Cabadbaran City River Resident Connections
spp_data.spp_add_connection("Kauswagan", "Poblacion 2", 2)
spp_data.spp_add_connection("Poblacion 2", "Poblacion 3", 1)
spp_data.spp_add_connection("Poblacion 3", "Tolosa-Bliss", 2)
spp_data.spp_add_connection("Tolosa-Bliss", "Poblacion 6", 3)
spp_data.spp_add_connection("Poblacion 6", "Poblacion 7", 1)
spp_data.spp_add_connection("Poblacion 7", "Poblacion 9", 3)

while True:
    print("\n========== CABADBARAN RIVER RESIDENT GRAPH SIMULATOR ==========")
    print("[1] View Network")
    print("[2] Add Connection")
    print("[3] BFS Traversal")
    print("[4] Shortest Path")
    print("[5] Exit")
    spp_choice = input("Choice: ")

    if spp_choice == "1":
        spp_data.spp_view_network()
    elif spp_choice == "2":
        spp_source = input("Source: ")
        spp_destination = input("Destination: ")
        spp_distance = int(input("Distance: "))

        spp_data.spp_add_connection(
            spp_source,
            spp_destination,
            spp_distance
        )
        print("Connection Added.")
    elif spp_choice == "3":
        spp_start = input("Starting Location: ")

        spp_data.spp_bfs(spp_start)
    elif spp_choice == "4":
        spp_start = input("Start Location: ")
        spp_target = input("Target Location: ")

        spp_data.spp_dijkstra(spp_start, spp_target)
    elif spp_choice == "5":
        print("\n=== Program Ended. ===")
        break
    else:
        print("Invalid Choice.")