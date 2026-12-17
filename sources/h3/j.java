package h3;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import androidx.media3.exoplayer.ExoPlaybackException;
import k2.e1;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class j implements Handler.Callback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f21626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f21627c;

    public j(k kVar, y2.l lVar) {
        this.f21627c = kVar;
        Handler handlerN = n2.d0.n(this);
        this.f21626b = handlerN;
        lVar.f(this, handlerN);
    }

    public final void a(long j11) {
        Surface surface;
        k kVar = this.f21627c;
        gf.h hVar = kVar.f21631i1;
        if (this == kVar.T1) {
            if (kVar.f45899m0 == null) {
                return;
            }
            if (j11 == LongCompanionObject.MAX_VALUE) {
                kVar.T0 = true;
                return;
            }
            try {
                kVar.D0(j11);
                e1 e1Var = kVar.O1;
                if (!e1Var.equals(e1.f25491d) && !e1Var.equals(kVar.P1)) {
                    kVar.P1 = e1Var;
                    hVar.p(e1Var);
                }
                kVar.V0.f37273e++;
                y yVar = kVar.f21634l1;
                boolean z5 = yVar.f21707e != 3;
                yVar.f21707e = 3;
                yVar.f21713l.getClass();
                yVar.f21709g = n2.d0.K(SystemClock.elapsedRealtime());
                if (z5 && (surface = kVar.f21647y1) != null) {
                    Handler handler = (Handler) hVar.f20505c;
                    if (handler != null) {
                        handler.post(new g0(hVar, surface, SystemClock.elapsedRealtime(), 0));
                    }
                    kVar.B1 = true;
                }
                kVar.i0(j11);
            } catch (ExoPlaybackException e10) {
                kVar.U0 = e10;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        if (message.what != 0) {
            return false;
        }
        int i11 = message.arg1;
        int i12 = message.arg2;
        String str = n2.d0.f29648a;
        a(((((long) i11) & 4294967295L) << 32) | (4294967295L & ((long) i12)));
        return true;
    }
}
