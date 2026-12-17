package x20;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements y20.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l30.a f44865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u20.a f44866b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f44867c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f44868d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final j10.h f44869e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final h10.i f44870f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b10.e f44871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f44872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b10.i f44873i;

    public c(l30.a aVar, u20.a aVar2, long j11, long j12, j10.h hVar, h10.i iVar, b10.a aVar3, int i11, b10.i iVar2) {
        if (aVar == null) {
            throw new NullPointerException("Null resource");
        }
        this.f44865a = aVar;
        if (aVar2 == null) {
            throw new NullPointerException("Null instrumentationScopeInfo");
        }
        this.f44866b = aVar2;
        this.f44867c = j11;
        this.f44868d = j12;
        if (hVar == null) {
            throw new NullPointerException("Null spanContext");
        }
        this.f44869e = hVar;
        if (iVar == null) {
            throw new NullPointerException("Null severity");
        }
        this.f44870f = iVar;
        if (aVar3 == null) {
            throw new NullPointerException("Null attributes");
        }
        this.f44871g = aVar3;
        this.f44872h = i11;
        this.f44873i = iVar2;
    }

    @Override // y20.a
    public final h10.i a() {
        return this.f44870f;
    }

    @Override // y20.a
    public final b10.i b() {
        return this.f44873i;
    }

    @Override // y20.a
    public final long c() {
        return this.f44868d;
    }

    @Override // y20.a
    public final int d() {
        return this.f44872h;
    }

    @Override // y20.a
    public final String e() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        b10.i iVar = cVar.f44873i;
        if (!this.f44865a.equals(cVar.f44865a) || !this.f44866b.equals(cVar.f44866b) || this.f44867c != cVar.f44867c || this.f44868d != cVar.f44868d || !this.f44869e.equals(cVar.f44869e) || !this.f44870f.equals(cVar.f44870f) || !this.f44871g.equals(cVar.f44871g) || this.f44872h != cVar.f44872h) {
            return false;
        }
        b10.i iVar2 = this.f44873i;
        if (iVar2 == null) {
            if (iVar != null) {
                return false;
            }
        } else if (!iVar2.equals(iVar)) {
            return false;
        }
        return true;
    }

    @Override // y20.a
    public final j10.h g() {
        return this.f44869e;
    }

    @Override // y20.a
    public final b10.e getAttributes() {
        return this.f44871g;
    }

    @Override // y20.a
    public final String h() {
        return null;
    }

    public final int hashCode() {
        int iHashCode = (((this.f44865a.hashCode() ^ 1000003) * 1000003) ^ this.f44866b.hashCode()) * 1000003;
        long j11 = this.f44867c;
        int i11 = (iHashCode ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f44868d;
        int iHashCode2 = (((((((((i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003) ^ this.f44869e.hashCode()) * 1000003) ^ this.f44870f.hashCode()) * (-721379959)) ^ this.f44871g.hashCode()) * 1000003) ^ this.f44872h) * 1000003;
        b10.i iVar = this.f44873i;
        return (iHashCode2 ^ (iVar == null ? 0 : iVar.hashCode())) * 1000003;
    }

    @Override // y20.a
    public final long i() {
        return this.f44867c;
    }

    @Override // y20.a
    public final l30.a j() {
        return this.f44865a;
    }

    @Override // y20.a
    public final u20.a k() {
        return this.f44866b;
    }

    public final String toString() {
        return "SdkLogRecordData{resource=" + this.f44865a + ", instrumentationScopeInfo=" + this.f44866b + ", timestampEpochNanos=" + this.f44867c + ", observedTimestampEpochNanos=" + this.f44868d + ", spanContext=" + this.f44869e + ", severity=" + this.f44870f + ", severityText=null, attributes=" + this.f44871g + ", totalAttributeCount=" + this.f44872h + ", bodyValue=" + this.f44873i + ", eventName=null}";
    }
}
