package ma;

import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class z1 extends h1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f29129b;

    public z1(char c8) {
        this.f29129b = c8;
    }

    @Override // ma.t0
    public final void j(BitSet bitSet) {
        bitSet.set(this.f29129b);
    }

    @Override // ma.t0
    public final boolean t(char c8) {
        return c8 == this.f29129b;
    }

    public final String toString() {
        return df.f.l("CharMatcher.is('", t0.L(this.f29129b), "')");
    }
}
