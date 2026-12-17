package f00;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class m1 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Runnable f18846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f18847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f18848d;

    public m1(Runnable runnable) {
        this.f18846b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f18847c) {
            return;
        }
        this.f18848d = true;
        this.f18846b.run();
    }
}
