package ja;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.n;
import p9.e0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class l extends BasePendingResult {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final com.google.android.gms.common.api.d f24949m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final com.google.android.gms.common.api.e f24950n;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public l(GoogleApiClient googleApiClient, int i11) {
        this(sa.b.f39162a, googleApiClient);
        switch (i11) {
            case 1:
                this(h9.a.f22149a, googleApiClient);
                break;
            default:
                break;
        }
    }

    @Override // com.google.android.gms.common.api.internal.BasePendingResult
    public /* bridge */ /* synthetic */ n c(Status status) {
        return status;
    }

    public abstract void i(com.google.android.gms.common.api.c cVar);

    public final void j(Status status) {
        e0.a("Failed result must not be success", !status.g());
        f(c(status));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(com.google.android.gms.common.api.e eVar, GoogleApiClient googleApiClient) {
        super(googleApiClient);
        e0.h(googleApiClient, "GoogleApiClient must not be null");
        e0.h(eVar, "Api must not be null");
        this.f24949m = eVar.f4659b;
        this.f24950n = eVar;
    }
}
