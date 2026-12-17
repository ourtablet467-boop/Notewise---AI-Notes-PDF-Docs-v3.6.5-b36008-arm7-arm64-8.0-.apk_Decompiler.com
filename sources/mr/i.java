package mr;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f29369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f29370c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f29371d;

    public i(String str, int i11, boolean z5) {
        this.f29369b = str;
        this.f29370c = i11;
        this.f29371d = z5;
    }

    public static i m0(String str) {
        return new i(str, 0, false);
    }

    public static i n0(String str) {
        return new i(str, -1, false);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (this.f29371d == iVar.f29371d && this.f29370c == iVar.f29370c && Objects.equals(this.f29369b, iVar.f29369b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f29369b) + (((Boolean.hashCode(this.f29371d) * 31) + this.f29370c) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f29369b, Integer.valueOf(this.f29370c), Boolean.valueOf(this.f29371d)};
        String[] strArrSplit = "b;c;d".length() == 0 ? new String[0] : "b;c;d".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(i.class, sb2, "[");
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
