package k9;

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public h2.a f26170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f26171b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f26172c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f26173d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f26174e = false;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Executor f26175f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile i2.a f26176g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile i2.a f26177h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Semaphore f26178i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Set f26179j;

    public d(SignInHubActivity signInHubActivity, Set set) {
        signInHubActivity.getApplicationContext();
        this.f26178i = new Semaphore(0);
        this.f26179j = set;
    }

    public final void a() {
        if (this.f26176g != null) {
            boolean z5 = this.f26171b;
            if (!z5) {
                if (z5) {
                    c();
                } else {
                    this.f26174e = true;
                }
            }
            if (this.f26177h != null) {
                this.f26176g.getClass();
                this.f26176g = null;
                return;
            }
            this.f26176g.getClass();
            i2.a aVar = this.f26176g;
            aVar.f22897d.set(true);
            if (aVar.f22895b.cancel(false)) {
                this.f26177h = this.f26176g;
            }
            this.f26176g = null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public final void b() {
        if (this.f26177h == null && this.f26176g != null) {
            this.f26176g.getClass();
            if (this.f26175f == null) {
                this.f26175f = AsyncTask.THREAD_POOL_EXECUTOR;
            }
            i2.a aVar = this.f26176g;
            Executor executor = this.f26175f;
            if (aVar.f22896c != 1) {
                int iE = z.d.e(aVar.f22896c);
                if (iE == 1) {
                    throw new IllegalStateException("Cannot execute task: the task is already running.");
                }
                if (iE == 2) {
                    throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
                }
                throw new IllegalStateException("We should never reach this state");
            }
            aVar.f22896c = 2;
            executor.execute(aVar.f22895b);
        }
    }

    public final void c() {
        a();
        this.f26176g = new i2.a(this);
        b();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        Class<?> cls = getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append(" id=0}");
        return sb2.toString();
    }
}
