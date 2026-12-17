package an;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class l extends k2.a {
    private final boolean isActivated;
    private final boolean isActivationInfoValid;

    public l(boolean z5, boolean z11) {
        this.isActivated = z5;
        this.isActivationInfoValid = z11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.isActivated == lVar.isActivated && this.isActivationInfoValid == lVar.isActivationInfoValid) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        boolean z5 = this.isActivated;
        boolean z11 = this.isActivationInfoValid;
        return Boolean.hashCode(z11) + (Boolean.hashCode(z5) * 31);
    }

    public boolean isActivated() {
        return this.isActivated;
    }

    public boolean isActivationInfoValid() {
        return this.isActivationInfoValid;
    }

    public final String toString() {
        Object[] objArr = {Boolean.valueOf(this.isActivated), Boolean.valueOf(this.isActivationInfoValid)};
        String[] strArrSplit = "isActivated;isActivationInfoValid".length() == 0 ? new String[0] : "isActivated;isActivationInfoValid".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(l.class, sb2, "[");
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
