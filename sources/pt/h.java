package pt;

import com.onesignal.user.internal.operations.impl.executors.jQz.pXMeoIIoiRI;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f35640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f35641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f35642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f35643e;

    public h(float f10, float f11, float f12, float f13) {
        this.f35640b = f10;
        this.f35641c = f11;
        this.f35642d = f12;
        this.f35643e = f13;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f35640b == hVar.f35640b && this.f35641c == hVar.f35641c && this.f35642d == hVar.f35642d && this.f35643e == hVar.f35643e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f35643e) + a2.b.a(a2.b.a(Float.hashCode(this.f35640b) * 31, this.f35641c, 31), this.f35642d, 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f35640b), Float.valueOf(this.f35641c), Float.valueOf(this.f35642d), Float.valueOf(this.f35643e)};
        String[] strArrSplit = "b;c;d;e".length() == 0 ? new String[0] : "b;c;d;e".split(pXMeoIIoiRI.MIB);
        StringBuilder sb2 = new StringBuilder();
        s.f.v(h.class, sb2, "[");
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
