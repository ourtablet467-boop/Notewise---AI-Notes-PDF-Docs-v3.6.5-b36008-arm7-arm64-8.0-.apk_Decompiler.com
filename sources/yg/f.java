package yg;

import android.os.HandlerThread;
import android.os.Looper;
import com.google.android.gms.internal.p000firebaseauthapi.d4;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.Callable;
import r70.x;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f46359b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static f f46360c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d4 f46361a;

    public f(Looper looper) {
        d4 d4Var = new d4(looper);
        Looper.getMainLooper();
        this.f46361a = d4Var;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static f a() {
        f fVar;
        synchronized (f46359b) {
            try {
                if (f46360c == null) {
                    HandlerThread handlerThread = new HandlerThread("MLHandler", 9);
                    handlerThread.start();
                    f46360c = new f(handlerThread.getLooper());
                }
                fVar = f46360c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fVar;
    }

    public static Task b(Callable callable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        m.f46384b.execute(new x(27, callable, taskCompletionSource));
        return taskCompletionSource.getTask();
    }
}
