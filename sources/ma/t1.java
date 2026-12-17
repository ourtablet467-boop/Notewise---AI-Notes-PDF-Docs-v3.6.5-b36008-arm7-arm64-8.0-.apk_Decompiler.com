package ma;

import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t1 extends h1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f29065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final char f29066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final char f29067d;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public t1(char c8, char c11, int i11) {
        this.f29065b = i11;
        switch (i11) {
            case 1:
                this.f29066c = c8;
                this.f29067d = c11;
                return;
            default:
                if (c11 < c8) {
                    throw new IllegalArgumentException();
                }
                this.f29066c = c8;
                this.f29067d = c11;
                return;
        }
    }

    @Override // ma.t0
    public final void j(BitSet bitSet) {
        switch (this.f29065b) {
            case 0:
                bitSet.set(this.f29066c, this.f29067d + 1);
                break;
            default:
                bitSet.set(this.f29066c);
                bitSet.set(this.f29067d);
                break;
        }
    }

    @Override // ma.t0
    public final boolean t(char c8) {
        switch (this.f29065b) {
            case 0:
                return this.f29066c <= c8 && c8 <= this.f29067d;
            default:
                return c8 == this.f29066c || c8 == this.f29067d;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final String toString() {
        switch (this.f29065b) {
            case 0:
                return n2.q.j("CharMatcher.inRange('", t0.L(this.f29066c), "', '", t0.L(this.f29067d), "')");
            default:
                return k2.a.W("CharMatcher.anyOf(\"", t0.L(this.f29066c), t0.L(this.f29067d), "\")");
        }
    }
}
