package n50;

import com.huawei.hms.network.embedded.c4;
import java.lang.reflect.InvocationTargetException;
import kotlinx.coroutines.TimeoutCancellationException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b2 extends s50.s implements Runnable {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f29783f;

    public b2(long j11, v40.c cVar) {
        super(cVar, cVar.getContext());
        this.f29783f = j11;
    }

    @Override // n50.q1
    public final String K() {
        return super.K() + "(timeMillis=" + this.f29783f + c4.f11940l;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        e0.l(this.f29772d);
        l(new TimeoutCancellationException("Timed out waiting for " + this.f29783f + " ms", this));
    }
}
