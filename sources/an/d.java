package an;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends k2.a {
    private final cy.c0 alreadyActivatedDeviceInfo;
    private final boolean isActivated;

    public d(boolean z5, cy.c0 c0Var) {
        this.isActivated = z5;
        this.alreadyActivatedDeviceInfo = c0Var;
    }

    public cy.c0 alreadyActivatedDeviceInfo() {
        return this.alreadyActivatedDeviceInfo;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            d dVar = (d) obj;
            if (this.isActivated == dVar.isActivated && Objects.equals(this.alreadyActivatedDeviceInfo, dVar.alreadyActivatedDeviceInfo)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        boolean z5 = this.isActivated;
        cy.c0 c0Var = this.alreadyActivatedDeviceInfo;
        return Objects.hashCode(c0Var) + (Boolean.hashCode(z5) * 31);
    }

    public boolean isActivated() {
        return this.isActivated;
    }

    public final String toString() {
        Object[] objArr = {Boolean.valueOf(this.isActivated), this.alreadyActivatedDeviceInfo};
        String[] strArrSplit = "isActivated;alreadyActivatedDeviceInfo".length() == 0 ? new String[0] : "isActivated;alreadyActivatedDeviceInfo".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(d.class, sb2, "[");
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
