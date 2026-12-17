package g5;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19917a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f19918b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f19919c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19920d;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                int i11 = this.f19917a;
                if (i11 == aVar.f19917a) {
                    if (i11 != 8 || Math.abs(this.f19920d - this.f19918b) != 1 || this.f19920d != aVar.f19918b || this.f19918b != aVar.f19920d) {
                        if (this.f19920d == aVar.f19920d && this.f19918b == aVar.f19918b) {
                            Object obj2 = this.f19919c;
                            if (obj2 != null) {
                                if (!obj2.equals(aVar.f19919c)) {
                                }
                            } else if (aVar.f19919c != null) {
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f19917a * 31) + this.f19918b) * 31) + this.f19920d;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("[");
        int i11 = this.f19917a;
        if (i11 == 1) {
            str = "add";
        } else if (i11 == 2) {
            str = "rm";
        } else if (i11 != 4) {
            str = i11 != 8 ? "??" : "mv";
        } else {
            str = "up";
        }
        sb2.append(str);
        sb2.append(",s:");
        sb2.append(this.f19918b);
        sb2.append("c:");
        sb2.append(this.f19920d);
        sb2.append(",p:");
        sb2.append(this.f19919c);
        sb2.append("]");
        return sb2.toString();
    }
}
