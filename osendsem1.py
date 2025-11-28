def srtf(processes):
    n = len(processes)
    remaining = [p[1] for p in processes]
    completed = 0
    time = 0
    gantt = []
    finish_times = [0] * n
    while completed != n:
        idx = -1
        min_remaining = float('inf')
        for i in range(n):
            arrival, burst = processes[i]
            if arrival <= time and remaining[i] > 0 and remaining[i] < min_remaining:
                idx = i
                min_remaining = remaining[i]
        if idx != -1:
            gantt.append(f"P{idx}")
            remaining[idx] -= 1

            if remaining[idx] == 0:
                completed += 1
                finish_times[idx] = time + 1
        else:
            gantt.append("idle")
        time += 1
    waiting = []
    turnaround = []
    for i in range(n):
        at, bt = processes[i]
        tat = finish_times[i] - at
        wt = tat - bt
        waiting.append(wt)
        turnaround.append(tat)
    return gantt, waiting, turnaround