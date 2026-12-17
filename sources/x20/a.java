package x20;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements z20.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l30.a f44854a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u20.a f44855b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f44856c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f44857d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j10.h f44858e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h10.i f44859f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f44860g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final c10.b f44861h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b10.i f44862i;

    public a(l30.a aVar, u20.a aVar2, long j11, long j12, j10.h hVar, h10.i iVar, int i11, c10.a aVar3, b10.i iVar2) {
        if (aVar == null) {
            throw new NullPointerException("Null resource");
        }
        this.f44854a = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null instrumentationScopeInfo");
        }
        this.f44855b = aVar2;
        this.f44856c = j11;
        this.f44857d = j12;
        if (hVar == null) {
            throw new NullPointerException("Null spanContext");
        }
        this.f44858e = hVar;
        if (iVar == null) {
            throw new NullPointerException("Null severity");
        }
        this.f44859f = iVar;
        this.f44860g = i11;
        if (aVar3 == null) {
            throw new NullPointerException("Null extendedAttributes");
        }
        this.f44861h = aVar3;
        this.f44862i = iVar2;
    }

    @Override // y20.a
    public final h10.i a() {
        return this.f44859f;
    }

    @Override // y20.a
    public final b10.i b() {
        return this.f44862i;
    }

    @Override // y20.a
    public final long c() {
        return this.f44857d;
    }

    @Override // y20.a
    public final int d() {
        return this.f44860g;
    }

    @Override // y20.a
    public final String e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        b10.i iVar = aVar.f44862i;
        if (!this.f44854a.equals(aVar.f44854a) || !this.f44855b.equals(aVar.f44855b) || this.f44856c != aVar.f44856c || this.f44857d != aVar.f44857d || !this.f44858e.equals(aVar.f44858e) || !this.f44859f.equals(aVar.f44859f) || this.f44860g != aVar.f44860g || !this.f44861h.equals(aVar.f44861h)) {
            return false;
        }
        b10.i iVar2 = this.f44862i;
        if (iVar2 == null) {
            if (iVar != null) {
                return false;
            }
        } else if (!iVar2.equals(iVar)) {
            return false;
        }
        return true;
    }

    @Override // z20.a
    public final c10.b f() {
        return this.f44861h;
    }

    @Override // y20.a
    public final j10.h g() {
        return this.f44858e;
    }

    @Override // y20.a
    public final String h() {
        return null;
    }

    public final int hashCode() {
        int iHashCode = (((this.f44854a.hashCode() ^ 1000003) * 1000003) ^ this.f44855b.hashCode()) * 1000003;
        long j11 = this.f44856c;
        int i11 = (iHashCode ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f44857d;
        int iHashCode2 = (((((((((i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003) ^ this.f44858e.hashCode()) * 1000003) ^ this.f44859f.hashCode()) * (-721379959)) ^ this.f44860g) * 1000003) ^ this.f44861h.hashCode()) * 1000003;
        b10.i iVar = this.f44862i;
        return (iHashCode2 ^ (iVar == null ? 0 : iVar.hashCode())) * 1000003;
    }

    @Override // y20.a
    public final long i() {
        return this.f44856c;
    }

    @Override // y20.a
    public final l30.a j() {
        return this.f44854a;
    }

    @Override // y20.a
    public final u20.a k() {
        return this.f44855b;
    }

    public final String toString() {
        return "ExtendedSdkLogRecordData{resource=" + this.f44854a + ", instrumentationScopeInfo=" + this.f44855b + ", timestampEpochNanos=" + this.f44856c + ", observedTimestampEpochNanos=" + this.f44857d + ", spanContext=" + this.f44858e + ", severity=" + this.f44859f + ", severityText=null, totalAttributeCount=" + this.f44860g + ", extendedAttributes=" + this.f44861h + ", bodyValue=" + this.f44862i + ", eventName=null}";
    }
}
