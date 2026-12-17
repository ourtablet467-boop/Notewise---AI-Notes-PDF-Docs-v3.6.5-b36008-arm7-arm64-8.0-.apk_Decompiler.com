package x3;

import io.ably.lib.platform.Oq.tgIawRYiTG;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes2.dex */
public final class k extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f44935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f44936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f44937d;

    public k(String str, String str2, String str3) {
        super("----");
        this.f44935b = str;
        this.f44936c = str2;
        this.f44937d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (Objects.equals(this.f44936c, kVar.f44936c) && Objects.equals(this.f44935b, kVar.f44935b) && Objects.equals(this.f44937d, kVar.f44937d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f44935b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f44936c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f44937d;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    @Override // x3.i
    public final String toString() {
        return this.f44933a + tgIawRYiTG.EnU + this.f44935b + ", description=" + this.f44936c;
    }
}
