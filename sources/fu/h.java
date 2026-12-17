package fu;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends k2.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f19477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final xu.e f19478c;

    public h(float f10, xu.e eVar) {
        this.f19477b = f10;
        this.f19478c = eVar;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            h hVar = (h) obj;
            if (this.f19477b == hVar.f19477b && this.f19478c.equals(hVar.f19478c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f19478c.hashCode() + (Float.hashCode(this.f19477b) * 31);
    }

    public final String toString() {
        Object[] objArr = {Float.valueOf(this.f19477b), this.f19478c};
        String[] strArrSplit = "b;c".length() == 0 ? new String[0] : "b;c".split(";");
        StringBuilder sb2 = new StringBuilder();
        s.f.v(h.class, sb2, "[");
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
