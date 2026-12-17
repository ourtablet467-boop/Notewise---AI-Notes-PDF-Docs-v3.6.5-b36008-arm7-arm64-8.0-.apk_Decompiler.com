package s1;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class n0 implements androidx.lifecycle.u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f38725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b1 f38726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.p f38727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w0 f38728e;

    public n0(w0 w0Var, String str, b1 b1Var, androidx.lifecycle.p pVar) {
        this.f38728e = w0Var;
        this.f38725b = str;
        this.f38726c = b1Var;
        this.f38727d = pVar;
    }

    @Override // androidx.lifecycle.u
    public final void i(androidx.lifecycle.w wVar, androidx.lifecycle.n nVar) {
        Bundle bundle;
        w0 w0Var = this.f38728e;
        Map map = w0Var.f38798m;
        androidx.lifecycle.n nVar2 = androidx.lifecycle.n.ON_START;
        String str = this.f38725b;
        if (nVar == nVar2 && (bundle = (Bundle) map.get(str)) != null) {
            this.f38726c.g(bundle, str);
            map.remove(str);
            w0.K(2);
        }
        if (nVar == androidx.lifecycle.n.ON_DESTROY) {
            this.f38727d.b(this);
            w0Var.f38799n.remove(str);
        }
    }
}
