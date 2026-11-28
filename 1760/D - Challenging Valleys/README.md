<h2><a href="https://codeforces.com/contest/1760/problem/D" target="_blank" rel="noopener noreferrer">1760D — Challenging Valleys</a></h2>

| | |
|---|---|
| **Difficulty** | 1000 |
| **Language** | Java 21 |
| **Verdict** | ✅ Accepted |
| **Problem Link** | [Codeforces 1760D](https://codeforces.com/contest/1760/problem/D) |

## Topics
`implementation` `two pointers`

---

## Problem Statement

<div class="header"><div class="title">D. Challenging Valleys</div><div class="time-limit"><div class="property-title">time limit per test</div>2 seconds</div><div class="memory-limit"><div class="property-title">memory limit per test</div>256 megabytes</div><div class="input-file input-standard"><div class="property-title">input</div>standard input</div><div class="output-file output-standard"><div class="property-title">output</div>standard output</div></div><div><p>You are given an array $$$a[0 \dots n-1]$$$ of $$$n$$$ integers. This array is called a "<span class="tex-font-style-it">valley</span>" if there exists <span class="tex-font-style-bf">exactly one</span> subarray $$$a[l \dots r]$$$ such that:</p><ul> <li> $$$0 \le l \le r \le n-1$$$, </li><li> $$$a_l = a_{l+1} = a_{l+2} = \dots = a_r$$$, </li><li> $$$l = 0$$$ or $$$a_{l-1}  \gt  a_{l}$$$, </li><li> $$$r = n-1$$$ or $$$a_r  \lt  a_{r+1}$$$. </li></ul><p>Here are three examples:</p><center> <img class="tex-graphics" src="https://espresso.codeforces.com/458aaea1b8f2c30d221cb47953593a0ba474452e.png" style="max-width: 100.0%;max-height: 100.0%;"> </center><p>The first image shows the array [$$$3, 2, 2, 1, 2, 2, 3$$$], it <span class="tex-font-style-bf">is a valley</span> because only subarray with indices $$$l=r=3$$$ satisfies the condition.</p><p>The second image shows the array [$$$1, 1, 1, 2, 3, 3, 4, 5, 6, 6, 6$$$], it <span class="tex-font-style-bf">is a valley</span> because only subarray with indices $$$l=0, r=2$$$ satisfies the codition.</p><p>The third image shows the array [$$$1, 2, 3, 4, 3, 2, 1$$$], it <span class="tex-font-style-bf">is not a valley</span> because two subarrays $$$l=r=0$$$ and $$$l=r=6$$$ that satisfy the condition.</p><p>You are asked whether the given array is a valley or not.</p><p><span class="tex-font-style-it">Note that we consider the array to be indexed from $$$0$$$.</span></p></div><div class="input-specification"><div class="section-title">Input</div><p>The first line contains a single integer $$$t$$$ ($$$1 \leq t \leq 10^4$$$) — the number of test cases.</p><p>The first line of each test case contains a single integer $$$n$$$ ($$$1 \leq n \leq 2\cdot10^5$$$) — the length of the array.</p><p>The second line of each test case contains $$$n$$$ integers $$$a_i$$$ ($$$1 \leq a_i \leq 10^9$$$) — the elements of the array.</p><p>It is guaranteed that the sum of $$$n$$$ over all test cases is smaller than $$$2\cdot10^5$$$.</p></div><div class="output-specification"><div class="section-title">Output</div><p>For each test case, output "<span class="tex-font-style-tt">YES</span>" (without quotes) if the array is a valley, and "<span class="tex-font-style-tt">NO</span>" (without quotes) otherwise.</p><p>You can output the answer in any case (for example, the strings "<span class="tex-font-style-tt">yEs</span>", "<span class="tex-font-style-tt">yes</span>", "<span class="tex-font-style-tt">Yes</span>" and "<span class="tex-font-style-tt">YES</span>" will be recognized as a positive answer).</p></div><div class="sample-tests"><div class="section-title">Example</div><div class="sample-test"><div class="input"><div class="title">Input<div title="Copy" data-clipboard-target="#id001817944353195735" id="id0022169894882110974" class="input-output-copier">Copy</div></div><pre data-content="6
7
3 2 2 1 2 2 3
11
1 1 1 2 3 3 4 5 6 6 6
7
1 2 3 4 3 2 1
7
9 7 4 6 9 9 10
1
1000000000
8
9 4 4 5 9 4 9 10
" id="id001817944353195735"><div class="test-example-line test-example-line-even test-example-line-0">6</div><div class="test-example-line test-example-line-odd test-example-line-1">7</div><div class="test-example-line test-example-line-odd test-example-line-1">3 2 2 1 2 2 3</div><div class="test-example-line test-example-line-even test-example-line-2">11</div><div class="test-example-line test-example-line-even test-example-line-2">1 1 1 2 3 3 4 5 6 6 6</div><div class="test-example-line test-example-line-odd test-example-line-3">7</div><div class="test-example-line test-example-line-odd test-example-line-3">1 2 3 4 3 2 1</div><div class="test-example-line test-example-line-even test-example-line-4">7</div><div class="test-example-line test-example-line-even test-example-line-4">9 7 4 6 9 9 10</div><div class="test-example-line test-example-line-odd test-example-line-5">1</div><div class="test-example-line test-example-line-odd test-example-line-5">1000000000</div><div class="test-example-line test-example-line-even test-example-line-6">8</div><div class="test-example-line test-example-line-even test-example-line-6">9 4 4 5 9 4 9 10</div></pre></div><div class="output"><div class="title">Output<div title="Copy" data-clipboard-target="#id002951719124342217" id="id0037671074161249773" class="input-output-copier">Copy</div></div><pre id="id002951719124342217">YES
YES
NO
YES
YES
NO
</pre></div></div></div><div class="note"><div class="section-title">Note</div><p>The first three test cases are explained in the statement.</p></div>