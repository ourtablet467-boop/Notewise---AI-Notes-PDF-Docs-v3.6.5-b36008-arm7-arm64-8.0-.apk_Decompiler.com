package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class z0 extends k2.a {
    private final long lastProfileImageUpdatedTimestamp;
    private final int status;
    private final String userEmail;
    private final String userId;
    private final String userName;

    public z0(String str, String str2, String str3, int i11, long j11) {
        this.userId = str;
        this.userEmail = str2;
        this.userName = str3;
        this.status = i11;
        this.lastProfileImageUpdatedTimestamp = j11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z0) {
            z0 z0Var = (z0) obj;
            if (this.status == z0Var.status && this.lastProfileImageUpdatedTimestamp == z0Var.lastProfileImageUpdatedTimestamp && Objects.equals(this.userId, z0Var.userId) && Objects.equals(this.userEmail, z0Var.userEmail) && Objects.equals(this.userName, z0Var.userName)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i11 = this.status;
        long j11 = this.lastProfileImageUpdatedTimestamp;
        String str = this.userId;
        String str2 = this.userEmail;
        String str3 = this.userName;
        return Objects.hashCode(str3) + a2.b.b(a2.b.b(df.f.c(i11 * 31, 31, j11), 31, str), 31, str2);
    }

    public long lastProfileImageUpdatedTimestamp() {
        return this.lastProfileImageUpdatedTimestamp;
    }

    public int status() {
        return this.status;
    }

    public final String toString() {
        Object[] objArr = {this.userId, this.userEmail, this.userName, Integer.valueOf(this.status), Long.valueOf(this.lastProfileImageUpdatedTimestamp)};
        String[] strArrSplit = "userId;userEmail;userName;status;lastProfileImageUpdatedTimestamp".length() == 0 ? new String[0] : "userId;userEmail;userName;status;lastProfileImageUpdatedTimestamp".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(z0.class, sb2, "[");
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

    public String userEmail() {
        return this.userEmail;
    }

    public String userId() {
        return this.userId;
    }

    public String userName() {
        return this.userName;
    }
}
