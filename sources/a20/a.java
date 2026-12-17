package a20;

import com.revenuecat.purchases.common.networking.Xf.jYGed;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f53a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f54b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f55c;

    public a(long j11, long j12, long j13) {
        this.f53a = j11;
        this.f54b = j12;
        this.f55c = j13;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f53a == aVar.f53a && this.f54b == aVar.f54b && this.f55c == aVar.f55c;
    }

    public final int hashCode() {
        long j11 = this.f53a;
        long j12 = this.f54b;
        int i11 = (((((int) (j11 ^ (j11 >>> 32))) ^ 1000003) * 1000003) ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        long j13 = this.f55c;
        return ((((i11 ^ ((int) ((j13 >>> 32) ^ j13))) * 1000003) ^ 1048576) * 1000003) ^ 10485760;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FileStorageConfiguration{maxFileAgeForWriteMillis=");
        sb2.append(this.f53a);
        sb2.append(jYGed.paSZskwCDLAuhA);
        sb2.append(this.f54b);
        sb2.append(", maxFileAgeForReadMillis=");
        return a2.b.j(sb2, this.f55c, ", maxFileSize=1048576, maxFolderSize=10485760}");
    }
}
