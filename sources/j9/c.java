package j9;

import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.n;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Status f24927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final GoogleSignInAccount f24928c;

    public c(GoogleSignInAccount googleSignInAccount, Status status) {
        this.f24928c = googleSignInAccount;
        this.f24927b = status;
    }

    @Override // com.google.android.gms.common.api.n
    public final Status f() {
        return this.f24927b;
    }
}
