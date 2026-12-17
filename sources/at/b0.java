package at;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b0 implements Runnable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1473b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w0 f1474c;

    public /* synthetic */ b0(w0 w0Var, int i11) {
        this.f1473b = i11;
        this.f1474c = w0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i11;
        switch (this.f1473b) {
            case 0:
                w0 w0Var = this.f1474c;
                zu.b bVar = w0Var.f1617o;
                ArrayList arrayList = bVar.f48076d;
                com.google.common.util.concurrent.m0 m0Var = bVar.f48078f;
                if (m0Var != null) {
                    m0Var.cancel(true);
                    bVar.f48078f = null;
                }
                if (bVar.f48077e == null && arrayList.isEmpty()) {
                    i11 = 5;
                } else {
                    bVar.f48077e = null;
                    arrayList.clear();
                    i11 = 4;
                }
                w0Var.h(new m0(i11, 0));
                break;
            default:
                this.f1474c.i();
                break;
        }
    }
}
