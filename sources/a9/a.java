package a9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f203f = new a(10485760, 200, 10000, 604800000, 81920);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f205b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f207d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f208e;

    public a(long j11, int i11, int i12, long j12, int i13) {
        this.f204a = j11;
        this.f205b = i11;
        this.f206c = i12;
        this.f207d = j12;
        this.f208e = i13;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f204a == aVar.f204a && this.f205b == aVar.f205b && this.f206c == aVar.f206c && this.f207d == aVar.f207d && this.f208e == aVar.f208e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j11 = this.f204a;
        int i11 = (((((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ this.f205b) * 1000003) ^ this.f206c) * 1000003;
        long j12 = this.f207d;
        return ((i11 ^ ((int) ((j12 >>> 32) ^ j12))) * 1000003) ^ this.f208e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("EventStoreConfig{maxStorageSizeInBytes=");
        sb2.append(this.f204a);
        sb2.append(", loadBatchSize=");
        sb2.append(this.f205b);
        sb2.append(", criticalSectionEnterTimeoutMs=");
        sb2.append(this.f206c);
        sb2.append(", eventCleanUpAge=");
        sb2.append(this.f207d);
        sb2.append(", maxBlobByteSizePerRow=");
        return a2.b.g(this.f208e, "}", sb2);
    }
}
