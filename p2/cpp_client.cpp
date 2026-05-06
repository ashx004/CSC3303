// Name: Ashton Harrell
// Date: 3/20/25
// Description: C++ client for IPC to a C# server

// directives
#include <iostream>
#include <windows.h>
#include <string>

using namespace std;

// entry point
int main(int argc, char** argv) {
	// named pipe creation. takes an LPCSTR, not LPCWSTR (CreateFileA takes the latter)
	HANDLE pipe = CreateFile((LPCSTR)"\\\\.\\pipe\\multi-lang-assignment", 
			GENERIC_READ | GENERIC_WRITE, 0, NULL, OPEN_EXISTING, 0, NULL);
	
	// messages to be written to the pipe 
	const char* end_message;
	const char* message = "name|C++\n";
	const char* add_message = "add|80|400\n";
	const char* mul_message = "mul|84|4\n";
	const char* sub_message = "sub|8|4489\n";
	const char* div_message = "div|8|4\n";
	const char* close_message = "close\n";

	// buffers and other variables needed for CreateFile/ReadFile
	DWORD bytesWritten, bytesRead;
	char add_buffer[256], sub_buffer[256], mul_buffer[256], div_buffer[256];

	// write language message to pipe
	WriteFile(
		pipe,
		message,
		strlen(message),
		&bytesWritten,
		NULL
	);

	// go back and forth writing to the pipe and then reading the operation result from the pipe
	WriteFile(
		pipe,
		add_message, 
		strlen(add_message),
		&bytesWritten,
		NULL
	);

    ReadFile(
		pipe,
		add_buffer,
		sizeof(add_buffer) - 1, 
		&bytesRead, 
		NULL
	);
    cout << "\033[32m" << "C++: receiving response from C#, add(80, 400) = " << add_buffer << endl << endl;

	WriteFile(
		pipe,
		mul_message, 
		strlen(mul_message),
		&bytesWritten,
		NULL
	);

    ReadFile(
		pipe,
		mul_buffer,
		sizeof(mul_buffer) - 1, 
		&bytesRead, 
		NULL
	);
    cout << "\033[32m" << "C++: receiving response from C#, mul(84, 4) = " << mul_buffer << endl << endl;

	WriteFile(
		pipe,
		sub_message, 
		strlen(sub_message),
		&bytesWritten,
		NULL
	);

    ReadFile(
		pipe,
		sub_buffer,
		sizeof(sub_buffer) - 1, 
		&bytesRead, 
		NULL
	);
    cout << "\033[32m" << "C++: receiving response from C#, sub(8, 4489) = " << sub_buffer << endl << endl;

	WriteFile(
		pipe,
		div_message, 
		strlen(div_message),
		&bytesWritten,
		NULL
	);

    ReadFile(
		pipe,
		div_buffer,
		sizeof(div_buffer) - 1, 
		&bytesRead, 
		NULL
	);
    cout << "\033[32m" << "C++: receiving response from C#, div(8, 4) = " << div_buffer << endl << endl;

	// close the server only if we pass the end argument to cli on execution
	if (argc > 1 && strcmp(argv[1], "end") == 0) {
		end_message = "end\n";
		WriteFile(
			pipe,
			end_message, 
			strlen(end_message),
			&bytesWritten,
			NULL
		);
	}
	else {
		// close the connection between client and server
		WriteFile(
			pipe,
			close_message, 
			strlen(close_message),
			&bytesWritten,
			NULL
		);
	}
	CloseHandle(pipe);
}
