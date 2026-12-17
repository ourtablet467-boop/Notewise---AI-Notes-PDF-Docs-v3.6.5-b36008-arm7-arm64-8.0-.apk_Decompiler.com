package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends k2.a {
    private final String deviceId;
    private final String email;
    private final String licenseKey;

    public p(String str, String str2, String str3) {
        this.email = str;
        this.licenseKey = str2;
        this.deviceId = str3;
    }

    public String deviceId() {
        return this.deviceId;
    }

    public String email() {
        return this.email;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof p) {
            p pVar = (p) obj;
            if (Objects.equals(this.email, pVar.email) && Objects.equals(this.licenseKey, pVar.licenseKey) && Objects.equals(this.deviceId, pVar.deviceId)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.email;
        String str2 = this.licenseKey;
        String str3 = this.deviceId;
        return Objects.hashCode(str3) + a2.b.b(Objects.hashCode(str) * 31, 31, str2);
    }

    public String licenseKey() {
        return this.licenseKey;
    }

    public final String toString() {
        Object[] objArr = {this.email, this.licenseKey, this.deviceId};
        String[] strArrSplit = "email;licenseKey;deviceId".length() == 0 ? new String[0] : "email;licenseKey;deviceId".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(p.class, sb2, "[");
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
