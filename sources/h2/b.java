package h2;

import androidx.lifecycle.j0;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import j3.i0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b implements j0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i0 f21541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f21542c = false;

    public b(k9.d dVar, i0 i0Var) {
        this.f21541b = i0Var;
    }

    @Override // androidx.lifecycle.j0
    public final void a(Object obj) {
        this.f21542c = true;
        i0 i0Var = this.f21541b;
        i0Var.getClass();
        SignInHubActivity signInHubActivity = (SignInHubActivity) i0Var.f24618c;
        signInHubActivity.setResult(signInHubActivity.f4640j, signInHubActivity.k);
        signInHubActivity.finish();
    }

    public final String toString() {
        return this.f21541b.toString();
    }
}
