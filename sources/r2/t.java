package r2;

import android.media.MediaFormat;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class t implements h3.x, i3.a, z0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h3.x f37496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public i3.a f37497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h3.x f37498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public i3.a f37499e;

    @Override // h3.x
    public final void a(long j11, long j12, k2.t tVar, MediaFormat mediaFormat) {
        long j13;
        long j14;
        k2.t tVar2;
        MediaFormat mediaFormat2;
        h3.x xVar = this.f37498d;
        if (xVar != null) {
            xVar.a(j11, j12, tVar, mediaFormat);
            mediaFormat2 = mediaFormat;
            tVar2 = tVar;
            j14 = j12;
            j13 = j11;
        } else {
            j13 = j11;
            j14 = j12;
            tVar2 = tVar;
            mediaFormat2 = mediaFormat;
        }
        h3.x xVar2 = this.f37496b;
        if (xVar2 != null) {
            xVar2.a(j13, j14, tVar2, mediaFormat2);
        }
    }

    @Override // i3.a
    public final void b(long j11, float[] fArr) {
        i3.a aVar = this.f37499e;
        if (aVar != null) {
            aVar.b(j11, fArr);
        }
        i3.a aVar2 = this.f37497c;
        if (aVar2 != null) {
            aVar2.b(j11, fArr);
        }
    }

    @Override // i3.a
    public final void c() {
        i3.a aVar = this.f37499e;
        if (aVar != null) {
            aVar.c();
        }
        i3.a aVar2 = this.f37497c;
        if (aVar2 != null) {
            aVar2.c();
        }
    }

    @Override // r2.z0
    public final void e(int i11, Object obj) {
        if (i11 == 7) {
            this.f37496b = (h3.x) obj;
            return;
        }
        if (i11 == 8) {
            this.f37497c = (i3.a) obj;
            return;
        }
        if (i11 != 10000) {
            return;
        }
        i3.k kVar = (i3.k) obj;
        if (kVar == null) {
            this.f37498d = null;
            this.f37499e = null;
        } else {
            this.f37498d = kVar.getVideoFrameMetadataListener();
            this.f37499e = kVar.getCameraMotionListener();
        }
    }
}
