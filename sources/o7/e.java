package o7;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements m7.e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m7.e f31661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m7.e f31662c;

    public e(m7.e eVar, m7.e eVar2) {
        this.f31661b = eVar;
        this.f31662c = eVar2;
    }

    @Override // m7.e
    public final void a(MessageDigest messageDigest) {
        this.f31661b.a(messageDigest);
        this.f31662c.a(messageDigest);
    }

    @Override // m7.e
    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            e eVar = (e) obj;
            if (this.f31661b.equals(eVar.f31661b) && this.f31662c.equals(eVar.f31662c)) {
                return true;
            }
        }
        return false;
    }

    @Override // m7.e
    public final int hashCode() {
        return this.f31662c.hashCode() + (this.f31661b.hashCode() * 31);
    }

    public final String toString() {
        return "DataCacheKey{sourceKey=" + this.f31661b + ", signature=" + this.f31662c + '}';
    }
}
