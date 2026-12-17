package ve;

import java.util.PriorityQueue;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final up.n f43195c = new up.n(3);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f43196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f43197b;

    public void a(Long l11) {
        PriorityQueue priorityQueue = (PriorityQueue) this.f43197b;
        if (priorityQueue.size() < this.f43196a) {
            priorityQueue.add(l11);
            return;
        }
        if (l11.longValue() < ((Long) priorityQueue.peek()).longValue()) {
            priorityQueue.poll();
            priorityQueue.add(l11);
        }
    }
}
