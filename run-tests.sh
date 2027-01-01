#!/usr/bin/env bash
# Runs every test, or only the problems given: ./run-tests.sh 0015 0021
set -uo pipefail
cd "$(dirname "$0")"
failed=0
run=0
for solution in */[0-9]*/Solution.java; do
    dir=$(dirname "$solution")
    name=$(basename "$dir")
    if [ $# -gt 0 ] && [[ " $* " != *" ${name%%-*} "* ]]; then continue; fi
    run=$((run + 1))
    test="$dir/SolutionTest.java"
    out="build/$name"
    mkdir -p "$out"
    # Every problem has its own Solution class, so each compiles separately
    if [ ! -f "$test" ]; then
        echo "MISSING TEST  $name"; failed=1
    elif javac -d "$out" support/*.java "$solution" "$test" && java -cp "$out" SolutionTest; then
        echo "PASS  $name"
    else
        echo "FAIL  $name"; failed=1
    fi
done
if [ "$run" -eq 0 ]; then echo "No matching problems"; exit 1; fi
exit $failed
