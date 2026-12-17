package x3;

import java.util.Arrays;
import java.util.Objects;
import k2.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44908b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f44909c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f44910d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f44911e;

    public a(String str, String str2, int i11, byte[] bArr) {
        super("APIC");
        this.f44908b = str;
        this.f44909c = str2;
        this.f44910d = i11;
        this.f44911e = bArr;
    }

    @Override // k2.g0
    public final void b(e0 e0Var) {
        e0Var.a(this.f44910d, this.f44911e);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f44910d == aVar.f44910d && Objects.equals(this.f44908b, aVar.f44908b) && Objects.equals(this.f44909c, aVar.f44909c) && Arrays.equals(this.f44911e, aVar.f44911e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = (527 + this.f44910d) * 31;
        int iHashCode = 0;
        String str = this.f44908b;
        int iHashCode2 = (i11 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44909c;
        if (str2 != null) {
            iHashCode = str2.hashCode();
        }
        return Arrays.hashCode(this.f44911e) + ((iHashCode2 + iHashCode) * 31);
    }

    @Override // x3.i
    public final String toString() {
        return this.f44933a + ": mimeType=" + this.f44908b + ", description=" + this.f44909c;
    }
}
