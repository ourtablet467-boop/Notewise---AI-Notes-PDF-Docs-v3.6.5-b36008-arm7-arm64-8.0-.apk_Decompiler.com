package s8;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class p extends b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f39136a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f39137b;

    public p(byte[] bArr, byte[] bArr2) {
        this.f39136a = bArr;
        this.f39137b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof b0) {
            b0 b0Var = (b0) obj;
            boolean z5 = b0Var instanceof p;
            p pVar = (p) b0Var;
            if (Arrays.equals(this.f39136a, z5 ? pVar.f39136a : pVar.f39136a)) {
                p pVar2 = (p) b0Var;
                if (Arrays.equals(this.f39137b, z5 ? pVar2.f39137b : pVar2.f39137b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((Arrays.hashCode(this.f39136a) ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f39137b);
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f39136a) + ", encryptedBlob=" + Arrays.toString(this.f39137b) + "}";
    }
}
