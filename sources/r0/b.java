package r0;

import android.os.OutcomeReceiver;
import com.huawei.hms.network.embedded.c4;
import java.util.concurrent.atomic.AtomicBoolean;
import n50.n;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends AtomicBoolean implements OutcomeReceiver {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f37216b;

    public b(n nVar) {
        super(false);
        this.f37216b = nVar;
    }

    public final void onError(Throwable th2) {
        if (compareAndSet(false, true)) {
            this.f37216b.resumeWith(sc.a(th2));
        }
    }

    public final void onResult(Object obj) {
        if (compareAndSet(false, true)) {
            this.f37216b.resumeWith(obj);
        }
    }

    @Override // java.util.concurrent.atomic.AtomicBoolean
    public final String toString() {
        return "ContinuationOutcomeReceiver(outcomeReceived = " + get() + c4.f11940l;
    }
}
