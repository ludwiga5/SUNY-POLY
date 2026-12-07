// Alex Ludwig
// CS330
// 10/16/2026
// HW6_Scheduling

#include <stdio.h>
#include <stdlib.h>
#include <sys/types.h>
#include <sys/wait.h>
#include <sys/time.h> // timeval
#include <unistd.h>   // sleep()
#include <pthread.h>  //threading

#define MAX_SIZE 1048576
#define MAX_THREAD_COUNT 4

// prototypes
void startTimer();
void endTimer();
void printTime();
void printThreadTimes(int n);
size_t readFile(char[], FILE*);
void *searchFile(void *); 
void searchWithNThreads(int, char, char[], long, long*);
void searchWithNThreadsAndPrioritized(int, char, char[], long, long*, int, int);
void searchWithNProcesses(int, char, char[], long, int, int);

// global
struct timeval startTime;
struct timeval endTime;
long threadMicroseconds[MAX_THREAD_COUNT];

typedef struct {
	char *data;		// pointer to the shared array
	size_t start;
	size_t end;
	char target;	// character to search for
	long count;		// result goes here
	int niceValue;	// priority
	int id;
} ThreadArgs;


int main(void) {

	int mode;
	int numOfThreads;
	char searchChar;
	long targetCount = 0;
	char inputFilename[20];
	FILE *inputFile;
	char data[MAX_SIZE];
	size_t sizeOfData; // holds the size of filled portion of array 'data'
	int priorityThread;
	int niceValue;

	// input
	printf("What character should be searched for?\n");
	scanf("%c", &searchChar);
	printf("How many threads should be used? (1-4)\n");
	scanf("%d", &numOfThreads);
	printf("Enter input filename (Max length=20)\n");
	scanf("%s", inputFilename);
	printf("What thread do you want to prioritize? (1-4)\n");
	scanf("%d", &priorityThread);
	printf("What nice value will be used on that thread?\n");
	scanf("%d", &niceValue);

	// input file handling
	inputFile = fopen(inputFilename, "r");
	if (inputFile == NULL) {
		printf("Error: Could not open file.\n");
		return 1; // Exit the program
	}
	sizeOfData = readFile(data, inputFile);
	fclose(inputFile);

	printf("Mode? (1 = threads, 2 = processes)\n");
	scanf("%d", &mode);

// THREADS

if (mode == 1) {	
	printf("\n--- Default priority run ---\n");
	startTimer();
	searchWithNThreads(numOfThreads, searchChar, data, sizeOfData, &targetCount);
	endTimer();
	printTime();
	printThreadTimes(numOfThreads);
	printf("Start time is: %ld seconds, %ld microseconds\n", startTime.tv_sec, startTime.tv_usec);
	printf("End time is: %ld seconds, %ld microseconds\n", endTime.tv_sec, endTime.tv_usec);

	targetCount = 0;

	printf("\n--- Priority specified run ---\n");
	startTimer();
	searchWithNThreadsAndPrioritized(numOfThreads, searchChar, data, sizeOfData, &targetCount, priorityThread, niceValue);
	endTimer();
	printTime();
	printThreadTimes(numOfThreads);
	printf("Start time is: %ld seconds, %ld microseconds\n", startTime.tv_sec, startTime.tv_usec);
	printf("End time is: %ld seconds, %ld microseconds\n", endTime.tv_sec, endTime.tv_usec);
}

// PROCESSES

if (mode == 2) {
	printf("\n--- Process default run ---\n");
	startTimer();
	searchWithNProcesses(numOfThreads, searchChar, data, sizeOfData, 0, 0);   // 0 = nobody niced
	endTimer();
	printTime();
	printf("Start time is: %ld seconds, %ld microseconds\n", startTime.tv_sec, startTime.tv_usec);
	printf("End time is: %ld seconds, %ld microseconds\n", endTime.tv_sec, endTime.tv_usec);

	printf("\n--- Process priority run ---\n");
	startTimer();
	searchWithNProcesses(numOfThreads, searchChar, data, sizeOfData, priorityThread, niceValue);
	endTimer();
	printTime();
	printf("Start time is: %ld seconds, %ld microseconds\n", startTime.tv_sec, startTime.tv_usec);
	printf("End time is: %ld seconds, %ld microseconds\n", endTime.tv_sec, endTime.tv_usec);
}
	// output
	printf("\n--- User Execution Output ---\n");
	printf("Search character: %c\n", searchChar);
	printf("Thread used count: %d\n", numOfThreads);
	printf("Input file name: %s\n", inputFilename);
	if (mode == 1) {
	printf("Character found %ld times\n", targetCount);
	}
	printTime();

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
	struct timeval t0;
	struct timeval t1;

	if (a->niceValue > 0) {
		if (nice(a->niceValue) != -1) {}
	}

	gettimeofday(&t0, NULL);

	for (int rep = 0; rep < 500; rep++) {
		long c = 0;
		for (size_t i = a->start; i < a->end; i++) {
			if (a->data[i] == a->target)
				c++;
		}
		sink = c;
		charMatchCount = c;
	}

	gettimeofday(&t1, NULL);
	threadMicroseconds[a->id] = (t1.tv_sec - t0.tv_sec) * 1000000L
							  + (t1.tv_usec - t0.tv_usec);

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
		args[i].id = i;
		args[i].niceValue = 0;
		// runs searchFile method on thread[i]
		pthread_create(&threads[i], NULL, searchFile, &args[i]);  
	}

	// combine thread counts
	for (int i = 0; i<numOfThreads; i++) {
		pthread_join(threads[i], NULL); // wait for thread[i] to finish searching
		*total += args[i].count;
	}
}

