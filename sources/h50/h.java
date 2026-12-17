package h50;

import java.util.Iterator;
import kotlin.jvm.internal.markers.KMappedMarker;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements Iterable, KMappedMarker {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f22046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f22047c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f22048d;

    public h(long j11, long j12) {
        this.f22046b = j11;
        if (j11 < j12) {
            long j13 = j12 % 1;
            long j14 = j11 % 1;
            long j15 = ((j13 < 0 ? j13 + 1 : j13) - (j14 < 0 ? j14 + 1 : j14)) % 1;
            j12 -= j15 < 0 ? j15 + 1 : j15;
        }
        this.f22047c = j12;
        this.f22048d = 1L;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof h)) {
            return false;
        }
        if (isEmpty() && ((h) obj).isEmpty()) {
            return true;
        }
        h hVar = (h) obj;
        return this.f22046b == hVar.f22046b && this.f22047c == hVar.f22047c;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j11 = this.f22046b;
        long j12 = ((long) 31) * (j11 ^ (j11 >>> 32));
        long j13 = this.f22047c;
        return (int) (j12 + (j13 ^ (j13 >>> 32)));
    }

    public final boolean isEmpty() {
        return this.f22046b > this.f22047c;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new g(this.f22046b, this.f22047c, this.f22048d);
    }

    public final String toString() {
        return this.f22046b + ".." + this.f22047c;
    }
}
