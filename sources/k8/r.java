package k8;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f26053c = new r(q.f26034b, 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f26054d = new r(q.f26039g, 1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f26055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f26056b;

    public r(q qVar, int i11) {
        this.f26055a = qVar;
        this.f26056b = i11;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj != null && r.class == obj.getClass()) {
                r rVar = (r) obj;
                if (this.f26055a != rVar.f26055a || this.f26056b != rVar.f26056b) {
                }
            }
            return false;
        }
        return true;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f26055a);
        sb2.append(" ");
        int i11 = this.f26056b;
        if (i11 != 1) {
            str = i11 != 2 ? "null" : "slice";
        } else {
            str = "meet";
        }
        sb2.append(str);
        return sb2.toString();
    }
}
