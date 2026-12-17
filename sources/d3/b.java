package d3;

import androidx.media3.decoder.DecoderException;
import androidx.media3.extractor.text.SubtitleDecoderException;
import g4.h;
import g4.k;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends q2.f implements g4.e {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final k f16387n;

    public b(k kVar) {
        super(new h[2], new g4.c[2]);
        int i11 = this.f36120g;
        q2.d[] dVarArr = this.f36118e;
        tc.b.q(i11 == dVarArr.length);
        for (q2.d dVar : dVarArr) {
            dVar.u(1024);
        }
        this.f16387n = kVar;
    }

    @Override // g4.e
    public final void b(long j11) {
    }

    @Override // q2.f
    public final q2.d f() {
        return new h(1);
    }

    @Override // q2.f
    public final q2.e g() {
        return new g4.c(this);
    }

    @Override // q2.f
    public final DecoderException h(Throwable th2) {
        return new SubtitleDecoderException("Unexpected decode error", th2);
    }

    @Override // q2.f
    public final DecoderException i(q2.d dVar, q2.e eVar, boolean z5) {
        h hVar = (h) dVar;
        g4.c cVar = (g4.c) eVar;
        try {
            ByteBuffer byteBuffer = hVar.f36107f;
            byteBuffer.getClass();
            byte[] bArrArray = byteBuffer.array();
            int iLimit = byteBuffer.limit();
            k kVar = this.f16387n;
            if (z5) {
                kVar.reset();
            }
            g4.d dVarA = kVar.a(bArrArray, 0, iLimit);
            long j11 = hVar.f36109h;
            long j12 = hVar.k;
            cVar.f36112d = j11;
            cVar.f19882f = dVarA;
            if (j12 != LongCompanionObject.MAX_VALUE) {
                j11 = j12;
            }
            cVar.f19883g = j11;
            cVar.f36113e = false;
            return null;
        } catch (SubtitleDecoderException e10) {
            return e10;
        }
    }
}
