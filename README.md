CYK Algorithm implementation

Overview & Explanation:
The attached project uses the Cocke-Younger-Kasami (CYK) algorithm to analyze string membership in a given language. String membership is determined as to sum of many small calculations, using dynamic programming in O(n^3) time. Essentially, the process breaks a given string into multiple ordered substrings, starting with the shortest substrings and working up to the longest (the entire string). At each step in the dynamic programming process, the program determines whether or not starting with any given production can produce that substring, using previous entries in the table. At the end, if the start symbol can produce the longest substring, then we answer that yes, the string can be created in the given language.

Features:
Takes productions in CNF (Chomsky Normal Form).
Takes any strings consisting of any symbols.
Analyzes whether the given strings are in the given language.
Creates an output.txt file with the relevant information for language membership.
reads from an input.txt file.

Input Format Specifications:
Number of query languages m
Blank line
language 1 production 1
language 1 production 2
...
language 1 production n1
Blank Line
Number of query strings for language 1
language 1 query string 1
language 1 query string 2
...
language 1 query string s1
blank line
language 2 production 1
language 2 production 2
...
language 2 production n2
Blank line
Number of query strings for language 2
language 2 query string 1
language 2 query string 2
...
language 2 query string s2
blank line
...
language m production 1
language m production 2
...
language m production nm
Blank line
Numbery of query strings for language m
language m query string 1
language m query string 2
...
language m query string sm
