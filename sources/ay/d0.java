package ay;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d0 extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f1823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f1824c;

    public d0(String str, String str2) {
        this.f1823b = str;
        this.f1824c = str2;
    }

    public static d0 m0(String str) {
        return new d0(null, str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d0) {
            d0 d0Var = (d0) obj;
            if (Objects.equals(this.f1823b, d0Var.f1823b) && Objects.equals(this.f1824c, d0Var.f1824c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f1823b, this.f1824c);
    }

    public final String toString() {
        String str = this.f1823b;
        if (str != null) {
            return "SketchItemId_Group_" + str;
        }
        String str2 = this.f1824c;
        if (str2 == null) {
            return "SketchItemId_Unknown";
        }
        return "SketchItemId_Block_" + str2;
    }
}
