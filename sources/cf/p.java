package cf;

import android.os.AsyncTask;
import com.google.android.gms.tasks.TaskExecutors;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Executor f4242a = TaskExecutors.MAIN_THREAD;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d5.e f4243b = new d5.e(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f4244c;

    static {
        Executor executor = AsyncTask.THREAD_POOL_EXECUTOR;
        f4244c = new u();
    }
}
