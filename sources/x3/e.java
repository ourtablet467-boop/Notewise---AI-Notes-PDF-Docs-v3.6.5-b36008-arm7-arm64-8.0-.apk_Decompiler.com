package x3;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f44925c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f44926d;

    public e(String str, String str2, String str3) {
        super("COMM");
        this.f44924b = str;
        this.f44925c = str2;
        this.f44926d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (Objects.equals(this.f44925c, eVar.f44925c) && Objects.equals(this.f44924b, eVar.f44924b) && Objects.equals(this.f44926d, eVar.f44926d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = 0;
        String str = this.f44924b;
        int iHashCode2 = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44925c;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f44926d;
        if (str3 != null) {
            iHashCode = str3.hashCode();
        }
        return iHashCode3 + iHashCode;
    }

    @Override // x3.i
    public final String toString() {
        return this.f44933a + ": language=" + this.f44924b + ", description=" + this.f44925c + ", text=" + this.f44926d;
    }
}
