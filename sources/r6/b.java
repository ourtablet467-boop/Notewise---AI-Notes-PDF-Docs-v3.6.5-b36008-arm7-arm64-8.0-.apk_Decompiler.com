package r6;

import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.internal.p000firebaseauthapi.d4;
import com.google.common.util.concurrent.p0;
import java.util.concurrent.Executor;
import lo.h0;
import va.e1;
import va.g2;
import va.h1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f37772b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f37773c;

    public /* synthetic */ b(Object obj, int i11) {
        this.f37772b = i11;
        this.f37773c = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f37772b) {
            case 0:
                ((Handler) ((h0) this.f37773c).f27939e).post(runnable);
                break;
            case 1:
                ((Executor) this.f37773c).execute(new p0(2, runnable));
                break;
            case 2:
                e1 e1Var = ((h1) ((g2) this.f37773c).f21090c).f42619h;
                h1.m(e1Var);
                e1Var.O(runnable);
                break;
            default:
                ((d4) this.f37773c).post(runnable);
                break;
        }
    }

    public b(Looper looper) {
        this.f37772b = 3;
        this.f37773c = new d4(looper, 4);
    }
}
