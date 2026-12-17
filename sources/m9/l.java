package m9;

import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.cloudmessaging.zzt;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TaskCompletionSource f28661b = new TaskCompletionSource();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f28662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Bundle f28663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f28664e;

    public l(int i11, int i12, Bundle bundle, int i13) {
        this.f28664e = i13;
        this.f28660a = i11;
        this.f28662c = i12;
        this.f28663d = bundle;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final boolean a() {
        switch (this.f28664e) {
            case 0:
                return true;
            default:
                return false;
        }
    }

    public final void b(zzt zztVar) {
        if (Log.isLoggable("MessengerIpcClient", 3)) {
            toString();
            zztVar.toString();
        }
        this.f28661b.setException(zztVar);
    }

    public final String toString() {
        return "Request { what=" + this.f28662c + " id=" + this.f28660a + " oneWay=" + a() + "}";
    }
}
