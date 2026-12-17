package pu;

import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f35667a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f35668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f35669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f35670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Optional f35671e;

    public b(String str, int i11, boolean z5, boolean z11, Optional optional) {
        this.f35667a = str;
        this.f35668b = i11;
        this.f35669c = z5;
        this.f35670d = z11;
        this.f35671e = optional;
    }

    public static a a() {
        a aVar = new a();
        aVar.f35660e = Optional.empty();
        aVar.d(true);
        aVar.e(true);
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.f35667a.equals(bVar.f35667a) && this.f35668b == bVar.f35668b && this.f35669c == bVar.f35669c && this.f35670d == bVar.f35670d && this.f35671e.equals(bVar.f35671e)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i11 = 1237;
        int iHashCode = (((((this.f35667a.hashCode() ^ 1000003) * 1000003) ^ this.f35668b) * 1000003) ^ (this.f35669c ? 1231 : 1237)) * 1000003;
        if (this.f35670d) {
            i11 = 1231;
        }
        return ((iHashCode ^ i11) * 1000003) ^ this.f35671e.hashCode();
    }

    public final String toString() {
        return "TextFontAndroidInfo{displayName=" + this.f35667a + ", fontResourceId=" + this.f35668b + ", supportsBold=" + this.f35669c + ", supportsItalic=" + this.f35670d + ", fontPreviewTextImageResId=" + this.f35671e + "}";
    }
}
