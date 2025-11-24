# Title: Find the Minimum Pendrive Size Needed for N Videos

# Description:
# Write a program that accepts N integers representing the sizes of N videos (in MB) as input. A boy wants to store all these videos in a single pendrive. Pendrives are available in sizes that are powers of two (i.e., sizes of 2^K MB, where K ≥ 0). Your task is to find and print the minimum size of the pendrive (in MB) required to store all the N videos.

# Input Format:

# The first line contains the integer N, the number of videos.

# The second line contains N integers separated by space, representing the sizes of the N videos.

# Output Format:

# Print a single integer: the minimum pendrive size (in MB) required.

# Boundary Conditions:

# 1 ≤ N ≤ 100

# 1 ≤ Size of each video (in MB) ≤ 10^6

# Example Input/Output 1:

# text
# 7
# 51 64 80 54 43 27 89
# Output:

# text
# 512
# Total size = 408. The next power of two is 512.

# Example Input/Output 2:

# text
# 1
# 64
# Output:

# text
# 64


def min_pendrive_size(video_sizes):
    total_size = sum(video_sizes)
    size = 1
    while size < total_size:
        size *= 2
    return size

n = int(input())  # Number of videos
arr = list(map(int, input().split()))  # Space-separated video sizes on one line

print(min_pendrive_size(arr))
