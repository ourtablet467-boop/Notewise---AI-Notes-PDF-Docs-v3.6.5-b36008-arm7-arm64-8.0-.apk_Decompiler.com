package s5;

import na.je;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class g implements p5.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q5.a f38939b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f38940c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f38941d;

    public g(q5.a aVar, String str) {
        this.f38939b = aVar;
        this.f38940c = str;
    }

    @Override // p5.c
    public void N() {
        s();
    }

    @Override // p5.c
    public void reset() {
        s();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void s() {
        if (this.f38941d) {
            je.b(21, "statement is closed");
            throw null;
        }
    }
}
