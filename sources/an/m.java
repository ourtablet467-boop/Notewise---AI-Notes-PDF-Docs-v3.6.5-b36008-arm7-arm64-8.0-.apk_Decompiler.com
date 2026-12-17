package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends k2.a {
    private final int androidLatestVersionCode;
    private final String androidLatestVersionName;
    private final int androidMinSupportVersionCode;
    private final int chinaAndroidLatestVersionCode;
    private final String chinaAndroidLatestVersionName;
    private final int chinaAndroidMinSupportVersionCode;

    public m(String str, int i11, int i12, String str2, int i13, int i14) {
        this.androidLatestVersionName = str;
        this.androidLatestVersionCode = i11;
        this.androidMinSupportVersionCode = i12;
        this.chinaAndroidLatestVersionName = str2;
        this.chinaAndroidLatestVersionCode = i13;
        this.chinaAndroidMinSupportVersionCode = i14;
    }

    public int androidLatestVersionCode() {
        return this.androidLatestVersionCode;
    }

    public String androidLatestVersionName() {
        return this.androidLatestVersionName;
    }

    public int androidMinSupportVersionCode() {
        return this.androidMinSupportVersionCode;
    }

    public int chinaAndroidLatestVersionCode() {
        return this.chinaAndroidLatestVersionCode;
    }

    public String chinaAndroidLatestVersionName() {
        return this.chinaAndroidLatestVersionName;
    }

    public int chinaAndroidMinSupportVersionCode() {
        return this.chinaAndroidMinSupportVersionCode;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.androidLatestVersionCode == mVar.androidLatestVersionCode && this.androidMinSupportVersionCode == mVar.androidMinSupportVersionCode && this.chinaAndroidLatestVersionCode == mVar.chinaAndroidLatestVersionCode && this.chinaAndroidMinSupportVersionCode == mVar.chinaAndroidMinSupportVersionCode && Objects.equals(this.androidLatestVersionName, mVar.androidLatestVersionName) && Objects.equals(this.chinaAndroidLatestVersionName, mVar.chinaAndroidLatestVersionName)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = this.androidLatestVersionCode;
        int i12 = this.androidMinSupportVersionCode;
        int i13 = this.chinaAndroidLatestVersionCode;
        int i14 = this.chinaAndroidMinSupportVersionCode;
        String str = this.androidLatestVersionName;
        String str2 = this.chinaAndroidLatestVersionName;
        return Objects.hashCode(str2) + a2.b.b(((((((i11 * 31) + i12) * 31) + i13) * 31) + i14) * 31, 31, str);
    }

    public int latestVersionCode(boolean z5) {
        return z5 ? this.chinaAndroidLatestVersionCode : this.androidLatestVersionCode;
    }

    public String latestVersionName(boolean z5) {
        return z5 ? this.chinaAndroidLatestVersionName : this.androidLatestVersionName;
    }

    public int minSupportVersionCode(boolean z5) {
        return z5 ? this.chinaAndroidMinSupportVersionCode : this.androidMinSupportVersionCode;
    }

    public final String toString() {
        Object[] objArr = {this.androidLatestVersionName, Integer.valueOf(this.androidLatestVersionCode), Integer.valueOf(this.androidMinSupportVersionCode), this.chinaAndroidLatestVersionName, Integer.valueOf(this.chinaAndroidLatestVersionCode), Integer.valueOf(this.chinaAndroidMinSupportVersionCode)};
        String[] strArrSplit = "androidLatestVersionName;androidLatestVersionCode;androidMinSupportVersionCode;chinaAndroidLatestVersionName;chinaAndroidLatestVersionCode;chinaAndroidMinSupportVersionCode".length() == 0 ? new String[0] : "androidLatestVersionName;androidLatestVersionCode;androidMinSupportVersionCode;chinaAndroidLatestVersionName;chinaAndroidLatestVersionCode;chinaAndroidMinSupportVersionCode".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(m.class, sb2, "[");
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
