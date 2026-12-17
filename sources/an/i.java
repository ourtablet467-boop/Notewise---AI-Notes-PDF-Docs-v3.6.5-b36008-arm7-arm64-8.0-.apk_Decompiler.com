package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class i extends k2.a {
    private final String currency;
    private final String platform;

    public i(String str, String str2) {
        this.currency = str;
        this.platform = str2;
    }

    public String currency() {
        return this.currency;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (Objects.equals(this.currency, iVar.currency) && Objects.equals(this.platform, iVar.platform)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.currency;
        String str2 = this.platform;
        return Objects.hashCode(str2) + (Objects.hashCode(str) * 31);
    }

    public String platform() {
        return this.platform;
    }

    public final String toString() {
        Object[] objArr = {this.currency, this.platform};
        String[] strArrSplit = "currency;platform".length() == 0 ? new String[0] : "currency;platform".split(";");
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

    public i(String str) {
        this(str, "android");
    }
}
