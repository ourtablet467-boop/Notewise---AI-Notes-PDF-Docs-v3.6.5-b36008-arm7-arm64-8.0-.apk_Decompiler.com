package oz;

import com.huawei.hms.mlsdk.common.internal.client.event.Vv.fTxWeNWwRqg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f33677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f33678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f33679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f33680e;

    public i(float f10, float f11, float f12, float f13) {
        this.f33677b = f10;
        this.f33678c = f11;
        this.f33679d = f12;
        this.f33680e = f13;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f33677b == iVar.f33677b && this.f33678c == iVar.f33678c && this.f33679d == iVar.f33679d && this.f33680e == iVar.f33680e;
    }

    public final int hashCode() {
        return Float.hashCode(this.f33680e) + a2.b.a(a2.b.a(Float.hashCode(this.f33677b) * 31, this.f33678c, 31), this.f33679d, 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f33677b), Float.valueOf(this.f33678c), Float.valueOf(this.f33679d), Float.valueOf(this.f33680e)};
        String str = fTxWeNWwRqg.laQYPbkm;
        String[] strArrSplit = str.length() == 0 ? new String[0] : str.split(";");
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
