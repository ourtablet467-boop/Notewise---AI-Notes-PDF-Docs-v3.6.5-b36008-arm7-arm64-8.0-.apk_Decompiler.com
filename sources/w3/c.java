package w3;

import java.util.Arrays;
import k2.e0;
import k2.g0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f43828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f43829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f43830c;

    public c(String str, String str2, byte[] bArr) {
        this.f43828a = bArr;
        this.f43829b = str;
        this.f43830c = str2;
    }

    @Override // k2.g0
    public final void b(e0 e0Var) {
        String str = this.f43829b;
        if (str != null) {
            e0Var.f25466a = str;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f43828a, ((c) obj).f43828a);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f43828a);
    }

    public final String toString() {
        return a2.b.g(this.f43828a.length, "\"", k2.a.Y("ICY: title=\"", this.f43829b, "\", url=\"", this.f43830c, "\", rawMetadata.length=\""));
    }
}
