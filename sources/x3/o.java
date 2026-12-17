package x3;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f44948c;

    public o(String str, String str2, String str3) {
        super(str);
        this.f44947b = str2;
        this.f44948c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && o.class == obj.getClass()) {
            o oVar = (o) obj;
            if (this.f44933a.equals(oVar.f44933a) && Objects.equals(this.f44947b, oVar.f44947b) && Objects.equals(this.f44948c, oVar.f44948c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iT = k2.a.T(527, 31, this.f44933a);
        int iHashCode = 0;
        String str = this.f44947b;
        int iHashCode2 = (iT + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44948c;
        if (str2 != null) {
            iHashCode = str2.hashCode();
        }
        return iHashCode2 + iHashCode;
    }

    @Override // x3.i
    public final String toString() {
        return this.f44933a + ": url=" + this.f44948c;
    }
}
