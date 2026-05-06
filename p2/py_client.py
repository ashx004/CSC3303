import win32file
from win32file import *
import sys

# named pipe
pipe = CreateFile(r"\\.\pipe\multi-lang-assignment",
GENERIC_READ | GENERIC_WRITE, 0, None, OPEN_EXISTING, 0, None)

# send language message to server
WriteFile(pipe, bytes("name|python\n".encode("utf-8")))

# messages to be written to the pipe
add_message = bytes("add|6|3\n".encode("utf-8"))
mul_message = bytes("mul|6|3\n".encode("utf-8"))
sub_message = bytes("sub|6|3\n".encode("utf-8"))
div_message = bytes("div|6|3\n".encode("utf-8"))

# write messages to the pipe and then read the response from the pipe
WriteFile(pipe, add_message)
result, data = ReadFile(pipe, 64)
print(f"\033[36mPython: receiving response from C#, add(6, 3) = {data.decode('utf-8')}\n")

WriteFile(pipe, mul_message)
result, data = ReadFile(pipe, 64)
print(f"\033[36mPython: receiving response from C#, mul(6, 3) = {data.decode('utf-8')}\n")

WriteFile(pipe, sub_message)
result, data = ReadFile(pipe, 64)
print(f"\033[36mPython: receiving response from C#, sub(6, 3) = {data.decode('utf-8')}\n")

WriteFile(pipe, div_message)
result, data = ReadFile(pipe, 64)
print(f"\033[36mPython: receiving response from C#, div(6, 3) = {data.decode('utf-8')}\n")

if (len(sys.argv) > 1) and (sys.argv[1] == "end"):
        WriteFile(pipe, bytes("end\n".encode("utf-8")))
else:
        WriteFile(pipe, bytes("close\n".encode("utf-8")))
CloseHandle(pipe)