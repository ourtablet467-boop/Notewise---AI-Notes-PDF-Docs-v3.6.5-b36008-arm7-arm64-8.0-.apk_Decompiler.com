package x3;

import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f44928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f44929d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f44930e;

    public f(String str, String str2, String str3, byte[] bArr) {
        super("GEOB");
        this.f44927b = str;
        this.f44928c = str2;
        this.f44929d = str3;
        this.f44930e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (Objects.equals(this.f44927b, fVar.f44927b) && Objects.equals(this.f44928c, fVar.f44928c) && Objects.equals(this.f44929d, fVar.f44929d) && Arrays.equals(this.f44930e, fVar.f44930e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        String str = this.f44927b;
        int iHashCode2 = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44928c;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f44929d;
        if (str3 != null) {
            iHashCode = str3.hashCode();
        }
        return Arrays.hashCode(this.f44930e) + ((iHashCode3 + iHashCode) * 31);
    }

    @Override // x3.i
    public final String toString() {
        return this.f44933a + ": mimeType=" + this.f44927b + ", filename=" + this.f44928c + ", description=" + this.f44929d;
    }
}
