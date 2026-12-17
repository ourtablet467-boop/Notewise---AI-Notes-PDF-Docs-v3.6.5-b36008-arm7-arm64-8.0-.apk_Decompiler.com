package g30;

import c30.n;
import gt.ZllD.AZrwAcPg;
import java.util.Locale;
import z.d;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f19862a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f19863b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f19864c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f19865d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f19866e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f19867f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f19868g;

    public b(String str, String str2, String str3, n nVar, int i11, a aVar) {
        if (f30.a.f18987a) {
            Thread.currentThread().getStackTrace();
        }
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.f19863b = str;
        if (str2 == null) {
            throw new NullPointerException("Null description");
        }
        this.f19864c = str2;
        if (str3 == null) {
            throw new NullPointerException("Null unit");
        }
        this.f19865d = str3;
        this.f19866e = nVar;
        if (i11 == 0) {
            throw new NullPointerException("Null valueType");
        }
        this.f19867f = i11;
        this.f19868g = aVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f19863b.equalsIgnoreCase(bVar.f19863b) && this.f19864c.equals(bVar.f19864c) && this.f19865d.equals(bVar.f19865d) && this.f19866e.equals(bVar.f19866e) && d.b(this.f19867f, bVar.f19867f);
    }

    public final int hashCode() {
        int i11 = this.f19862a;
        if (i11 != 0) {
            return i11;
        }
        int iHashCode = ((((((((this.f19863b.toLowerCase(Locale.ROOT).hashCode() ^ 1000003) * 1000003) ^ this.f19864c.hashCode()) * 1000003) ^ this.f19865d.hashCode()) * 1000003) ^ this.f19866e.hashCode()) * 1000003) ^ d.e(this.f19867f);
        this.f19862a = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder("InstrumentDescriptor{name=");
        sb2.append(this.f19863b);
        sb2.append(AZrwAcPg.mZxDHDcynIktBE);
        sb2.append(this.f19864c);
        sb2.append(", unit=");
        sb2.append(this.f19865d);
        sb2.append(", type=");
        sb2.append(this.f19866e);
        sb2.append(", valueType=");
        int i11 = this.f19867f;
        if (i11 != 1) {
            str = i11 != 2 ? "null" : "DOUBLE";
        } else {
            str = "LONG";
        }
        sb2.append(str);
        sb2.append(", advice=");
        sb2.append(this.f19868g);
        sb2.append("}");
        return sb2.toString();
    }
}
