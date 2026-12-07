/*
 * Alex Ludwig
 * CS330
 * 11/14/2026
 * HW11_IPC
 *
 *
 * cli args: run, filename, numOfConsumers
 *
 *
 *
 */ 


#include <sys/types.h>
#include <sys/wait.h>

#include <fcntl.h>		//For pipe() & any 'O_' constants
#include <semaphore.h>	//For semaphore stuff	(Link with -pthread)
#include <stdio.h>		//For printf()
#include <stdlib.h>		//For atoi() & exit()
#include <string.h>		//For strncmp() & strlen()
#include <sys/stat.h>	//For mode constants
#include <sys/types.h>	//For fork()
#include <time.h>		//For nanosleep()
#include <unistd.h>		//For fork()

#define MY_SEM "/ludwigaS"

// global
sem_t * semID;
int numConsumers;
int pipefd[2];

// prototypes
void consumer(void);
void producer(char *filename);

// structs
typedef struct {
	char desc[64];
	struct timespec execTime;
	int isComplete; // treated as bool
} Job;


void consumer(void) {

	// consumer-specific logging setup for later fprintf() calls
	char logName[64];
	snprintf(logName, sizeof(logName), "consumer%d", (int)getpid());
	FILE *log = fopen(logName, "w");
	if (log == NULL) {
		perror("fopen");
		printf("FAILURE in consumer %d.", (int)getpid());
		exit(1);
	}

	// message processing
	Job job;

	while(1) {

		// receives the job
		if(read(pipefd[0], &job, sizeof(Job)) == -1) {
			perror("read");
			printf("FAILURE in consumer %d.", (int)getpid());
			exit(1);
		}

		// quit if already complete
		if (job.isComplete) {
			fclose(log);	
			exit(0);
		}

		// arrival time
		struct timespec clockTime;
		clock_gettime(CLOCK_REALTIME, &clockTime);

		fprintf(log, "\nCurrent job: %s\n", job.desc);
		fprintf(log, "Arrival time: %ld.%09ld\n", clockTime.tv_sec, clockTime.tv_nsec);
		fprintf(log, "Execution time: %ld.%09ld\n", job.execTime.tv_sec, job.execTime.tv_nsec);
		fflush(log);

		// represents processing time for "work"
		if(nanosleep(&job.execTime, NULL) == -1) {
			perror("nanosleep");
			printf("FAILURE in consumer %d.", (int)getpid());
			exit(1);
		}

		// finish time
		clock_gettime(CLOCK_REALTIME, &clockTime);
		fprintf(log, "Job complete!\n Finish Time: %ld.%09ld\n", clockTime.tv_sec, clockTime.tv_nsec);
		fflush(log);


		// increment semaphore
		if(sem_post(semID) == -1) {
			perror("sem_post");
			printf("FAILURE in consumer %d.", (int)getpid());
			exit(1);
		}

	}
}


void producer(char *filename) {

	// producer-specific logging setup for later fprintf() calls
	char logName[64];
	snprintf(logName, sizeof(logName), "producer%d", (int)getpid());
	FILE *log = fopen(logName, "w");
	if (log == NULL) {
		perror("producer fopen");
		exit(1);
	}
	// random seed
	srandom(time(NULL));

	FILE *input = fopen(filename, "r");
	if (input == NULL) {
		perror("producer fopen");
		exit(1);
	}

	char line[64];


	while(fgets(line, sizeof(line), input) != NULL) {

		// sleep for random times between 'mq_send's
		struct timespec randTime;
		randTime.tv_sec = 0;
		randTime.tv_nsec = (random() % 1000000000); //0-1sec
		if(nanosleep(&randTime, NULL) == -1) {
			perror("producer nanosleep");
			exit(1);
		}

		Job job = {0};

		// description copied from input file
		line[strcspn(line, "\n")] = '\0';
		snprintf(job.desc, sizeof(job.desc), "%s", line);

		// execution time randomization
		job.execTime.tv_sec = (random() % 2) + 0;       //1-2sec
		job.execTime.tv_nsec = (random() %1000000000) + 0; //0-1,000,000,000 nanoseconds

		// completion initialization
		job.isComplete = 0;


		// semaphore
		fprintf(log, "\nJob Ready: %s, waiting for free consumer\n", job.desc);
		fflush(log);
		// blocks if all consumers are busy
		if (sem_wait(semID) == -1) {
			perror("producer sem_wait");
			exit(1);	
		}

		// write job to pipe
		if(write(pipefd[1], &job, sizeof(Job)) == -1) {
			perror("producer write");		
			exit(1);
		}

		struct timespec clockTime;
		clock_gettime(CLOCK_REALTIME, &clockTime);

		fprintf(log, "Current job: %s\n", job.desc);
		fprintf(log, "Sending time: %ld.%09ld\n", clockTime.tv_sec, clockTime.tv_nsec);
		fprintf(log, "Execution time: %ld.%09ld\n", job.execTime.tv_sec, job.execTime.tv_nsec);
		fflush(log);

	}

	for(int i=0; i<numConsumers; i++) {
		Job finishJob = {0};
		finishJob.isComplete = 1;
		if(write(pipefd[1], &finishJob, sizeof(Job)) == -1) {	
			perror("producer write");
			exit(1);
		}
	}
	
	fclose(input);
	fclose(log);
	
}


/*
 * main
 *
 */ 
int main(int argc, char**argv) {

	//Check to see if given correct number of arguments
	if(argc != 3)
	{
		printf("\nERROR: Incorrect number of arguments\n");
		printf("SYNTAX: 'Run' , 'FileToOpen' , 'NumConsumers'\n\n");
		return 1;
	}

	sem_unlink(MY_SEM); // ignore return values

	int i = 0;
	char* fileName = argv[1];
	pid_t frk;

	numConsumers = atoi(argv[2]);
	if (numConsumers < 1) {
		printf("ERROR: Consumer Count arg must be greater than 0");
		exit(1);
	}

	printf("NumConsumers: %d\nFileName: %s\n", numConsumers, fileName);
	fflush(stdout);

	// create queue
	if (pipe(pipefd) == -1) { 
		perror("main pipe"); 
		exit(1); 
	}

	// open semaphore, set value to numConsumers
	semID = sem_open(MY_SEM, O_CREAT, 0666, numConsumers);
	if(semID == SEM_FAILED)
	{
		perror("main sem_open");
		exit(1);
	}

	// loop through 'numConsumers' times to fork
	for(i = 0; i < numConsumers; i++)
	{
		frk = fork();

		// child
		if(frk == 0)
		{
			// close write end of pipe
			if(close(pipefd[1]) == -1) {
				perror("childLoop close");
				exit(1);
			}
			consumer();
			exit(0); // kill child to avoid unnecessary looping
		}

		// parent
		else if(frk > 0){} // do nothing.

		// failure
		else
		{
			perror("main fork");
			exit(1);
		}
	}
	// close read end of pipe
	if(close(pipefd[0]) == -1) {
		perror("childLoop close");
		exit(1);
	}

	// parent call producer()
	producer(fileName);
	
	// close write end of pipe
	if(close(pipefd[1]) == -1) {
		perror("childLoop close");
		exit(1);
	}
	int waitcount=1;
	while (wait(NULL) != -1)
		printf("WAITED FOR CONSUMER %d \n",waitcount++);

	// cleanup
	sem_close(semID);
	sem_unlink(MY_SEM);

	//Exit
	return 0;
}
