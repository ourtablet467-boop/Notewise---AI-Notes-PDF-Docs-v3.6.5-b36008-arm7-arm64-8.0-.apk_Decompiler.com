package rc;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends f0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f38007h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f0 f38008i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ c f38009j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(c cVar, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, f0 f0Var) {
        super(taskCompletionSource);
        this.f38007h = taskCompletionSource2;
        this.f38008i = f0Var;
        this.f38009j = cVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // rc.f0
    public final void b() {
        c cVar = this.f38009j;
        synchronized (cVar.f37989f) {
            try {
                TaskCompletionSource taskCompletionSource = this.f38007h;
                cVar.f37988e.add(taskCompletionSource);
                taskCompletionSource.getTask().addOnCompleteListener(new pc.g(cVar, taskCompletionSource, 1));
                if (cVar.f37994l.getAndIncrement() > 0) {
                    cVar.f37985b.c("Already connected to the service.", new Object[0]);
                }
                c.b(cVar, this.f38008i);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
