package an;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class j extends k2.a {
    private final int unlimitedDiscountPercentage;

    public j(int i11) {
        this.unlimitedDiscountPercentage = i11;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof j) && this.unlimitedDiscountPercentage == ((j) obj).unlimitedDiscountPercentage;
    }

    public final int hashCode() {
        return this.unlimitedDiscountPercentage;
    }

    public final String toString() {
        Object[] objArr = {Integer.valueOf(this.unlimitedDiscountPercentage)};
        String[] strArrSplit = "unlimitedDiscountPercentage".length() == 0 ? new String[0] : "unlimitedDiscountPercentage".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(j.class, sb2, "[");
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

    public int unlimitedDiscountPercentage() {
        return this.unlimitedDiscountPercentage;
    }
}
