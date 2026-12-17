package pu;

import java.util.Optional;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f35656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f35657b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f35658c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f35659d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Optional f35660e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public byte f35661f;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final b a() {
        String str;
        if (this.f35661f == 7 && (str = this.f35656a) != null) {
            return new b(str, this.f35657b, this.f35658c, this.f35659d, this.f35660e);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f35656a == null) {
            sb2.append(" displayName");
        }
        if ((this.f35661f & 1) == 0) {
            sb2.append(" fontResourceId");
        }
        if ((this.f35661f & 2) == 0) {
            sb2.append(" supportsBold");
        }
        if ((this.f35661f & 4) == 0) {
            sb2.append(" supportsItalic");
        }
        throw new IllegalStateException(xt.c.f(sb2, "Missing required properties:"));
    }

    public final void b(int i11) {
        this.f35660e = Optional.of(Integer.valueOf(i11));
    }

    public final void c(int i11) {
        this.f35657b = i11;
        this.f35661f = (byte) (this.f35661f | 1);
    }

    public final void d(boolean z5) {
        this.f35658c = z5;
        this.f35661f = (byte) (this.f35661f | 2);
    }

    public final void e(boolean z5) {
        this.f35659d = z5;
        this.f35661f = (byte) (this.f35661f | 4);
    }
}
