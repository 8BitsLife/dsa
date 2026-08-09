# DSA — LeetCode Archive

Solutions pulled from my LeetCode account (`gajanan__`), sorted by pattern then difficulty.

- **181** problems solved · **236** files (55 earlier versions kept to show progression)
- Easy 129 · Medium 51 · Hard 1
- Language: Java · Range: 2025-07-06 → 2026-08-08

Each file carries a header with the problem link, tags, runtime, memory and submission date.
Files ending `.alt1` / `.alt2` are earlier accepted submissions kept because they were slower or took a different approach.
Problem statements are not stored here — follow the links.

## Patterns

| Pattern | Solved |
| --- | ---: |
| [strings](#strings) | 26 |
| [two-pointers](#two-pointers) | 20 |
| [linked-list](#linked-list) | 15 |
| [simulation](#simulation) | 15 |
| [hash-table](#hash-table) | 14 |
| [trees](#trees) | 13 |
| [binary-search](#binary-search) | 12 |
| [math](#math) | 11 |
| [matrix](#matrix) | 9 |
| [backtracking](#backtracking) | 8 |
| [dynamic-programming](#dynamic-programming) | 6 |
| [bit-manipulation](#bit-manipulation) | 5 |
| [stack](#stack) | 5 |
| [math-number-theory](#math-number-theory) | 4 |
| [sorting](#sorting) | 4 |
| [arrays](#arrays) | 2 |
| [greedy](#greedy) | 2 |
| [prefix-sum](#prefix-sum) | 2 |
| [string-matching](#string-matching) | 2 |
| [divide-and-conquer](#divide-and-conquer) | 1 |
| [heap](#heap) | 1 |
| [misc](#misc) | 1 |
| [queue](#queue) | 1 |
| [sliding-window](#sliding-window) | 1 |
| [trie](#trie) | 1 |

## strings

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 58 | [Length of Last Word](strings/easy/0058-length-of-last-word.java) ([LC](https://leetcode.com/problems/length-of-last-word/)) | Easy | 1 ms | 41.5 MB | 2025-07-19 | 1 |
| 434 | [Number of Segments in a String](strings/easy/0434-number-of-segments-in-a-string.java) ([LC](https://leetcode.com/problems/number-of-segments-in-a-string/)) | Easy | 1 ms | 41.2 MB | 2025-07-31 | 1 |
| 520 | [Detect Capital](strings/easy/0520-detect-capital.java) ([LC](https://leetcode.com/problems/detect-capital/)) | Easy | 1 ms | 41.8 MB | 2025-07-22 | 1 |
| 551 | [Student Attendance Record I](strings/easy/0551-student-attendance-record-i.java) ([LC](https://leetcode.com/problems/student-attendance-record-i/)) | Easy | 0 ms | 42.1 MB | 2025-07-31 | 1 |
| 709 | [To Lower Case](strings/easy/0709-to-lower-case.java) ([LC](https://leetcode.com/problems/to-lower-case/)) | Easy | 0 ms | 42 MB | 2025-07-18 | 2 |
| 824 | [Goat Latin](strings/easy/0824-goat-latin.java) ([LC](https://leetcode.com/problems/goat-latin/)) | Easy | 1 ms | 42.1 MB | 2025-08-23 | 1 |
| 1417 | [Reformat The String](strings/easy/1417-reformat-the-string.java) ([LC](https://leetcode.com/problems/reformat-the-string/)) | Easy | 6 ms | 43.2 MB | 2025-07-27 | 1 |
| 1446 | [Consecutive Characters](strings/easy/1446-consecutive-characters.java) ([LC](https://leetcode.com/problems/consecutive-characters/)) | Easy | 1 ms | 42.2 MB | 2025-07-27 | 1 |
| 1528 | [Shuffle String](strings/easy/1528-shuffle-string.java) ([LC](https://leetcode.com/problems/shuffle-string/)) | Easy | 1 ms | 44.6 MB | 2025-07-27 | 1 |
| 1556 | [Thousand Separator](strings/easy/1556-thousand-separator.java) ([LC](https://leetcode.com/problems/thousand-separator/)) | Easy | 0 ms | 40.7 MB | 2025-07-27 | 1 |
| 1592 | [Rearrange Spaces Between Words](strings/easy/1592-rearrange-spaces-between-words.java) ([LC](https://leetcode.com/problems/rearrange-spaces-between-words/)) | Easy | 3 ms | 41.8 MB | 2025-07-28 | 1 |
| 1629 | [Slowest Key](strings/easy/1629-slowest-key.java) ([LC](https://leetcode.com/problems/slowest-key/)) | Easy | 1 ms | 44.6 MB | 2025-07-31 | 1 |
| 1662 | [Check If Two String Arrays are Equivalent](strings/easy/1662-check-if-two-string-arrays-are-equivalent.java) ([LC](https://leetcode.com/problems/check-if-two-string-arrays-are-equivalent/)) | Easy | 0 ms | 41.5 MB | 2025-07-22 | 1 |
| 1816 | [Truncate Sentence](strings/easy/1816-truncate-sentence.java) ([LC](https://leetcode.com/problems/truncate-sentence/)) | Easy | 1 ms | 42.5 MB | 2025-08-01 | 1 |
| 1844 | [Replace All Digits with Characters](strings/easy/1844-replace-all-digits-with-characters.java) ([LC](https://leetcode.com/problems/replace-all-digits-with-characters/)) | Easy | 1 ms | 41.7 MB | 2025-08-01 | 1 |
| 2114 | [Maximum Number of Words Found in Sentences](strings/easy/2114-maximum-number-of-words-found-in-sentences.java) ([LC](https://leetcode.com/problems/maximum-number-of-words-found-in-sentences/)) | Easy | 3 ms | 44.8 MB | 2025-08-01 | 1 |
| 2124 | [Check if All A's Appears Before All B's](strings/easy/2124-check-if-all-as-appears-before-all-bs.java) ([LC](https://leetcode.com/problems/check-if-all-as-appears-before-all-bs/)) | Easy | 0 ms | 41.8 MB | 2025-07-19 | 3 |
| 2129 | [Capitalize the Title](strings/easy/2129-capitalize-the-title.java) ([LC](https://leetcode.com/problems/capitalize-the-title/)) | Easy | 7 ms | 43.6 MB | 2025-07-19 | 3 |
| 2299 | [Strong Password Checker II](strings/easy/2299-strong-password-checker-ii.java) ([LC](https://leetcode.com/problems/strong-password-checker-ii/)) | Easy | 1 ms | 41.5 MB | 2025-08-16 | 1 |
| 2315 | [Count Asterisks](strings/easy/2315-count-asterisks.java) ([LC](https://leetcode.com/problems/count-asterisks/)) | Easy | 3 ms | 41.5 MB | 2025-07-20 | 1 |
| 2710 | [Remove Trailing Zeros From a String](strings/easy/2710-remove-trailing-zeros-from-a-string.java) ([LC](https://leetcode.com/problems/remove-trailing-zeros-from-a-string/)) | Easy | 1 ms | 45 MB | 2025-07-20 | 2 |
| 2828 | [Check if a String Is an Acronym of Words](strings/easy/2828-check-if-a-string-is-an-acronym-of-words.java) ([LC](https://leetcode.com/problems/check-if-a-string-is-an-acronym-of-words/)) | Easy | 1 ms | 44.4 MB | 2025-08-17 | 1 |
| 3210 | [Find the Encrypted String](strings/easy/3210-find-the-encrypted-string.java) ([LC](https://leetcode.com/problems/find-the-encrypted-string/)) | Easy | 1 ms | 42.1 MB | 2025-07-21 | 2 |
| 3330 | [Find the Original Typed String I](strings/easy/3330-find-the-original-typed-string-i.java) ([LC](https://leetcode.com/problems/find-the-original-typed-string-i/)) | Easy | 1 ms | 42 MB | 2025-08-17 | 3 |
| 6 | [Zigzag Conversion](strings/medium/0006-zigzag-conversion.java) ([LC](https://leetcode.com/problems/zigzag-conversion/)) | Medium | 6 ms | 46.6 MB | 2026-03-08 | 1 |
| 8 | [String to Integer (atoi)](strings/medium/0008-string-to-integer-atoi.java) ([LC](https://leetcode.com/problems/string-to-integer-atoi/)) | Medium | 1 ms | 43.7 MB | 2026-06-28 | 1 |

## two-pointers

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 28 | [Find the Index of the First Occurrence in a String](two-pointers/easy/0028-find-the-index-of-the-first-occurrence-in-a-string.java) ([LC](https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/)) | Easy | 0 ms | 41.3 MB | 2025-08-03 | 1 |
| 88 | [Merge Sorted Array](two-pointers/easy/0088-merge-sorted-array.java) ([LC](https://leetcode.com/problems/merge-sorted-array/)) | Easy | 4 ms | 44.4 MB | 2026-08-08 | 1 |
| 125 | [Valid Palindrome](two-pointers/easy/0125-valid-palindrome.java) ([LC](https://leetcode.com/problems/valid-palindrome/)) | Easy | 129 ms | 46.1 MB | 2025-07-06 | 2 |
| 202 | [Happy Number](two-pointers/easy/0202-happy-number.java) ([LC](https://leetcode.com/problems/happy-number/)) | Easy | 0 ms | 40.4 MB | 2025-08-10 | 1 |
| 283 | [Move Zeroes](two-pointers/easy/0283-move-zeroes.java) ([LC](https://leetcode.com/problems/move-zeroes/)) | Easy | 2 ms | 47.8 MB | 2026-07-15 | 1 |
| 344 | [Reverse String](two-pointers/easy/0344-reverse-string.java) ([LC](https://leetcode.com/problems/reverse-string/)) | Easy | 4 ms | 48.9 MB | 2025-07-18 | 1 |
| 345 | [Reverse Vowels of a String](two-pointers/easy/0345-reverse-vowels-of-a-string.java) ([LC](https://leetcode.com/problems/reverse-vowels-of-a-string/)) | Easy | 17 ms | 45.9 MB | 2025-07-25 | 1 |
| 557 | [Reverse Words in a String III](two-pointers/easy/0557-reverse-words-in-a-string-iii.java) ([LC](https://leetcode.com/problems/reverse-words-in-a-string-iii/)) | Easy | 307 ms | 46.7 MB | 2025-07-18 | 1 |
| 905 | [Sort Array By Parity](two-pointers/easy/0905-sort-array-by-parity.java) ([LC](https://leetcode.com/problems/sort-array-by-parity/)) | Easy | 1 ms | 44.9 MB | 2025-08-10 | 1 |
| 917 | [Reverse Only Letters](two-pointers/easy/0917-reverse-only-letters.java) ([LC](https://leetcode.com/problems/reverse-only-letters/)) | Easy | 1 ms | 41.4 MB | 2025-08-01 | 1 |
| 922 | [Sort Array By Parity II](two-pointers/easy/0922-sort-array-by-parity-ii.java) ([LC](https://leetcode.com/problems/sort-array-by-parity-ii/)) | Easy | 2 ms | 47.1 MB | 2025-08-10 | 2 |
| 977 | [Squares of a Sorted Array](two-pointers/easy/0977-squares-of-a-sorted-array.java) ([LC](https://leetcode.com/problems/squares-of-a-sorted-array/)) | Easy | 1 ms | 47.4 MB | 2025-08-10 | 1 |
| 1455 | [Check If a Word Occurs As a Prefix of Any Word in a Sentence](two-pointers/easy/1455-check-if-a-word-occurs-as-a-prefix-of-any-word-in-a-sentence.java) ([LC](https://leetcode.com/problems/check-if-a-word-occurs-as-a-prefix-of-any-word-in-a-sentence/)) | Easy | 0 ms | 41.4 MB | 2025-07-27 | 3 |
| 2108 | [Find First Palindromic String in the Array](two-pointers/easy/2108-find-first-palindromic-string-in-the-array.java) ([LC](https://leetcode.com/problems/find-first-palindromic-string-in-the-array/)) | Easy | 2 ms | 45.7 MB | 2025-08-01 | 1 |
| 15 | [3Sum](two-pointers/medium/0015-3sum.java) ([LC](https://leetcode.com/problems/3sum/)) | Medium | 33 ms | 60.5 MB | 2026-07-08 | 2 |
| 16 | [3Sum Closest](two-pointers/medium/0016-3sum-closest.java) ([LC](https://leetcode.com/problems/3sum-closest/)) | Medium | 17 ms | 45.8 MB | 2026-07-08 | 2 |
| 18 | [4Sum](two-pointers/medium/0018-4sum.java) ([LC](https://leetcode.com/problems/4sum/)) | Medium | 20 ms | 45.7 MB | 2026-07-09 | 3 |
| 31 | [Next Permutation](two-pointers/medium/0031-next-permutation.java) ([LC](https://leetcode.com/problems/next-permutation/)) | Medium | 0 ms | 44.5 MB | 2026-07-04 | 1 |
| 189 | [Rotate Array](two-pointers/medium/0189-rotate-array.java) ([LC](https://leetcode.com/problems/rotate-array/)) | Medium | 2 ms | 57.2 MB | 2025-08-15 | 1 |
| 2396 | [Strictly Palindromic Number](two-pointers/medium/2396-strictly-palindromic-number.java) ([LC](https://leetcode.com/problems/strictly-palindromic-number/)) | Medium | 0 ms | 40.5 MB | 2025-08-16 | 1 |

## linked-list

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 21 | [Merge Two Sorted Lists](linked-list/easy/0021-merge-two-sorted-lists.java) ([LC](https://leetcode.com/problems/merge-two-sorted-lists/)) | Easy | 0 ms | 43.8 MB | 2026-08-05 | 1 |
| 160 | [Intersection of Two Linked Lists](linked-list/easy/0160-intersection-of-two-linked-lists.java) ([LC](https://leetcode.com/problems/intersection-of-two-linked-lists/)) | Easy | 2 ms | 53.1 MB | 2026-08-01 | 1 |
| 203 | [Remove Linked List Elements](linked-list/easy/0203-remove-linked-list-elements.java) ([LC](https://leetcode.com/problems/remove-linked-list-elements/)) | Easy | 1 ms | 47.2 MB | 2026-07-15 | 1 |
| 206 | [Reverse Linked List](linked-list/easy/0206-reverse-linked-list.java) ([LC](https://leetcode.com/problems/reverse-linked-list/)) | Easy | 0 ms | 42.5 MB | 2025-09-14 | 1 |
| 234 | [Palindrome Linked List](linked-list/easy/0234-palindrome-linked-list.java) ([LC](https://leetcode.com/problems/palindrome-linked-list/)) | Easy | 10 ms | 92.2 MB | 2026-07-15 | 1 |
| 876 | [Middle of the Linked List](linked-list/easy/0876-middle-of-the-linked-list.java) ([LC](https://leetcode.com/problems/middle-of-the-linked-list/)) | Easy | 0 ms | 41.1 MB | 2025-09-14 | 1 |
| 2 | [Add Two Numbers](linked-list/medium/0002-add-two-numbers.java) ([LC](https://leetcode.com/problems/add-two-numbers/)) | Medium | 1 ms | 46.5 MB | 2026-06-28 | 1 |
| 19 | [Remove Nth Node From End of List](linked-list/medium/0019-remove-nth-node-from-end-of-list.java) ([LC](https://leetcode.com/problems/remove-nth-node-from-end-of-list/)) | Medium | 0 ms | 41.8 MB | 2025-09-14 | 1 |
| 61 | [Rotate List](linked-list/medium/0061-rotate-list.java) ([LC](https://leetcode.com/problems/rotate-list/)) | Medium | 0 ms | 42.5 MB | 2025-09-14 | 1 |
| 82 | [Remove Duplicates from Sorted List II](linked-list/medium/0082-remove-duplicates-from-sorted-list-ii.java) ([LC](https://leetcode.com/problems/remove-duplicates-from-sorted-list-ii/)) | Medium | 0 ms | 44.7 MB | 2026-03-10 | 1 |
| 92 | [Reverse Linked List II](linked-list/medium/0092-reverse-linked-list-ii.java) ([LC](https://leetcode.com/problems/reverse-linked-list-ii/)) | Medium | 0 ms | 43.3 MB | 2026-03-10 | 1 |
| 237 | [Delete Node in a Linked List](linked-list/medium/0237-delete-node-in-a-linked-list.java) ([LC](https://leetcode.com/problems/delete-node-in-a-linked-list/)) | Medium | 0 ms | 44.3 MB | 2025-09-14 | 1 |
| 1721 | [Swapping Nodes in a Linked List](linked-list/medium/1721-swapping-nodes-in-a-linked-list.java) ([LC](https://leetcode.com/problems/swapping-nodes-in-a-linked-list/)) | Medium | 1 ms | 118.4 MB | 2026-03-11 | 1 |
| 2095 | [Delete the Middle Node of a Linked List](linked-list/medium/2095-delete-the-middle-node-of-a-linked-list.java) ([LC](https://leetcode.com/problems/delete-the-middle-node-of-a-linked-list/)) | Medium | 4 ms | 65.6 MB | 2025-09-14 | 1 |
| 2326 | [Spiral Matrix IV](linked-list/medium/2326-spiral-matrix-iv.java) ([LC](https://leetcode.com/problems/spiral-matrix-iv/)) | Medium | 7 ms | 133.8 MB | 2026-03-08 | 1 |

## simulation

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 412 | [Fizz Buzz](simulation/easy/0412-fizz-buzz.java) ([LC](https://leetcode.com/problems/fizz-buzz/)) | Easy | 2 ms | 45.1 MB | 2025-07-31 | 1 |
| 415 | [Add Strings](simulation/easy/0415-add-strings.java) ([LC](https://leetcode.com/problems/add-strings/)) | Easy | 7 ms | 45 MB | 2025-07-26 | 1 |
| 657 | [Robot Return to Origin](simulation/easy/0657-robot-return-to-origin.java) ([LC](https://leetcode.com/problems/robot-return-to-origin/)) | Easy | 6 ms | 44.6 MB | 2025-08-03 | 1 |
| 1929 | [Concatenation of Array](simulation/easy/1929-concatenation-of-array.java) ([LC](https://leetcode.com/problems/concatenation-of-array/)) | Easy | 1 ms | 45.3 MB | 2025-08-16 | 1 |
| 1945 | [Sum of Digits of String After Convert](simulation/easy/1945-sum-of-digits-of-string-after-convert.java) ([LC](https://leetcode.com/problems/sum-of-digits-of-string-after-convert/)) | Easy | 7 ms | 43.4 MB | 2025-07-19 | 3 |
| 2138 | [Divide a String Into Groups of Size k](simulation/easy/2138-divide-a-string-into-groups-of-size-k.java) ([LC](https://leetcode.com/problems/divide-a-string-into-groups-of-size-k/)) | Easy | 5 ms | 42.9 MB | 2025-07-19 | 1 |
| 2180 | [Count Integers With Even Digit Sum](simulation/easy/2180-count-integers-with-even-digit-sum.java) ([LC](https://leetcode.com/problems/count-integers-with-even-digit-sum/)) | Easy | 1 ms | 40.6 MB | 2025-08-16 | 1 |
| 2243 | [Calculate Digit Sum of a String](simulation/easy/2243-calculate-digit-sum-of-a-string.java) ([LC](https://leetcode.com/problems/calculate-digit-sum-of-a-string/)) | Easy | 2 ms | 41.9 MB | 2025-08-03 | 1 |
| 2553 | [Separate the Digits in an Array](simulation/easy/2553-separate-the-digits-in-an-array.java) ([LC](https://leetcode.com/problems/separate-the-digits-in-an-array/)) | Easy | 24 ms | 45.4 MB | 2025-08-16 | 1 |
| 2810 | [Faulty Keyboard](simulation/easy/2810-faulty-keyboard.java) ([LC](https://leetcode.com/problems/faulty-keyboard/)) | Easy | 3 ms | 45.2 MB | 2025-07-20 | 3 |
| 3248 | [Snake in Matrix](simulation/easy/3248-snake-in-matrix.java) ([LC](https://leetcode.com/problems/snake-in-matrix/)) | Easy | 2 ms | 44.4 MB | 2025-07-21 | 3 |
| 3498 | [Reverse Degree of a String](simulation/easy/3498-reverse-degree-of-a-string.java) ([LC](https://leetcode.com/problems/reverse-degree-of-a-string/)) | Easy | 1 ms | 42.6 MB | 2025-07-21 | 1 |
| 3582 | [Generate Tag for Video Caption](simulation/easy/3582-generate-tag-for-video-caption.java) ([LC](https://leetcode.com/problems/generate-tag-for-video-caption/)) | Easy | 5 ms | 45.1 MB | 2025-07-20 | 1 |
| 537 | [Complex Number Multiplication](simulation/medium/0537-complex-number-multiplication.java) ([LC](https://leetcode.com/problems/complex-number-multiplication/)) | Medium | 1 ms | 42.6 MB | 2026-06-28 | 2 |
| 1291 | [Sequential Digits](simulation/medium/1291-sequential-digits.java) ([LC](https://leetcode.com/problems/sequential-digits/)) | Medium | 0 ms | 42.3 MB | 2026-07-16 | 1 |

## hash-table

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 1 | [Two Sum](hash-table/easy/0001-two-sum.java) ([LC](https://leetcode.com/problems/two-sum/)) | Easy | 2 ms | 47.5 MB | 2026-07-07 | 2 |
| 13 | [Roman to Integer](hash-table/easy/0013-roman-to-integer.java) ([LC](https://leetcode.com/problems/roman-to-integer/)) | Easy | 3 ms | 46.3 MB | 2026-07-17 | 2 |
| 383 | [Ransom Note](hash-table/easy/0383-ransom-note.java) ([LC](https://leetcode.com/problems/ransom-note/)) | Easy | 18 ms | 45.3 MB | 2025-07-25 | 3 |
| 500 | [Keyboard Row](hash-table/easy/0500-keyboard-row.java) ([LC](https://leetcode.com/problems/keyboard-row/)) | Easy | 0 ms | 41.8 MB | 2025-08-17 | 1 |
| 771 | [Jewels and Stones](hash-table/easy/0771-jewels-and-stones.java) ([LC](https://leetcode.com/problems/jewels-and-stones/)) | Easy | 1 ms | 42.1 MB | 2025-08-03 | 1 |
| 1624 | [Largest Substring Between Two Equal Characters](hash-table/easy/1624-largest-substring-between-two-equal-characters.java) ([LC](https://leetcode.com/problems/largest-substring-between-two-equal-characters/)) | Easy | 1 ms | 41.3 MB | 2025-07-30 | 1 |
| 1796 | [Second Largest Digit in a String](hash-table/easy/1796-second-largest-digit-in-a-string.java) ([LC](https://leetcode.com/problems/second-largest-digit-in-a-string/)) | Easy | 2 ms | 42.5 MB | 2025-08-01 | 1 |
| 2283 | [Check if Number Has Equal Digit Count and Digit Value](hash-table/easy/2283-check-if-number-has-equal-digit-count-and-digit-value.java) ([LC](https://leetcode.com/problems/check-if-number-has-equal-digit-count-and-digit-value/)) | Easy | 8 ms | 42.7 MB | 2025-07-19 | 1 |
| 2309 | [Greatest English Letter in Upper and Lower Case](hash-table/easy/2309-greatest-english-letter-in-upper-and-lower-case.java) ([LC](https://leetcode.com/problems/greatest-english-letter-in-upper-and-lower-case/)) | Easy | 20 ms | 44.2 MB | 2025-07-20 | 1 |
| 3120 | [Count the Number of Special Characters I](hash-table/easy/3120-count-the-number-of-special-characters-i.java) ([LC](https://leetcode.com/problems/count-the-number-of-special-characters-i/)) | Easy | 3 ms | 43 MB | 2025-07-22 | 1 |
| 3541 | [Find Most Frequent Vowel and Consonant](hash-table/easy/3541-find-most-frequent-vowel-and-consonant.java) ([LC](https://leetcode.com/problems/find-most-frequent-vowel-and-consonant/)) | Easy | 1 ms | 42.4 MB | 2025-07-20 | 1 |
| 12 | [Integer to Roman](hash-table/medium/0012-integer-to-roman.java) ([LC](https://leetcode.com/problems/integer-to-roman/)) | Medium | 3 ms | 46.4 MB | 2026-07-17 | 1 |
| 454 | [4Sum II](hash-table/medium/0454-4sum-ii.java) ([LC](https://leetcode.com/problems/4sum-ii/)) | Medium | 100 ms | 46.9 MB | 2026-07-10 | 2 |
| 3121 | [Count the Number of Special Characters II](hash-table/medium/3121-count-the-number-of-special-characters-ii.java) ([LC](https://leetcode.com/problems/count-the-number-of-special-characters-ii/)) | Medium | 161 ms | 49.3 MB | 2025-07-22 | 1 |

## trees

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 94 | [Binary Tree Inorder Traversal](trees/easy/0094-binary-tree-inorder-traversal.java) ([LC](https://leetcode.com/problems/binary-tree-inorder-traversal/)) | Easy | 0 ms | 43.1 MB | 2026-07-12 | 1 |
| 100 | [Same Tree](trees/easy/0100-same-tree.java) ([LC](https://leetcode.com/problems/same-tree/)) | Easy | 0 ms | 42.8 MB | 2026-07-30 | 1 |
| 101 | [Symmetric Tree](trees/easy/0101-symmetric-tree.java) ([LC](https://leetcode.com/problems/symmetric-tree/)) | Easy | 0 ms | 44 MB | 2026-07-28 | 1 |
| 104 | [Maximum Depth of Binary Tree](trees/easy/0104-maximum-depth-of-binary-tree.java) ([LC](https://leetcode.com/problems/maximum-depth-of-binary-tree/)) | Easy | 0 ms | 47 MB | 2026-08-02 | 1 |
| 110 | [Balanced Binary Tree](trees/easy/0110-balanced-binary-tree.java) ([LC](https://leetcode.com/problems/balanced-binary-tree/)) | Easy | 0 ms | 45.6 MB | 2026-07-25 | 1 |
| 144 | [Binary Tree Preorder Traversal](trees/easy/0144-binary-tree-preorder-traversal.java) ([LC](https://leetcode.com/problems/binary-tree-preorder-traversal/)) | Easy | 0 ms | 43.2 MB | 2026-07-16 | 1 |
| 145 | [Binary Tree Postorder Traversal](trees/easy/0145-binary-tree-postorder-traversal.java) ([LC](https://leetcode.com/problems/binary-tree-postorder-traversal/)) | Easy | 0 ms | 43.4 MB | 2026-08-04 | 2 |
| 637 | [Average of Levels in Binary Tree](trees/easy/0637-average-of-levels-in-binary-tree.java) ([LC](https://leetcode.com/problems/average-of-levels-in-binary-tree/)) | Easy | 2 ms | 48.6 MB | 2026-07-14 | 3 |
| 2236 | [Root Equals Sum of Children](trees/easy/2236-root-equals-sum-of-children.java) ([LC](https://leetcode.com/problems/root-equals-sum-of-children/)) | Easy | 0 ms | 43.1 MB | 2026-07-24 | 1 |
| 102 | [Binary Tree Level Order Traversal](trees/medium/0102-binary-tree-level-order-traversal.java) ([LC](https://leetcode.com/problems/binary-tree-level-order-traversal/)) | Medium | 1 ms | 46.6 MB | 2026-07-13 | 1 |
| 107 | [Binary Tree Level Order Traversal II](trees/medium/0107-binary-tree-level-order-traversal-ii.java) ([LC](https://leetcode.com/problems/binary-tree-level-order-traversal-ii/)) | Medium | 1 ms | 44.4 MB | 2026-07-13 | 1 |
| 199 | [Binary Tree Right Side View](trees/medium/0199-binary-tree-right-side-view.java) ([LC](https://leetcode.com/problems/binary-tree-right-side-view/)) | Medium | 0 ms | 43.6 MB | 2026-07-26 | 1 |
| 662 | [Maximum Width of Binary Tree](trees/medium/0662-maximum-width-of-binary-tree.java) ([LC](https://leetcode.com/problems/maximum-width-of-binary-tree/)) | Medium | 1 ms | 45.2 MB | 2026-07-29 | 1 |

## binary-search

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 35 | [Search Insert Position](binary-search/easy/0035-search-insert-position.java) ([LC](https://leetcode.com/problems/search-insert-position/)) | Easy | 0 ms | 42.9 MB | 2025-08-15 | 1 |
| 69 | [Sqrt(x)](binary-search/easy/0069-sqrtx.java) ([LC](https://leetcode.com/problems/sqrtx/)) | Easy | 1 ms | 42.7 MB | 2026-08-06 | 1 |
| 268 | [Missing Number](binary-search/easy/0268-missing-number.java) ([LC](https://leetcode.com/problems/missing-number/)) | Easy | 0 ms | 47.1 MB | 2026-07-17 | 2 |
| 278 | [First Bad Version](binary-search/easy/0278-first-bad-version.java) ([LC](https://leetcode.com/problems/first-bad-version/)) | Easy | 24 ms | 40.2 MB | 2025-08-15 | 1 |
| 441 | [Arranging Coins](binary-search/easy/0441-arranging-coins.java) ([LC](https://leetcode.com/problems/arranging-coins/)) | Easy | 5 ms | 40.9 MB | 2025-08-16 | 1 |
| 704 | [Binary Search](binary-search/easy/0704-binary-search.java) ([LC](https://leetcode.com/problems/binary-search/)) | Easy | 0 ms | 45.6 MB | 2025-08-15 | 1 |
| 2529 | [Maximum Count of Positive Integer and Negative Integer](binary-search/easy/2529-maximum-count-of-positive-integer-and-negative-integer.java) ([LC](https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/)) | Easy | 0 ms | 44.9 MB | 2025-08-15 | 1 |
| 74 | [Search a 2D Matrix](binary-search/medium/0074-search-a-2d-matrix.java) ([LC](https://leetcode.com/problems/search-a-2d-matrix/)) | Medium | 0 ms | 42.1 MB | 2025-08-15 | 1 |
| 167 | [Two Sum II - Input Array Is Sorted](binary-search/medium/0167-two-sum-ii-input-array-is-sorted.java) ([LC](https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/)) | Medium | 2 ms | 48.7 MB | 2026-07-07 | 1 |
| 222 | [Count Complete Tree Nodes](binary-search/medium/0222-count-complete-tree-nodes.java) ([LC](https://leetcode.com/problems/count-complete-tree-nodes/)) | Medium | 0 ms | 49.7 MB | 2026-08-03 | 1 |
| 240 | [Search a 2D Matrix II](binary-search/medium/0240-search-a-2d-matrix-ii.java) ([LC](https://leetcode.com/problems/search-a-2d-matrix-ii/)) | Medium | 5 ms | 45.9 MB | 2025-08-15 | 1 |
| 633 | [Sum of Square Numbers](binary-search/medium/0633-sum-of-square-numbers.java) ([LC](https://leetcode.com/problems/sum-of-square-numbers/)) | Medium | 4 ms | 42.3 MB | 2026-07-16 | 1 |

## math

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 9 | [Palindrome Number](math/easy/0009-palindrome-number.java) ([LC](https://leetcode.com/problems/palindrome-number/)) | Easy | 7 ms | 44.7 MB | 2025-07-07 | 1 |
| 66 | [Plus One](math/easy/0066-plus-one.java) ([LC](https://leetcode.com/problems/plus-one/)) | Easy | 0 ms | 41.9 MB | 2025-07-22 | 1 |
| 326 | [Power of Three](math/easy/0326-power-of-three.java) ([LC](https://leetcode.com/problems/power-of-three/)) | Easy | 8 ms | 44.1 MB | 2025-08-11 | 1 |
| 504 | [Base 7](math/easy/0504-base-7.java) ([LC](https://leetcode.com/problems/base-7/)) | Easy | 1 ms | 41.5 MB | 2025-08-03 | 1 |
| 507 | [Perfect Number](math/easy/0507-perfect-number.java) ([LC](https://leetcode.com/problems/perfect-number/)) | Easy | 2079 ms | 40.7 MB | 2025-08-16 | 2 |
| 1317 | [Convert Integer to the Sum of Two No-Zero Integers](math/easy/1317-convert-integer-to-the-sum-of-two-no-zero-integers.java) ([LC](https://leetcode.com/problems/convert-integer-to-the-sum-of-two-no-zero-integers/)) | Easy | 0 ms | 41.3 MB | 2025-09-11 | 1 |
| 2544 | [Alternating Digit Sum](math/easy/2544-alternating-digit-sum.java) ([LC](https://leetcode.com/problems/alternating-digit-sum/)) | Easy | 0 ms | 40.9 MB | 2025-08-16 | 1 |
| 3099 | [Harshad Number](math/easy/3099-harshad-number.java) ([LC](https://leetcode.com/problems/harshad-number/)) | Easy | 0 ms | 40.4 MB | 2025-08-16 | 1 |
| 3232 | [Find if Digit Game Can Be Won](math/easy/3232-find-if-digit-game-can-be-won.java) ([LC](https://leetcode.com/problems/find-if-digit-game-can-be-won/)) | Easy | 1 ms | 44 MB | 2025-08-16 | 1 |
| 7 | [Reverse Integer](math/medium/0007-reverse-integer.java) ([LC](https://leetcode.com/problems/reverse-integer/)) | Medium | 1 ms | 40.7 MB | 2025-08-10 | 1 |
| 60 | [Permutation Sequence](math/hard/0060-permutation-sequence.java) ([LC](https://leetcode.com/problems/permutation-sequence/)) | Hard | 2 ms | 43.1 MB | 2026-07-06 | 1 |

## matrix

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 766 | [Toeplitz Matrix](matrix/easy/0766-toeplitz-matrix.java) ([LC](https://leetcode.com/problems/toeplitz-matrix/)) | Easy | 0 ms | 44.4 MB | 2025-08-16 | 1 |
| 867 | [Transpose Matrix](matrix/easy/0867-transpose-matrix.java) ([LC](https://leetcode.com/problems/transpose-matrix/)) | Easy | 0 ms | 45 MB | 2025-08-16 | 1 |
| 1572 | [Matrix Diagonal Sum](matrix/easy/1572-matrix-diagonal-sum.java) ([LC](https://leetcode.com/problems/matrix-diagonal-sum/)) | Easy | 1 ms | 44.8 MB | 2025-08-16 | 1 |
| 2319 | [Check if Matrix Is X-Matrix](matrix/easy/2319-check-if-matrix-is-x-matrix.java) ([LC](https://leetcode.com/problems/check-if-matrix-is-x-matrix/)) | Easy | 2 ms | 45.2 MB | 2025-08-16 | 1 |
| 3033 | [Modify the Matrix](matrix/easy/3033-modify-the-matrix.java) ([LC](https://leetcode.com/problems/modify-the-matrix/)) | Easy | 1 ms | 45.9 MB | 2025-08-16 | 1 |
| 48 | [Rotate Image](matrix/medium/0048-rotate-image.java) ([LC](https://leetcode.com/problems/rotate-image/)) | Medium | 0 ms | 42.5 MB | 2025-08-16 | 1 |
| 54 | [Spiral Matrix](matrix/medium/0054-spiral-matrix.java) ([LC](https://leetcode.com/problems/spiral-matrix/)) | Medium | 0 ms | 43 MB | 2026-03-07 | 1 |
| 59 | [Spiral Matrix II](matrix/medium/0059-spiral-matrix-ii.java) ([LC](https://leetcode.com/problems/spiral-matrix-ii/)) | Medium | 0 ms | 42.9 MB | 2026-03-07 | 1 |
| 885 | [Spiral Matrix III](matrix/medium/0885-spiral-matrix-iii.java) ([LC](https://leetcode.com/problems/spiral-matrix-iii/)) | Medium | 4 ms | 46.9 MB | 2026-03-08 | 1 |

## backtracking

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 39 | [Combination Sum](backtracking/medium/0039-combination-sum.java) ([LC](https://leetcode.com/problems/combination-sum/)) | Medium | 2 ms | 45.7 MB | 2026-06-29 | 1 |
| 40 | [Combination Sum II](backtracking/medium/0040-combination-sum-ii.java) ([LC](https://leetcode.com/problems/combination-sum-ii/)) | Medium | 5 ms | 44.6 MB | 2026-06-30 | 2 |
| 46 | [Permutations](backtracking/medium/0046-permutations.java) ([LC](https://leetcode.com/problems/permutations/)) | Medium | 1 ms | 45.7 MB | 2026-07-05 | 2 |
| 47 | [Permutations II](backtracking/medium/0047-permutations-ii.java) ([LC](https://leetcode.com/problems/permutations-ii/)) | Medium | 33 ms | 47.1 MB | 2026-07-04 | 1 |
| 78 | [Subsets](backtracking/medium/0078-subsets.java) ([LC](https://leetcode.com/problems/subsets/)) | Medium | 1 ms | 44.4 MB | 2026-07-01 | 3 |
| 90 | [Subsets II](backtracking/medium/0090-subsets-ii.java) ([LC](https://leetcode.com/problems/subsets-ii/)) | Medium | 3 ms | 45 MB | 2026-07-01 | 1 |
| 131 | [Palindrome Partitioning](backtracking/medium/0131-palindrome-partitioning.java) ([LC](https://leetcode.com/problems/palindrome-partitioning/)) | Medium | 8 ms | 65.4 MB | 2026-07-06 | 1 |
| 216 | [Combination Sum III](backtracking/medium/0216-combination-sum-iii.java) ([LC](https://leetcode.com/problems/combination-sum-iii/)) | Medium | 0 ms | 42.6 MB | 2026-07-02 | 1 |

## dynamic-programming

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 118 | [Pascal's Triangle](dynamic-programming/easy/0118-pascals-triangle.java) ([LC](https://leetcode.com/problems/pascals-triangle/)) | Easy | 1 ms | 41.7 MB | 2025-09-11 | 1 |
| 119 | [Pascal's Triangle II](dynamic-programming/easy/0119-pascals-triangle-ii.java) ([LC](https://leetcode.com/problems/pascals-triangle-ii/)) | Easy | 0 ms | 41.3 MB | 2025-09-11 | 1 |
| 392 | [Is Subsequence](dynamic-programming/easy/0392-is-subsequence.java) ([LC](https://leetcode.com/problems/is-subsequence/)) | Easy | 0 ms | 41.8 MB | 2025-07-25 | 1 |
| 509 | [Fibonacci Number](dynamic-programming/easy/0509-fibonacci-number.java) ([LC](https://leetcode.com/problems/fibonacci-number/)) | Easy | 6 ms | 40.5 MB | 2025-08-16 | 1 |
| 543 | [Diameter of Binary Tree](dynamic-programming/easy/0543-diameter-of-binary-tree.java) ([LC](https://leetcode.com/problems/diameter-of-binary-tree/)) | Easy | 0 ms | 46.9 MB | 2026-07-21 | 1 |
| 5 | [Longest Palindromic Substring](dynamic-programming/medium/0005-longest-palindromic-substring.java) ([LC](https://leetcode.com/problems/longest-palindromic-substring/)) | Medium | 24 ms | 47 MB | 2026-03-08 | 2 |

## bit-manipulation

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 136 | [Single Number](bit-manipulation/easy/0136-single-number.java) ([LC](https://leetcode.com/problems/single-number/)) | Easy | 11 ms | 47.4 MB | 2026-07-17 | 1 |
| 231 | [Power of Two](bit-manipulation/easy/0231-power-of-two.java) ([LC](https://leetcode.com/problems/power-of-two/)) | Easy | 0 ms | 41.5 MB | 2025-08-11 | 1 |
| 342 | [Power of Four](bit-manipulation/easy/0342-power-of-four.java) ([LC](https://leetcode.com/problems/power-of-four/)) | Easy | 0 ms | 40.9 MB | 2025-08-11 | 1 |
| 137 | [Single Number II](bit-manipulation/medium/0137-single-number-ii.java) ([LC](https://leetcode.com/problems/single-number-ii/)) | Medium | 6 ms | 46.1 MB | 2026-07-17 | 1 |
| 260 | [Single Number III](bit-manipulation/medium/0260-single-number-iii.java) ([LC](https://leetcode.com/problems/single-number-iii/)) | Medium | 6 ms | 47.6 MB | 2026-07-18 | 1 |

## stack

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 20 | [Valid Parentheses](stack/easy/0020-valid-parentheses.java) ([LC](https://leetcode.com/problems/valid-parentheses/)) | Easy | 3 ms | 42.9 MB | 2026-07-15 | 2 |
| 1544 | [Make The String Great](stack/easy/1544-make-the-string-great.java) ([LC](https://leetcode.com/problems/make-the-string-great/)) | Easy | 14 ms | 45.2 MB | 2025-07-27 | 3 |
| 2000 | [Reverse Prefix of Word](stack/easy/2000-reverse-prefix-of-word.java) ([LC](https://leetcode.com/problems/reverse-prefix-of-word/)) | Easy | 0 ms | 41.5 MB | 2025-08-01 | 1 |
| 2696 | [Minimum String Length After Removing Substrings](stack/easy/2696-minimum-string-length-after-removing-substrings.java) ([LC](https://leetcode.com/problems/minimum-string-length-after-removing-substrings/)) | Easy | 7 ms | 45 MB | 2025-07-20 | 2 |
| 2390 | [Removing Stars From a String](stack/medium/2390-removing-stars-from-a-string.java) ([LC](https://leetcode.com/problems/removing-stars-from-a-string/)) | Medium | 30 ms | 48.1 MB | 2026-07-14 | 3 |

## math-number-theory

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 258 | [Add Digits](math-number-theory/easy/0258-add-digits.java) ([LC](https://leetcode.com/problems/add-digits/)) | Easy | 1 ms | 40.9 MB | 2025-08-10 | 1 |
| 1071 | [Greatest Common Divisor of Strings](math-number-theory/easy/1071-greatest-common-divisor-of-strings.java) ([LC](https://leetcode.com/problems/greatest-common-divisor-of-strings/)) | Easy | 9 ms | 44.8 MB | 2025-08-04 | 1 |
| 2427 | [Number of Common Factors](math-number-theory/easy/2427-number-of-common-factors.java) ([LC](https://leetcode.com/problems/number-of-common-factors/)) | Easy | 0 ms | 40.5 MB | 2025-08-16 | 1 |
| 204 | [Count Primes](math-number-theory/medium/0204-count-primes.java) ([LC](https://leetcode.com/problems/count-primes/)) | Medium | 162 ms | 49.1 MB | 2025-08-11 | 2 |

## sorting

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 3467 | [Transform Array by Parity](sorting/easy/3467-transform-array-by-parity.java) ([LC](https://leetcode.com/problems/transform-array-by-parity/)) | Easy | 1 ms | 45.2 MB | 2025-08-16 | 1 |
| 3731 | [Find Missing Elements](sorting/easy/3731-find-missing-elements.java) ([LC](https://leetcode.com/problems/find-missing-elements/)) | Easy | 1 ms | 46.6 MB | 2026-07-22 | 3 |
| 2165 | [Smallest Value of the Rearranged Number](sorting/medium/2165-smallest-value-of-the-rearranged-number.java) ([LC](https://leetcode.com/problems/smallest-value-of-the-rearranged-number/)) | Medium | 1 ms | 41 MB | 2025-09-12 | 1 |
| 2785 | [Sort Vowels in a String](sorting/medium/2785-sort-vowels-in-a-string.java) ([LC](https://leetcode.com/problems/sort-vowels-in-a-string/)) | Medium | 96 ms | 57.8 MB | 2025-09-12 | 1 |

## arrays

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 896 | [Monotonic Array](arrays/easy/0896-monotonic-array.java) ([LC](https://leetcode.com/problems/monotonic-array/)) | Easy | 3 ms | 59.4 MB | 2025-08-16 | 1 |
| 3151 | [Special Array I](arrays/easy/3151-special-array-i.java) ([LC](https://leetcode.com/problems/special-array-i/)) | Easy | 0 ms | 43.2 MB | 2025-08-15 | 1 |

## greedy

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 409 | [Longest Palindrome](greedy/easy/0409-longest-palindrome.java) ([LC](https://leetcode.com/problems/longest-palindrome/)) | Easy | 7 ms | 43.4 MB | 2026-07-14 | 1 |
| 3216 | [Lexicographically Smallest String After a Swap](greedy/easy/3216-lexicographically-smallest-string-after-a-swap.java) ([LC](https://leetcode.com/problems/lexicographically-smallest-string-after-a-swap/)) | Easy | 3 ms | 43 MB | 2025-07-21 | 1 |

## prefix-sum

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 1422 | [Maximum Score After Splitting a String](prefix-sum/easy/1422-maximum-score-after-splitting-a-string.java) ([LC](https://leetcode.com/problems/maximum-score-after-splitting-a-string/)) | Easy | 10 ms | 44.9 MB | 2025-07-27 | 2 |
| 1480 | [Running Sum of 1d Array](prefix-sum/easy/1480-running-sum-of-1d-array.java) ([LC](https://leetcode.com/problems/running-sum-of-1d-array/)) | Easy | 0 ms | 42.7 MB | 2025-08-16 | 1 |

## string-matching

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 796 | [Rotate String](string-matching/easy/0796-rotate-string.java) ([LC](https://leetcode.com/problems/rotate-string/)) | Easy | 0 ms | 41.2 MB | 2025-07-18 | 3 |
| 1408 | [String Matching in an Array](string-matching/easy/1408-string-matching-in-an-array.java) ([LC](https://leetcode.com/problems/string-matching-in-an-array/)) | Easy | 4 ms | 44.8 MB | 2025-07-27 | 1 |

## divide-and-conquer

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 169 | [Majority Element](divide-and-conquer/easy/0169-majority-element.java) ([LC](https://leetcode.com/problems/majority-element/)) | Easy | 9 ms | 52.8 MB | 2026-07-11 | 2 |

## heap

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 1464 | [Maximum Product of Two Elements in an Array](heap/easy/1464-maximum-product-of-two-elements-in-an-array.java) ([LC](https://leetcode.com/problems/maximum-product-of-two-elements-in-an-array/)) | Easy | 0 ms | 44.4 MB | 2026-07-27 | 2 |

## misc

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 3986 | [Number of Elapsed Seconds Between Two Times](misc/easy/3986-number-of-elapsed-seconds-between-two-times.java) ([LC](https://leetcode.com/problems/number-of-elapsed-seconds-between-two-times/)) | Easy | 1 ms | 44.2 MB | 2026-07-16 | 1 |

## queue

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 387 | [First Unique Character in a String](queue/easy/0387-first-unique-character-in-a-string.java) ([LC](https://leetcode.com/problems/first-unique-character-in-a-string/)) | Easy | 1867 ms | 47.1 MB | 2025-08-03 | 2 |

## sliding-window

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 2269 | [Find the K-Beauty of a Number](sliding-window/easy/2269-find-the-k-beauty-of-a-number.java) ([LC](https://leetcode.com/problems/find-the-k-beauty-of-a-number/)) | Easy | 0 ms | 40.6 MB | 2025-07-19 | 2 |

## trie

| # | Problem | Difficulty | Runtime | Memory | Solved | Versions |
| ---: | --- | --- | ---: | ---: | --- | ---: |
| 14 | [Longest Common Prefix](trie/easy/0014-longest-common-prefix.java) ([LC](https://leetcode.com/problems/longest-common-prefix/)) | Easy | 1 ms | 42 MB | 2025-09-08 | 1 |
