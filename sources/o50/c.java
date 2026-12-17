package o50;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.d1;
import com.google.android.gms.internal.mlkit_vision_digital_ink.qa;
import g1.y0;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import n50.a0;
import n50.b2;
import n50.f1;
import n50.j0;
import n50.n;
import n50.n0;
import n50.p0;
import n50.u1;
import n50.z;
import s50.o;
import t40.i;
import w50.e;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends z implements j0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Handler f31530d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f31531e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final c f31532f;

    public c(Handler handler, boolean z5) {
        this.f31530d = handler;
        this.f31531e = z5;
        this.f31532f = z5 ? this : new c(handler, true);
    }

    @Override // n50.j0
    public final void b(long j11, n nVar) {
        qa qaVar = new qa(25, nVar, this);
        if (j11 > 4611686018427387903L) {
            j11 = 4611686018427387903L;
        }
        if (this.f31530d.postDelayed(qaVar, j11)) {
            nVar.v(new d1(18, this, qaVar));
        } else {
            w(nVar.f29857f, qaVar);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return cVar.f31530d == this.f31530d && cVar.f31531e == this.f31531e;
    }

    public final int hashCode() {
        return System.identityHashCode(this.f31530d) ^ (this.f31531e ? 1231 : 1237);
    }

    @Override // n50.j0
    public final p0 i(long j11, b2 b2Var, i iVar) {
        if (j11 > 4611686018427387903L) {
            j11 = 4611686018427387903L;
        }
        if (this.f31530d.postDelayed(b2Var, j11)) {
            return new y0(1, this, b2Var);
        }
        w(iVar, b2Var);
        return u1.f29880b;
    }

    @Override // n50.z
    public final void j(i iVar, Runnable runnable) {
        if (this.f31530d.post(runnable)) {
            return;
        }
        w(iVar, runnable);
    }

    @Override // n50.z
    public final boolean s(i iVar) {
        return (this.f31531e && Intrinsics.areEqual(Looper.myLooper(), this.f31530d.getLooper())) ? false : true;
    }

    @Override // n50.z
    public final String toString() {
        c cVar;
        String str;
        e eVar = n0.f29858a;
        c cVar2 = o.f38978a;
        if (this == cVar2) {
            str = "Dispatchers.Main";
        } else {
            try {
                cVar = cVar2.f31532f;
            } catch (UnsupportedOperationException unused) {
                cVar = null;
            }
            str = this == cVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f31530d.toString();
        return this.f31531e ? xt.c.c(string, ".immediate") : string;
    }

    public final void w(i iVar, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        f1 f1Var = (f1) iVar.get(a0.f29774c);
        if (f1Var != null) {
            f1Var.cancel(cancellationException);
        }
        e eVar = n0.f29858a;
        w50.d.f43975d.j(iVar, runnable);
    }
}
