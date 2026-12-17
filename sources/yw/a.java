package yw;

import java.util.Objects;
import ud.mSe.SRcMOMBVE;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final byte[] f47148c;

    public a(String str, byte[] bArr) {
        this.f47147b = str;
        this.f47148c = bArr;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (Objects.equals(this.f47147b, aVar.f47147b) && Objects.equals(this.f47148c, aVar.f47148c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f47148c) + (Objects.hashCode(this.f47147b) * 31);
    }

    public final String toString() {
        Object[] objArr = {this.f47147b, this.f47148c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(a.class, sb2, "[");
        for (int i11 = 0; i11 < strArrSplit.length; i11++) {
            sb2.append(strArrSplit[i11]);
            sb2.append("=");
            sb2.append(objArr[i11]);
            if (i11 != strArrSplit.length - 1) {
                sb2.append(", ");
            }
        }
        sb2.append(SRcMOMBVE.Iyuj);
        return sb2.toString();
    }
}
