n = int(input("enter array size"))
target = int(input("enter the target value"))
nums = []
for i in range(n):
    nums.append(int(input(f"enter element {i}: ")))
    
j = 0

while j<n-1:
    k = j+1
    while k<n:
        if nums[j]+nums[k]==target :
            print(j, k)
            break
        k+=1
    j+=1

    # tc = n^2
