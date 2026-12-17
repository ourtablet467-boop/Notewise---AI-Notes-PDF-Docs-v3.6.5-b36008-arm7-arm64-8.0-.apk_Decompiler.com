package u4;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f40858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f40859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f40860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f40861d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f40862e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f40863f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f40864g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f40865h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f40866i;

    public h0(boolean z5, boolean z11, int i11, boolean z12, boolean z13, int i12, int i13, int i14, int i15) {
        this.f40858a = z5;
        this.f40859b = z11;
        this.f40860c = i11;
        this.f40861d = z12;
        this.f40862e = z13;
        this.f40863f = i12;
        this.f40864g = i13;
        this.f40865h = i14;
        this.f40866i = i15;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && (obj instanceof h0)) {
                h0 h0Var = (h0) obj;
                if (this.f40858a == h0Var.f40858a && this.f40859b == h0Var.f40859b && this.f40860c == h0Var.f40860c && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null) && this.f40861d == h0Var.f40861d && this.f40862e == h0Var.f40862e && this.f40863f == h0Var.f40863f && this.f40864g == h0Var.f40864g && this.f40865h == h0Var.f40865h && this.f40866i == h0Var.f40866i) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return ((((((((((((((((this.f40858a ? 1 : 0) * 31) + (this.f40859b ? 1 : 0)) * 31) + this.f40860c) * 923521) + (this.f40861d ? 1 : 0)) * 31) + (this.f40862e ? 1 : 0)) * 31) + this.f40863f) * 31) + this.f40864g) * 31) + this.f40865h) * 31) + this.f40866i;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        s.f.v(h0.class, sb2, "(");
        if (this.f40858a) {
            sb2.append("launchSingleTop ");
        }
        if (this.f40859b) {
            sb2.append("restoreState ");
        }
        int i11 = this.f40866i;
        int i12 = this.f40865h;
        int i13 = this.f40864g;
        int i14 = this.f40863f;
        if (i14 != -1 || i13 != -1 || i12 != -1 || i11 != -1) {
            sb2.append("anim(enterAnim=0x");
            sb2.append(Integer.toHexString(i14));
            sb2.append(" exitAnim=0x");
            sb2.append(Integer.toHexString(i13));
            sb2.append(" popEnterAnim=0x");
            sb2.append(Integer.toHexString(i12));
            sb2.append(" popExitAnim=0x");
            sb2.append(Integer.toHexString(i11));
            sb2.append(")");
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
