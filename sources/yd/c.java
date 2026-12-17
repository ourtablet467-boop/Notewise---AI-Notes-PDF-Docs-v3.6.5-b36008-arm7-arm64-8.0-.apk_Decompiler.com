package yd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f46207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f46208c;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public c(String str, String str2, String str3) {
        if (str == null) {
            throw new NullPointerException("Null crashlyticsInstallId");
        }
        this.f46206a = str;
        this.f46207b = str2;
        this.f46208c = str3;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003f  */
    /* JADX WARN: Code duplicated, block: B:22:0x0042  */
    /* JADX WARN: Code duplicated, block: B:23:0x0044  */
    /* JADX WARN: Code duplicated, block: B:25:0x004c  */
    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            c cVar = (c) obj;
            String str2 = cVar.f46208c;
            String str3 = cVar.f46207b;
            if (this.f46206a.equals(cVar.f46206a)) {
                String str4 = this.f46207b;
                if (str4 == null) {
                    if (str3 == null) {
                        str = this.f46208c;
                        if (str == null) {
                            if (str2 == null) {
                                return true;
                            }
                        } else if (str.equals(str2)) {
                            return true;
                        }
                    }
                } else if (str4.equals(str3)) {
                    str = this.f46208c;
                    if (str == null) {
                        if (str2 == null) {
                            return true;
                        }
                    } else if (str.equals(str2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f46206a.hashCode() ^ 1000003) * 1000003;
        int iHashCode2 = 0;
        String str = this.f46207b;
        int iHashCode3 = (iHashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f46208c;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return iHashCode3 ^ iHashCode2;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InstallIds{crashlyticsInstallId=");
        sb2.append(this.f46206a);
        sb2.append(", firebaseInstallationId=");
        sb2.append(this.f46207b);
        sb2.append(", firebaseAuthenticationToken=");
        return a2.b.k(sb2, this.f46208c, "}");
    }
}
