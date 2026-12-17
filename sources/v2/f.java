package v2;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f42085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f42086c;

    public f(String str, String str2, String str3) {
        this.f42084a = str;
        this.f42085b = str2;
        this.f42086c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (Objects.equals(this.f42084a, fVar.f42084a) && Objects.equals(this.f42085b, fVar.f42085b) && Objects.equals(this.f42086c, fVar.f42086c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f42084a.hashCode() * 31;
        int iHashCode2 = 0;
        String str = this.f42085b;
        int iHashCode3 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f42086c;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return iHashCode3 + iHashCode2;
    }
}
