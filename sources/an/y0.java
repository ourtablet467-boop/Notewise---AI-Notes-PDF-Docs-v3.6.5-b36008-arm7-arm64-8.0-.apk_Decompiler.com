package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class y0 extends k2.a {
    private final boolean isSuccessful;
    private final Integer retryAfterSeconds;

    public y0(boolean z5, Integer num) {
        this.isSuccessful = z5;
        this.retryAfterSeconds = num;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof y0) {
            y0 y0Var = (y0) obj;
            if (this.isSuccessful == y0Var.isSuccessful && Objects.equals(this.retryAfterSeconds, y0Var.retryAfterSeconds)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        boolean z5 = this.isSuccessful;
        Integer num = this.retryAfterSeconds;
        return Objects.hashCode(num) + (Boolean.hashCode(z5) * 31);
    }

    public boolean isSuccessful() {
        return this.isSuccessful;
    }

    public Integer retryAfterSeconds() {
        return this.retryAfterSeconds;
    }

    public final String toString() {
        Object[] objArr = {Boolean.valueOf(this.isSuccessful), this.retryAfterSeconds};
        String[] strArrSplit = "isSuccessful;retryAfterSeconds".length() == 0 ? new String[0] : "isSuccessful;retryAfterSeconds".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(y0.class, sb2, "[");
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
