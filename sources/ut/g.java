package ut;

import io.ably.lib.platform.Oq.tgIawRYiTG;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends k2.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final g f41589d = new g(false, null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f41590e = new g(true, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f41591b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final nw.c f41592c;

    public g(boolean z5, nw.c cVar) {
        this.f41591b = z5;
        this.f41592c = cVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.f41591b == gVar.f41591b && Objects.equals(this.f41592c, gVar.f41592c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f41592c) + (Boolean.hashCode(this.f41591b) * 31);
    }

    public final String toString() {
        Object[] objArr = {Boolean.valueOf(this.f41591b), this.f41592c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(g.class, sb2, tgIawRYiTG.ptRkJBgpvht);
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }
}
