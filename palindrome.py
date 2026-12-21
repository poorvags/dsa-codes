import re

s = input("enter string")

s = s.replace(" ","").lower()
s = re.sub(r'[^a-z0-9]', '', s.lower())

left = 0
right = len(s) - 1

is_p = True
while left<right:
    if s[left] != s[right] :
        is_p = False
        break
    left += 1
    right -= 1

if is_p:
    print("Palindrome")
else:
    print("Not a palindrome")
