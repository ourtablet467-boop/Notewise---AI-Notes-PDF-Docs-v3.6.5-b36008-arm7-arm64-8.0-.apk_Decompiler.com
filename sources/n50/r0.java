package n50;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class r0 implements c1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f29872b;

    public r0(boolean z5) {
        this.f29872b = z5;
    }

    @Override // n50.c1
    public final s1 b() {
        return null;
    }

    @Override // n50.c1
    public final boolean isActive() {
        return this.f29872b;
    }

    public final String toString() {
        return n2.q.k(new StringBuilder("Empty{"), this.f29872b ? "Active" : "New", '}');
    }
}
