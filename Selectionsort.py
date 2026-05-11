def selection_sort(arr):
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

