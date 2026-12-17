package i2;

import com.google.firebase.storage.x;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import t6.y;
import t6.z;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends FutureTask {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f22900b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f22901c;

    public /* synthetic */ b(Callable callable) {
        super(callable);
    }

    /* JADX WARN: Unreachable blocks removed: 4, instructions: 4 */
    @Override // java.util.concurrent.FutureTask
    public final void done() {
        switch (this.f22900b) {
            case 0:
                a aVar = (a) this.f22901c;
                AtomicBoolean atomicBoolean = aVar.f22898e;
                try {
                    Object obj = get();
                    if (!atomicBoolean.get()) {
                        aVar.b(obj);
                        return;
                    }
                } catch (InterruptedException unused) {
                } catch (CancellationException unused2) {
                    if (!atomicBoolean.get()) {
                        aVar.b(null);
                        return;
                    }
                } catch (ExecutionException e10) {
                    throw new RuntimeException("An error occurred while executing doInBackground()", e10.getCause());
                } catch (Throwable th2) {
                    throw new RuntimeException("An error occurred while executing doInBackground()", th2);
                }
                return;
            default:
                try {
                    if (!isCancelled()) {
                        try {
                            ((z) this.f22901c).d((y) get());
                        } catch (InterruptedException | ExecutionException e11) {
                            ((z) this.f22901c).d(new y(e11));
                        }
                        break;
                    }
                    this.f22901c = null;
                    return;
                } catch (Throwable th3) {
                    this.f22901c = null;
                    throw th3;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(a aVar, x xVar) {
        super(xVar);
        this.f22901c = aVar;
    }
}
