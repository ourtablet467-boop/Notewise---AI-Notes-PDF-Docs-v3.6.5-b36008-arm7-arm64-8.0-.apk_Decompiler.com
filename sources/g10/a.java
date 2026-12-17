package g10;

import df.f;
import j10.h;
import j10.j;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements h {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f19828f = new a("00000000000000000000000000000000", "0000000000000000", j10.e.f24455d, j10.a.f24450a, false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f19829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f19831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final j10.b f19832d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f19833e;

    public a(String str, String str2, j jVar, j10.b bVar, boolean z5) {
        this.f19829a = str;
        this.f19830b = str2;
        if (jVar == null) {
            throw new NullPointerException("Null traceFlags");
        }
        this.f19831c = jVar;
        if (bVar == null) {
            throw new NullPointerException("Null traceState");
        }
        this.f19832d = bVar;
        this.f19833e = z5;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f19829a.equals(aVar.f19829a) && this.f19830b.equals(aVar.f19830b) && this.f19831c.equals(aVar.f19831c) && this.f19832d.equals(aVar.f19832d) && this.f19833e == aVar.f19833e;
    }

    public final int hashCode() {
        return ((((((((((this.f19829a.hashCode() ^ 1000003) * 1000003) ^ this.f19830b.hashCode()) * 1000003) ^ this.f19831c.hashCode()) * 1000003) ^ this.f19832d.hashCode()) * 1000003) ^ 1237) * 1000003) ^ (this.f19833e ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ImmutableSpanContext{traceId=");
        sb2.append(this.f19829a);
        sb2.append(", spanId=");
        sb2.append(this.f19830b);
        sb2.append(", traceFlags=");
        sb2.append(this.f19831c);
        sb2.append(", traceState=");
        sb2.append(this.f19832d);
        sb2.append(", remote=false, valid=");
        return f.n(sb2, this.f19833e, "}");
    }
}
