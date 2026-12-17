package h00;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class u3 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f21441b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ v3 f21442c;

    public /* synthetic */ u3(v3 v3Var, int i11) {
        this.f21441b = i11;
        this.f21442c = v3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f21441b) {
            case 0:
                v3 v3Var = this.f21442c;
                if (!v3Var.f21458f) {
                    v3Var.f21459g = null;
                } else {
                    tc.a0 a0Var = v3Var.f21456d;
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    long jA = v3Var.f21457e - a0Var.a(timeUnit);
                    if (jA <= 0) {
                        v3Var.f21458f = false;
                        v3Var.f21459g = null;
                        v3Var.f21455c.run();
                    } else {
                        v3Var.f21459g = v3Var.f21453a.schedule(new u3(v3Var, 1), jA, timeUnit);
                    }
                }
                break;
            default:
                v3 v3Var2 = this.f21442c;
                v3Var2.f21454b.execute(new u3(v3Var2, 0));
                break;
        }
    }
}
