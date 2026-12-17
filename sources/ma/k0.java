package ma;

import java.util.Arrays;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k0 extends t0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char[] f28777b;

    public k0() {
        char[] charArray = "-_@=,;".toCharArray();
        this.f28777b = charArray;
        Arrays.sort(charArray);
    }

    @Override // ma.t0
    public final void j(BitSet bitSet) {
        for (char c8 : this.f28777b) {
            bitSet.set(c8);
        }
    }

    @Override // ma.t0
    public final boolean t(char c8) {
        return Arrays.binarySearch(this.f28777b, c8) >= 0;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CharMatcher.anyOf(\"");
        for (char c8 : this.f28777b) {
            sb2.append(t0.L(c8));
        }
        sb2.append("\")");
        return sb2.toString();
    }
}
