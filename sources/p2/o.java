package p2;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f34156b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f34157c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Uri f34158d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map f34159e;

    public o(f fVar) {
        fVar.getClass();
        this.f34156b = fVar;
        this.f34158d = Uri.EMPTY;
        this.f34159e = Collections.EMPTY_MAP;
    }

    @Override // p2.f
    public final void close() {
        this.f34156b.close();
    }

    @Override // p2.f
    public final void d(p pVar) {
        pVar.getClass();
        this.f34156b.d(pVar);
    }

    @Override // p2.f
    public final Uri getUri() {
        return this.f34156b.getUri();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // p2.f
    public final long m(h hVar) {
        f fVar = this.f34156b;
        this.f34158d = hVar.f34116a;
        this.f34159e = Collections.EMPTY_MAP;
        try {
            long jM = fVar.m(hVar);
            Uri uri = fVar.getUri();
            if (uri != null) {
                this.f34158d = uri;
            }
            return jM;
        } finally {
            Uri uri2 = fVar.getUri();
            if (uri2 != null) {
                this.f34158d = uri2;
            }
            this.f34159e = fVar.q();
        }
    }

    @Override // p2.f
    public final Map q() {
        return this.f34156b.q();
    }

    @Override // k2.k
    public final int read(byte[] bArr, int i11, int i12) {
        int i13 = this.f34156b.read(bArr, i11, i12);
        if (i13 != -1) {
            this.f34157c += (long) i13;
        }
        return i13;
    }
}
