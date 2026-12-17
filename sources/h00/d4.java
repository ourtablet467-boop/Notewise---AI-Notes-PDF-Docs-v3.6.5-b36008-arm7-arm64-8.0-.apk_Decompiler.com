package h00;

import com.google.android.gms.internal.mlkit_vision_digital_ink.ia;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class d4 extends f00.h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j4 f20997b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f20998c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f20999d;

    public d4(e2 e2Var, j4 j4Var) {
        this.f20999d = e2Var;
        this.f20997b = j4Var;
    }

    @Override // f00.h
    public final void l(long j11) {
        if (this.f20999d.f21022o.f21079f != null) {
            return;
        }
        synchronized (this.f20999d.f21017i) {
            try {
                if (this.f20999d.f21022o.f21079f == null) {
                    j4 j4Var = this.f20997b;
                    if (!j4Var.f21143b) {
                        long j12 = this.f20998c + j11;
                        this.f20998c = j12;
                        e2 e2Var = this.f20999d;
                        long j13 = e2Var.f21027t;
                        if (j12 <= j13) {
                            return;
                        }
                        if (j12 > e2Var.k) {
                            j4Var.f21144c = true;
                        } else {
                            long jAddAndGet = ((AtomicLong) e2Var.f21018j.f26186c).addAndGet(j12 - j13);
                            e2 e2Var2 = this.f20999d;
                            e2Var2.f21027t = this.f20998c;
                            if (jAddAndGet > e2Var2.f21019l) {
                                this.f20997b.f21144c = true;
                            }
                        }
                        j4 j4Var2 = this.f20997b;
                        ia iaVarO = j4Var2.f21144c ? this.f20999d.o(j4Var2) : null;
                        if (iaVarO != null) {
                            iaVarO.run();
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
