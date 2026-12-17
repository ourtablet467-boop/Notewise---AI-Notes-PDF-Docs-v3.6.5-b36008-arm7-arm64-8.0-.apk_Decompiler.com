package v3;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import k2.e0;
import k2.g0;
import k2.i0;
import n2.r;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f42133a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f42134b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f42135c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f42136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f42137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f42138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f42139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final byte[] f42140h;

    public a(int i11, String str, String str2, int i12, int i13, int i14, int i15, byte[] bArr) {
        this.f42133a = i11;
        this.f42134b = str;
        this.f42135c = str2;
        this.f42136d = i12;
        this.f42137e = i13;
        this.f42138f = i14;
        this.f42139g = i15;
        this.f42140h = bArr;
    }

    public static a d(r rVar) {
        int iM = rVar.m();
        String strO = i0.o(rVar.x(rVar.m(), StandardCharsets.US_ASCII));
        String strX = rVar.x(rVar.m(), StandardCharsets.UTF_8);
        int iM2 = rVar.m();
        int iM3 = rVar.m();
        int iM4 = rVar.m();
        int iM5 = rVar.m();
        int iM6 = rVar.m();
        byte[] bArr = new byte[iM6];
        rVar.k(bArr, 0, iM6);
        return new a(iM, strO, strX, iM2, iM3, iM4, iM5, bArr);
    }

    @Override // k2.g0
    public final void b(e0 e0Var) {
        e0Var.a(this.f42133a, this.f42140h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && a.class == obj.getClass()) {
            a aVar = (a) obj;
            if (this.f42133a == aVar.f42133a && this.f42134b.equals(aVar.f42134b) && this.f42135c.equals(aVar.f42135c) && this.f42136d == aVar.f42136d && this.f42137e == aVar.f42137e && this.f42138f == aVar.f42138f && this.f42139g == aVar.f42139g && Arrays.equals(this.f42140h, aVar.f42140h)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f42140h) + ((((((((k2.a.T(k2.a.T((527 + this.f42133a) * 31, 31, this.f42134b), 31, this.f42135c) + this.f42136d) * 31) + this.f42137e) * 31) + this.f42138f) * 31) + this.f42139g) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.f42134b + ", description=" + this.f42135c;
    }
}
