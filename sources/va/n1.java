package va;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class n1 extends h00.h1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f42734d;

    public n1(h1 h1Var) {
        super(h1Var);
        ((h1) this.f21090c).B++;
    }

    public abstract boolean G();

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void H() {
        if (!this.f42734d) {
            throw new IllegalStateException("Not initialized");
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void I() {
        if (this.f42734d) {
            throw new IllegalStateException("Can't initialize twice");
        }
        if (!G()) {
            ((h1) this.f21090c).D.incrementAndGet();
            this.f42734d = true;
        }
    }
}
