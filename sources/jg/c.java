package jg;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f25120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f25121c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f25122d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f25123e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f25124f;

    public c(String str, String str2, String str3, String str4, long j11) {
        this.f25120b = str;
        this.f25121c = str2;
        this.f25122d = str3;
        this.f25123e = str4;
        this.f25124f = j11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof e) {
            c cVar = (c) ((e) obj);
            if (this.f25120b.equals(cVar.f25120b) && this.f25121c.equals(cVar.f25121c) && this.f25122d.equals(cVar.f25122d) && this.f25123e.equals(cVar.f25123e) && this.f25124f == cVar.f25124f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((((((this.f25120b.hashCode() ^ 1000003) * 1000003) ^ this.f25121c.hashCode()) * 1000003) ^ this.f25122d.hashCode()) * 1000003) ^ this.f25123e.hashCode()) * 1000003;
        long j11 = this.f25124f;
        return iHashCode ^ ((int) ((j11 >>> 32) ^ j11));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutId=");
        sb2.append(this.f25120b);
        sb2.append(", variantId=");
        sb2.append(this.f25121c);
        sb2.append(", parameterKey=");
        sb2.append(this.f25122d);
        sb2.append(", parameterValue=");
        sb2.append(this.f25123e);
        sb2.append(", templateVersion=");
        return a2.b.j(sb2, this.f25124f, "}");
    }
}
