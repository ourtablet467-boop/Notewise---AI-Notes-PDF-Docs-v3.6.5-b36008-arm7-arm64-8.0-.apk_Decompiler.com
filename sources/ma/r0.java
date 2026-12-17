package ma;

import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r0 extends q2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final BitSet f29041c;

    public /* synthetic */ r0(BitSet bitSet, String str) {
        super(str);
        this.f29041c = bitSet.length() + 64 < bitSet.size() ? (BitSet) bitSet.clone() : bitSet;
    }

    @Override // ma.t0
    public final void j(BitSet bitSet) {
        bitSet.or(this.f29041c);
    }

    @Override // ma.t0
    public final boolean t(char c8) {
        return this.f29041c.get(c8);
    }
}
