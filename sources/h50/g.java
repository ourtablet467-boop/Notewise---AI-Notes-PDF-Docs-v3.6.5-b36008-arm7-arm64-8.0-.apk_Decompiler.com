package h50;

import java.util.NoSuchElementException;
import p40.y;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class g extends y {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f22042b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f22043c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f22044d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f22045e;

    public g(long j11, long j12, long j13) {
        this.f22042b = j13;
        this.f22043c = j12;
        boolean z5 = false;
        if (j13 <= 0 ? j11 >= j12 : j11 <= j12) {
            z5 = true;
        }
        this.f22044d = z5;
        this.f22045e = z5 ? j11 : j12;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f22044d;
    }

    @Override // p40.y
    public final long nextLong() {
        long j11 = this.f22045e;
        if (j11 != this.f22043c) {
            this.f22045e = this.f22042b + j11;
            return j11;
        }
        if (!this.f22044d) {
            throw new NoSuchElementException();
        }
        this.f22044d = false;
        return j11;
    }
}