/*
 * Runs the searchFile function divided between N number of threads
 * The value of N is chosen by the user
 * priority is set with nice system call on 
 * a user selected thread
*/
void searchWithNThreadsAndPrioritized(int numOfThreads, char target, char data[], long dataLength, long *total, int niceThread, int niceValue) { 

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
		args[i].id = i;
		args[i].niceValue = (i == niceThread - 1) ? niceValue : 0;
		// runs searchFile method on thread[i]
		pthread_create(&threads[i], NULL, searchFile, &args[i]);  
	}

	// combine thread counts
	for (int i = 0; i<numOfThreads; i++) {
		pthread_join(threads[i], NULL); // wait for thread[i] to finish searching
		*total += args[i].count;
	}
}

void searchWithNProcesses(int numProcs, char target, char data[], long dataLength, int niceProc, int niceVal) {
	size_t portionSize = dataLength / numProcs;

	fflush(stdout);   // important, see note below

	for (int i = 0; i < numProcs; i++) {
		size_t start = i * portionSize;
		size_t end = (i == numProcs - 1) ? dataLength : (i + 1) * portionSize;

		pid_t pid = fork();
		if (pid == 0) {                        
			if (i == niceProc - 1)
				nice(niceVal);

			struct timeval t0, t1;
			volatile long sink = 0;
			long count = 0;

			gettimeofday(&t0, NULL);
			for (int rep = 0; rep < 500; rep++) {   
				long c = 0;
				for (size_t j = start; j < end; j++)
					if (data[j] == target) c++;
				sink = c;
				count = c;
			}
			gettimeofday(&t1, NULL);

			long elapsed = (t1.tv_sec - t0.tv_sec) * 1000000L + (t1.tv_usec - t0.tv_usec);
			printf("Process %d: %ld microseconds (count %ld)\n", i + 1, elapsed, count);
			exit(0);                           
		}
	}

	for (int i = 0; i < numProcs; i++)
		wait(NULL);                            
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

void printThreadTimes(int n) {
	for (int i = 0; i < n; i++)
		printf("Thread %d: %ld microseconds\n", i + 1, threadMicroseconds[i]);
}
