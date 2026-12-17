package la;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class c6 {
    public static com.google.common.util.concurrent.j0 a(ExecutorService executorService) {
        if (executorService instanceof com.google.common.util.concurrent.j0) {
            return (com.google.common.util.concurrent.j0) executorService;
        }
        return executorService instanceof ScheduledExecutorService ? new com.google.common.util.concurrent.o0((ScheduledExecutorService) executorService) : new com.google.common.util.concurrent.l0(executorService);
    }

    public static Executor b(Executor executor, com.google.common.util.concurrent.x xVar) {
        executor.getClass();
        return executor == com.google.common.util.concurrent.t.f9482b ? executor : new cf.u(executor, xVar, 2);
    }
}
