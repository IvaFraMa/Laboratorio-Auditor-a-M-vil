package z1;

import java.util.PriorityQueue;
/* loaded from: classes.dex */
public final class x {
    public static final c c = new c(2);

    /* renamed from: a  reason: collision with root package name */
    public final PriorityQueue f4580a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4581b;

    public x(int i5) {
        this.f4581b = i5;
        this.f4580a = new PriorityQueue(i5, c);
    }

    public final void a(Long l5) {
        PriorityQueue priorityQueue = this.f4580a;
        if (priorityQueue.size() >= this.f4581b) {
            if (l5.longValue() >= ((Long) priorityQueue.peek()).longValue()) {
                return;
            }
            priorityQueue.poll();
        }
        priorityQueue.add(l5);
    }
}
