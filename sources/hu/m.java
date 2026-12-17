package hu;

import cy.u;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f22581b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f22582c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f22583d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f22584e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f22585f;

    public m(boolean z5, int i11, int i12, u uVar, boolean z11) {
        this.f22581b = z5;
        this.f22582c = i11;
        this.f22583d = i12;
        this.f22584e = uVar;
        this.f22585f = z11;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            m mVar = (m) obj;
            if (this.f22581b == mVar.f22581b && this.f22585f == mVar.f22585f && this.f22582c == mVar.f22582c && this.f22583d == mVar.f22583d && Objects.equals(this.f22584e, mVar.f22584e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.f22584e) + ((((((Boolean.hashCode(this.f22585f) + (Boolean.hashCode(this.f22581b) * 31)) * 31) + this.f22582c) * 31) + this.f22583d) * 31);
    }

    public final String toString() {
        Object[] objArr = {Boolean.valueOf(this.f22581b), Integer.valueOf(this.f22582c), Integer.valueOf(this.f22583d), this.f22584e, Boolean.valueOf(this.f22585f)};
        String[] strArrSplit = "b;c;d;e;f".length() == 0 ? new String[0] : "b;c;d;e;f".split(";");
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
