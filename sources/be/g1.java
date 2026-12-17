package be;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f2796a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2797b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte f2798c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2799d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Serializable f2800e;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public h1 a() {
        String str;
        String str2;
        if (this.f2798c == 3 && (str = this.f2796a) != null && (str2 = (String) this.f2800e) != null) {
            return new h1(str, this.f2799d, str2, this.f2797b);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f2798c & 1) == 0) {
            sb2.append(" platform");
        }
        if (this.f2796a == null) {
            sb2.append(" version");
        }
        if (((String) this.f2800e) == null) {
            sb2.append(" buildVersion");
        }
        if ((this.f2798c & 2) == 0) {
            sb2.append(" jailbroken");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }
}
