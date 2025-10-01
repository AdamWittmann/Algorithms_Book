nums = [1,3,4,5,6,10,17,24,35,42,43,50]

def binarySearch(nums, target):
    right = len(nums) -1
    left = 0

    while(left <= right):
        mid = (right + left)//2
        if target == nums[mid]:
            return mid
        elif target < nums[mid]:
            right = mid - 1
        else:
            left = mid + 1
    return -1

if __name__ == "__main__":
    result = binarySearch(nums, 35)
    if result == -1:
        print("Not found")
    else:
        print("At index:",result)