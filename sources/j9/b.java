package j9;

import android.accounts.Account;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import java.util.HashMap;
import java.util.HashSet;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f24918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f24919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f24920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f24921d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f24922e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Account f24923f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f24924g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f24925h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f24926i;

    public b() {
        this.f24918a = new HashSet();
        this.f24925h = new HashMap();
    }

    public b(GoogleSignInOptions googleSignInOptions) {
        this.f24918a = new HashSet();
        this.f24925h = new HashMap();
        e0.g(googleSignInOptions);
        this.f24918a = new HashSet(googleSignInOptions.f4623c);
        this.f24919b = googleSignInOptions.f4626f;
        this.f24920c = googleSignInOptions.f4627g;
        this.f24921d = googleSignInOptions.f4625e;
        this.f24922e = googleSignInOptions.f4628h;
        this.f24923f = googleSignInOptions.f4624d;
        this.f24924g = googleSignInOptions.f4629i;
        this.f24925h = GoogleSignInOptions.h(googleSignInOptions.f4630j);
        this.f24926i = googleSignInOptions.k;
    }
}
