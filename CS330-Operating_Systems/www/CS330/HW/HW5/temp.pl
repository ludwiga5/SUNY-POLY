#!/usr/bin/perl

if ($ARGV[0] == 0) {
	printf "usage: makeFile [number of chars]\n";
	exit(1);
}

$myFile= "./CS330_" . $ARGV[0] ;
$BB =  ">$myFile";
print "Output File =" . $ARGV[0] . "\n";

my @alpha = split "", "abcdefghijklmnopqrstuvqxyz";
print "alph0=" . $alpha[0];
printf "\n";
print "alph25=" . $alpha[25];
printf "\n";

open(GRADES, $BB) || die "Can't open grades: $!\n";

$points=$ARGV[0];
for ($i=0; ($i < $points); $i++) {

        if ($i % 50 == 0) {
        print GRADES "\n";
        }
        print GRADES "$alpha[int rand(25)]";
}
