package t8;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q8.c f40157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f40158b;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public k(q8.c cVar, byte[] bArr) {
        if (cVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f40157a = cVar;
        this.f40158b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (this.f40157a.equals(kVar.f40157a)) {
            return Arrays.equals(this.f40158b, kVar.f40158b);
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f40157a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f40158b);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f40157a + ", bytes=[...]}";
    }
}
