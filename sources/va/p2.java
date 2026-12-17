package va;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p2 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f42785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q2 f42786c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public p2(q2 q2Var, int i11) {
        this.f42785b = i11;
        switch (i11) {
            case 1:
                Objects.requireNonNull(q2Var);
                this.f42786c = q2Var;
                break;
            default:
                Objects.requireNonNull(q2Var);
                this.f42786c = q2Var;
                break;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f42785b) {
            case 0:
                q2 q2Var = this.f42786c;
                q2Var.f42801g = q2Var.f42805l;
                break;
            default:
                this.f42786c.f42805l = null;
                break;
        }
    }
}
