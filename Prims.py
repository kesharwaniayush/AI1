import sys

def prim(graph, V, labels):
    selected = [False] * V
    selected[0] = True
    edges = 0
    total_cost = 0   

    print("Edge : Weight")

    while edges < V - 1:
        minimum = sys.maxsize
        x = 0
        y = 0

        for i in range(V):
            if selected[i]:
                for j in range(V):
                    if not selected[j] and graph[i][j] != 0:
                        if minimum > graph[i][j]:
                            minimum = graph[i][j]
                            x = i
                            y = j

        print(f"{labels[x]} - {labels[y]} : {graph[x][y]}")
        total_cost += graph[x][y]   
        selected[y] = True
        edges += 1

    print("Total Weight of MST =", total_cost)


# Graph given by you
graph = [
# A  B  C  D  E  F
 [0, 7, 8, 0, 0, 0],  # A
 [7, 0, 3, 6, 0, 0],  # B
 [8, 3, 0, 4, 3, 0],  # C
 [0, 6, 4, 0, 2, 5],  # D
 [0, 0, 3, 2, 0, 2],  # E
 [0, 0, 0, 5, 2, 0]   # F
]

labels = ['A', 'B', 'C', 'D', 'E', 'F']

prim(graph, 6, labels)



'''def selection_sort(arr):
    n = len(arr)

    for i in range(n):
        min_index = i   # assume current index has minimum

        for j in range(i + 1, n):
            if arr[j] < arr[min_index]:
                min_index = j

        # swap
        arr[i], arr[min_index] = arr[min_index], arr[i]

        print(f"Step {i+1} :", arr)


# Example
arr = [64, 25, 12, 22, 11]

print("Original Array:", arr)
selection_sort(arr)
print("Sorted Array:", arr)

'''


