# Text Analyzer

A console program written in Java that analyzes a text file and prints statistics about it.

## Overview

Text Analyzer reads a `.txt` file and shows:

- the number of characters, words, unique words, sentences and lines;
- the average word length;
- the longest word;
- the top 5 most frequent words;
- palindrome words (for example `level`, `madam`).

It works with English and Russian text. No external libraries are needed.

### How to run

In IntelliJ IDEA: open the project folder, open `src/TextAnalyzer.java` and click the green arrow next to `main`. With no arguments the program reads `sample.txt`. In a terminal: `javac -d out src/TextAnalyzer.java`, then `java -cp out TextAnalyzer sample.txt`.

### Screenshots

Running on `sample.txt`:

<img width="1720" height="576" alt="1_run_sample" src="https://github.com/user-attachments/assets/89ca91f6-09b1-4c58-8706-4022834c002a" />

Russian text:

<img width="1720" height="576" alt="3_russian_text" src="https://github.com/user-attachments/assets/10b73bda-35f8-4587-b9b5-f761bc718d17" />

Missing file (the error is handled, the program does not crash):

<img width="1720" height="72" alt="2_missing_file" src="https://github.com/user-attachments/assets/aa0ee5ba-23bc-4f77-9ef5-d6697b12ac8a" />

## Design

All code lives in one class, `TextAnalyzer`. The work is split into small functions, each doing one thing:

| Function | What it does |
|---|---|
| `readFile` | reads the file into a string |
| `getWords` | splits the text into lowercase words |
| `countChars` | counts characters |
| `countSentences` | counts sentences (`.` `!` `?`) |
| `countLines` | counts non-empty lines |
| `wordFrequency` | counts how many times each word appears |
| `topWords` | picks the N most frequent words |
| `longestWord` | finds the longest word |
| `averageWordLength` | calculates the average word length |
| `isPalindrome` | checks whether a word is a palindrome (3+ letters) |
| `findPalindromes` | collects all palindromes in the text |
| `printReport` | prints the final report |
| `main` | entry point: takes the file name and runs the analysis |

Flow: `file → readFile → getWords → counting functions → printReport → console`.

## Challenges

- **What counts as a word.** Punctuation, hyphens and digits get in the way, so the text is split on anything that is not a letter or digit (`\p{L}`, `\p{N}`). This also makes Cyrillic work.
- **Empty file.** The average word length would divide by zero, so there is a check for an empty word list.
- **`HashMap` order is arbitrary.** Words with equal counts would come out in a random order, so they are sorted by count first, then alphabetically.
- **Counting sentences.** Things like `...` or `?!` must not create extra sentences, so the text is split on groups of punctuation and empty parts are skipped.
- **Read errors.** If the file does not exist, the program prints a clear message instead of crashing.
- **Console encoding.** Russian text in IntelliJ may show as `???`; the fix is the VM option `-Dfile.encoding=UTF-8`.

## Improvements

- Ignore stop words (`the`, `and`, `и`, `в`) in the top words list.
- Handle abbreviations (`Dr.`, `e.g.`) correctly when counting sentences.
- Analyze several files in one run.
- Save the report to a file or export it as JSON/CSV.
- Add an option to choose the size of the top list (`--top 10`).
- Add a graphical interface (JavaFX) and automated tests (JUnit).

## Algorithms and Data Structures

| Task | Algorithm / data structure | Complexity |
|---|---|---|
| Splitting into words and sentences | regular expressions, single pass | O(n) |
| Word frequency | `HashMap<String, Integer>` with `merge` | O(n) |
| Top-N words | sort the list by (count desc, word asc) | O(k log k) |
| Longest word, average length | linear scan over the list | O(n) |
| Palindromes | reverse the word with `StringBuilder.reverse()` | O(n·L) |
| Palindromes without duplicates | `TreeSet` (unique and sorted) | O(m log m) |

Here n is the number of words, k the number of unique words, L the word length and m the number of palindromes.

Data structures used: `List` (words), `HashMap` (frequencies), `TreeSet` (palindromes).

## Presentation
https://canva.link/8qm0spidqrekmzw
