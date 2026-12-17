package r50;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c[] f37715b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f37716c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f37717d;

    public final c d() {
        c cVarE;
        synchronized (this) {
            try {
                c[] cVarArrF = this.f37715b;
                if (cVarArrF == null) {
                    cVarArrF = f();
                    this.f37715b = cVarArrF;
                } else if (this.f37716c >= cVarArrF.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(cVarArrF, cVarArrF.length * 2);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                    this.f37715b = (c[]) objArrCopyOf;
                    cVarArrF = (c[]) objArrCopyOf;
                }
                int i11 = this.f37717d;
                do {
                    cVarE = cVarArrF[i11];
                    if (cVarE == null) {
                        cVarE = e();
                        cVarArrF[i11] = cVarE;
                    }
                    i11++;
                    if (i11 >= cVarArrF.length) {
                        i11 = 0;
                    }
                    Intrinsics.checkNotNull(cVarE, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!cVarE.a(this));
                this.f37717d = i11;
                this.f37716c++;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cVarE;
    }

    public abstract c e();

    public abstract c[] f();

    public final void g(c cVar) {
        int i11;
        t40.c[] cVarArrB;
        synchronized (this) {
            try {
                int i12 = this.f37716c - 1;
                this.f37716c = i12;
                if (i12 == 0) {
                    this.f37717d = 0;
                }
                Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                cVarArrB = cVar.b(this);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        for (t40.c cVar2 : cVarArrB) {
            if (cVar2 != null) {
                cVar2.resumeWith(o40.w.f31517a);
            }
        }
    }
}
