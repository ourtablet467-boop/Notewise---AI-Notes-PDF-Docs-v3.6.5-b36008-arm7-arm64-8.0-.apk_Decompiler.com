package uc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p0 extends q0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p0 f41279c = new p0(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p0 f41280d = new p0(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f41281b;

    public /* synthetic */ p0(int i11) {
        this.f41281b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.q0
    public final int a(q0 q0Var) {
        switch (this.f41281b) {
            case 0:
                return q0Var == this ? 0 : 1;
            default:
                return q0Var == this ? 0 : -1;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 2 */
    @Override // uc.q0
    public final void b(StringBuilder sb2) {
        switch (this.f41281b) {
            case 0:
                throw new AssertionError();
            default:
                sb2.append("(-∞");
                return;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // uc.q0
    public final void c(StringBuilder sb2) {
        switch (this.f41281b) {
            case 0:
                sb2.append("+∞)");
                return;
            default:
                throw new AssertionError();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        switch (this.f41281b) {
            case 0:
                return ((q0) obj) == this ? 0 : 1;
            default:
                return ((q0) obj) == this ? 0 : -1;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.q0
    public final boolean d() {
        switch (this.f41281b) {
            case 0:
                return false;
            default:
                return true;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // uc.q0
    public final int hashCode() {
        switch (this.f41281b) {
            case 0:
                break;
        }
        return System.identityHashCode(this);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String toString() {
        switch (this.f41281b) {
            case 0:
                return "+∞";
            default:
                return "-∞";
        }
    }
}
