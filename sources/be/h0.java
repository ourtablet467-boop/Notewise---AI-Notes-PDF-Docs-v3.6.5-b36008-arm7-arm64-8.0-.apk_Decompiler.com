package be;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h0 extends q1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f2803b;

    public h0(String str, byte[] bArr) {
        this.f2802a = str;
        this.f2803b = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof q1) {
            q1 q1Var = (q1) obj;
            h0 h0Var = (h0) q1Var;
            if (this.f2802a.equals(h0Var.f2802a)) {
                if (Arrays.equals(this.f2803b, q1Var instanceof h0 ? ((h0) q1Var).f2803b : h0Var.f2803b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f2802a.hashCode() ^ 1000003) * 1000003) ^ Arrays.hashCode(this.f2803b);
    }

    public final String toString() {
        return "File{filename=" + this.f2802a + ", contents=" + Arrays.toString(this.f2803b) + "}";
    }
}
