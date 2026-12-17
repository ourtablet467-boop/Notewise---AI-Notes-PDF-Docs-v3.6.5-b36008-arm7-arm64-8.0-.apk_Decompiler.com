package e;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.z0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Function0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f17331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ q f17332c;

    public /* synthetic */ f(q qVar, int i11) {
        this.f17331b = i11;
        this.f17332c = qVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f17331b) {
            case 0:
                this.f17332c.reportFullyDrawn();
                return o40.w.f31517a;
            case 1:
                return q.i(this.f17332c);
            case 2:
                q qVar = this.f17332c;
                return new z0(qVar.getApplication(), qVar, qVar.getIntent() != null ? qVar.getIntent().getExtras() : null);
            default:
                q qVar2 = this.f17332c;
                g0 g0Var = new g0(new e(qVar2, 1));
                if (Build.VERSION.SDK_INT >= 33) {
                    if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                        qVar2.getLifecycle().a(new g(0, g0Var, qVar2));
                    } else {
                        new Handler(Looper.getMainLooper()).post(new ae.r(28, qVar2, g0Var));
                    }
                }
                return g0Var;
        }
    }
}
