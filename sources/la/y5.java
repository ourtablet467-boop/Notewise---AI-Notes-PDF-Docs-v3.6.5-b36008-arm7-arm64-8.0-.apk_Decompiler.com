package la;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class y5 {
    public static void a(Status status, Object obj, TaskCompletionSource taskCompletionSource) {
        if (status.g()) {
            taskCompletionSource.setResult(obj);
        } else {
            taskCompletionSource.setException(p9.e0.l(status));
        }
    }

    public static void b(Status status, Object obj, TaskCompletionSource taskCompletionSource) {
        if (status.g()) {
            taskCompletionSource.trySetResult(obj);
        } else {
            taskCompletionSource.trySetException(p9.e0.l(status));
        }
    }
}
