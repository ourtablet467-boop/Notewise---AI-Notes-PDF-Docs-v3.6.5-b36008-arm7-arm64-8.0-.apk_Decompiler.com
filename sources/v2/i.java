package v2;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f42095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f42096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f42097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f42098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f42099e;

    public i(String str, String str2, String str3, String str4, String str5) {
        this.f42095a = str;
        this.f42096b = str2;
        this.f42097c = str3;
        this.f42098d = str4;
        this.f42099e = str5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return Objects.equals(this.f42095a, iVar.f42095a) && Objects.equals(this.f42096b, iVar.f42096b) && Objects.equals(this.f42097c, iVar.f42097c) && Objects.equals(this.f42098d, iVar.f42098d) && Objects.equals(this.f42099e, iVar.f42099e);
    }

    public final int hashCode() {
        int iHashCode = 0;
        String str = this.f42095a;
        int iHashCode2 = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f42096b;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f42097c;
        int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.f42098d;
        int iHashCode5 = (iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31;
        String str5 = this.f42099e;
        if (str5 != null) {
            iHashCode = str5.hashCode();
        }
        return iHashCode5 + iHashCode;
    }
}
