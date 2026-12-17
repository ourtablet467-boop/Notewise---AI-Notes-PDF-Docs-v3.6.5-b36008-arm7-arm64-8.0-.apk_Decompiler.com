package j3;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f24596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f24597b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f24598c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f24599d;

    public f0(int i11, byte[] bArr, int i12, int i13) {
        this.f24596a = i11;
        this.f24597b = bArr;
        this.f24598c = i12;
        this.f24599d = i13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f0.class == obj.getClass()) {
            f0 f0Var = (f0) obj;
            if (this.f24596a == f0Var.f24596a && this.f24598c == f0Var.f24598c && this.f24599d == f0Var.f24599d && Arrays.equals(this.f24597b, f0Var.f24597b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f24597b) + (this.f24596a * 31)) * 31) + this.f24598c) * 31) + this.f24599d;
    }
}
