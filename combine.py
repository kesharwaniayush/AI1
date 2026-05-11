import sys


def selection_sort(arr):
    n = len(arr)

    for i in range(n):
        min_index = i

        for j in range(i + 1, n):
            if arr[j] < arr[min_index]:
                min_index = j

        arr[i], arr[min_index] = arr[min_index], arr[i]
        print(f"Step {i + 1}: {arr}")

    return arr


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
    return total_cost


def main():
    print("=== Selection Sort ===")
    arr = [64, 25, 12, 22, 11]
    print("Original Array:", arr)
    sorted_arr = selection_sort(arr.copy())
    print("Sorted Array:", sorted_arr)

    print("\n=== Prim's Minimum Spanning Tree ===")
    graph = [
        [0, 7, 8, 0, 0, 0],
        [7, 0, 3, 6, 0, 0],
        [8, 3, 0, 4, 3, 0],
        [0, 6, 4, 0, 2, 5],
        [0, 0, 3, 2, 0, 2],
        [0, 0, 0, 5, 2, 0],
    ]
    labels = ["A", "B", "C", "D", "E", "F"]
    prim(graph, len(graph), labels)


if __name__ == "__main__":
    main()
