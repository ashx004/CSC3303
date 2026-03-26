# Name: Ashton Harrell
# Date: 3/13/26

# entry point
def main():
    # grab user input
    numbers = input("Enter single digit comma separated numbers: ")
    # process user input
    list = []
    num_str = ""
    for ch in numbers:
        if ch != ',':
            list.append(int(ch))
    # format user input
    for i in range(len(list)):
        num_str += str(list[i])
        if i + 1 != len(list):
            num_str += ", "
    # print information about user input
    print(f"Your numbers are: [{num_str}]")
    print(f"Minimum number is: {min(list)}")
    print(f"Average is: {avg(list)}")
    
# returns the minimum number in a list
def min(list):
    min = list[0]
    for val in list:
        if val < min:
            min = val
    return val

# returns the average of the numbers in a list
def avg(list):
    sum = 0
    count = 0
    for val in list:
        sum += val
        count += 1
    return (float) (sum / count)

if __name__ == "__main__":
    main()
