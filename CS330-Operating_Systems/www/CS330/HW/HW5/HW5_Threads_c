// Alex Ludwig
// CS330
// 10/9/2026
// HW5_Threads

#include <stdio.h>
#include <sys/time.h> // timeval
#include <unistd.h>   // sleep()
#include <pthread.h>  //threading

#define MAX_SIZE 1048576
#define MAX_THREAD_COUNT 4

// prototypes
void startTimer();
void endTimer();
void printTime();
size_t readFile(char[], FILE*);
void *searchFile(void *); 
void searchWithNThreads(int, char, char[], long, long*);

// global
struct timeval startTime;
struct timeval endTime;

typedef struct {
	char *data;		// pointer to the shared array
	size_t start;
	size_t end;
	char target;	// character to search for
	long count;		// result goes here
} ThreadArgs;


int main(void) {

	int numOfThreads;
	char searchChar;
	long targetCount = 0;
	char inputFilename[20];
	FILE *inputFile;
	char data[MAX_SIZE];
	size_t sizeOfData; // holds the size of filled portion of array 'data'

	// input
	printf("What character should be searched for?\n");
	scanf("%c", &searchChar);
	printf("How many threads should be used? (1-4)\n");
	scanf("%d", &numOfThreads);
	printf("Enter input filename (Max length=20)\n");
	scanf("%s", inputFilename);


	// input file handling
	inputFile = fopen(inputFilename, "r");
	if (inputFile == NULL) {
		printf("Error: Could not open file.\n");
		return 1; // Exit the program
	}
	sizeOfData = readFile(data, inputFile);
	fclose(inputFile);

	startTimer();
	searchWithNThreads(numOfThreads, searchChar, data, sizeOfData, &targetCount);
	endTimer();
	printf("Start time is: %ld seconds, %ld microseconds\n", startTime.tv_sec, startTime.tv_usec);
	printf("End time is: %ld seconds, %ld microseconds\n", endTime.tv_sec, endTime.tv_usec);

	// output
	printf("\n--- User Execution Output ---\n");
	printf("Search character: %c\n", searchChar);
	printf("Thread used count: %d\n", numOfThreads);
	printf("Input file name: %s\n", inputFilename);
	printf("Character found %ld times\n", targetCount);
	printTime();


	// TEST CASES TO PROVE IMPROVEMENT
	

	
	printf("\n--- Test Cases: ---\n");
	printf("\n--- 5 Runs with each thread count ---\n");

	printf("### 1 Thread ###\n");
	numOfThreads = 1;
	for(int i = 1; i<=5; i++) {
		startTimer();
		searchWithNThreads(numOfThreads, searchChar, data, sizeOfData, &targetCount);
		endTimer();
		printf("Run %d: ", i);
		printTime();
	}

	printf("### 2 Threads ###\n");
	numOfThreads = 2;
	for(int i = 1; i<=5; i++) {
		startTimer();
		searchWithNThreads(numOfThreads, searchChar, data, sizeOfData, &targetCount);
		endTimer();
		printf("Run %d: ", i);
		printTime();
	}

	printf("### 3 Threads ###\n");
	numOfThreads = 3;
	for(int i = 1; i<=5; i++) {
		startTimer();
		searchWithNThreads(numOfThreads, searchChar, data, sizeOfData, &targetCount);
		endTimer();
		printf("Run %d: ", i);
		printTime();
	}

	printf("### 4 Threads ###\n");
	numOfThreads = 4;
	for(int i = 1; i<=5; i++) {
		startTimer();
		searchWithNThreads(numOfThreads, searchChar, data, sizeOfData, &targetCount);
		endTimer();
		printf("Run %d: ", i);
		printTime();
	}

	return 0;
}

/*
 * Handles the IO for the input file chosen by the user
 * Reads in the characters from the input file to the array
 * data[]
*/
size_t readFile(char data[MAX_SIZE], FILE *inputFile) {
	int c;
	size_t size = 0;
	while (size < MAX_SIZE && (c = fgetc(inputFile)) != EOF) {
		data[size++] = (char)c;
	}
	return size;
}

/*
 * Searches the data[] array for the target character 
 * chosen by the user
 *
 * ${sink} is used to slow the searchFile method to present
 * a clearer result on the efficiency gained with threading
*/
void *searchFile(void *arg) {
	ThreadArgs *a = (ThreadArgs *)arg;
	volatile long sink = 0;
	long charMatchCount = 0;

	for (int rep = 0; rep < 50; rep++) {
		long c = 0;
		for (size_t i = a->start; i < a->end; i++) {
			if (a->data[i] == a->target)
				c++;
		}
		sink = c;
		charMatchCount = c;
	}

	a->count = charMatchCount;
	return NULL;
}

/*
 * Runs the searchFile function divided between N number of threads
 * The value of N is chosen by the user
*/
void searchWithNThreads(int numOfThreads, char target, char data[], long dataLength, long *total) { 

	// create threads
	pthread_t threads[MAX_THREAD_COUNT];
	ThreadArgs args[MAX_THREAD_COUNT];

	size_t portionSize = dataLength/numOfThreads; // how many indicies will each thread parse

	for(int i = 0; i<numOfThreads; i++) {
		// create arguments per thread	
		args[i].data = data;
		args[i].target = target;
		args[i].start = i * portionSize;
		args[i].end = (i == numOfThreads - 1) ? dataLength : (i + 1) * portionSize;
		args[i].count = 0;
		
		// runs searchFile method on thread[i]
		pthread_create(&threads[i], NULL, searchFile, &args[i]);  
	}

	// combine thread counts
	for (int i = 0; i<numOfThreads; i++) {
		pthread_join(threads[i], NULL); // wait for thread[i] to finish searching
		*total += args[i].count;
	}
}

void startTimer() {
	gettimeofday(&startTime, NULL);
}

void endTimer() {
	gettimeofday(&endTime, NULL);
}

void printTime() {
	long startTimeMicroseconds = (startTime.tv_sec*1000000 + startTime.tv_usec);
	long endTimeMicroseconds = (endTime.tv_sec*1000000 + endTime.tv_usec);
	long elapsedSeconds =  ((endTimeMicroseconds-startTimeMicroseconds) / 1000000);
	long elapsedMicroseconds = ((endTimeMicroseconds-startTimeMicroseconds) % 1000000);
	printf("Current elapsed time is %ld seconds, %ld microseconds\n", elapsedSeconds, elapsedMicroseconds);
}
