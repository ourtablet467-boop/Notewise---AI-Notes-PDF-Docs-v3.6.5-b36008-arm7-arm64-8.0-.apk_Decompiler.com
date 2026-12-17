package wo;

import android.net.Uri;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.functions.FirebaseFunctionsException;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class x implements com.google.common.util.concurrent.n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f44445a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Uri f44446b;

    public /* synthetic */ x(Uri uri, int i11) {
        this.f44445a = i11;
        this.f44446b = uri;
    }

    @Override // com.google.common.util.concurrent.n
    public final ListenableFuture apply(Object obj) {
        Throwable th2 = (Throwable) obj;
        switch (this.f44445a) {
            case 0:
                return com.google.common.util.concurrent.c0.g(new b0(((th2 instanceof FirebaseFunctionsException) && ((FirebaseFunctionsException) th2).f9578b == df.i.f16925n) ? xo.z.f45316e : xo.z.CONVERSION_ERROR_REASON_UNKNOWN, this.f44446b, th2));
            default:
                return th2 instanceof CancellationException ? com.google.common.util.concurrent.c0.f() : com.google.common.util.concurrent.c0.g(new b0(xo.z.CONVERSION_ERROR_REASON_UNKNOWN, this.f44446b, th2));
        }
    }
}
