package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class v extends k2.a {
    private final boolean available;
    private final Double remainingPercentage;
    private final Double usedPercentage;

    public v(boolean z5, Double d11, Double d12) {
        this.available = z5;
        this.remainingPercentage = d11;
        this.usedPercentage = d12;
    }

    public boolean available() {
        return this.available;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof v) {
            v vVar = (v) obj;
            if (this.available == vVar.available && Objects.equals(this.remainingPercentage, vVar.remainingPercentage) && Objects.equals(this.usedPercentage, vVar.usedPercentage)) {
                return true;
            }
        }
        return false;
    }

    public int getRemainingPercentageInt() {
        Double d11 = this.remainingPercentage;
        if (d11 != null) {
            return (int) (d11.doubleValue() * 100.0d);
        }
        return 0;
    }

    public final int hashCode() {
        boolean z5 = this.available;
        Double d11 = this.remainingPercentage;
        Double d12 = this.usedPercentage;
        return Objects.hashCode(d12) + ((Objects.hashCode(d11) + (Boolean.hashCode(z5) * 31)) * 31);
    }

    public Double remainingPercentage() {
        return this.remainingPercentage;
    }

    public final String toString() {
        Object[] objArr = {Boolean.valueOf(this.available), this.remainingPercentage, this.usedPercentage};
        String[] strArrSplit = "available;remainingPercentage;usedPercentage".length() == 0 ? new String[0] : "available;remainingPercentage;usedPercentage".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(v.class, sb2, "[");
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

    public Double usedPercentage() {
        return this.usedPercentage;
    }
}
