package i6;

import android.content.Context;
import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import com.yygg.note.app.R;
import h5.n0;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import la.o9;
import na.qc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static final void a(p5.c cVar, Throwable th2) throws Exception {
        if (cVar != 0) {
            if (th2 != null) {
                try {
                    a2.b.s(cVar);
                } catch (Throwable th3) {
                    qc.a(th2, th3);
                }
            } else {
                if (cVar instanceof AutoCloseable) {
                    cVar.close();
                    return;
                }
                if (!(cVar instanceof ExecutorService)) {
                    if (cVar instanceof TypedArray) {
                        ((TypedArray) cVar).recycle();
                        return;
                    } else if (cVar instanceof MediaMetadataRetriever) {
                        ((MediaMetadataRetriever) cVar).release();
                        return;
                    } else {
                        if (!(cVar instanceof MediaDrm)) {
                            throw new IllegalArgumentException();
                        }
                        ((MediaDrm) cVar).release();
                        return;
                    }
                }
                ExecutorService executorService = (ExecutorService) cVar;
                if (executorService == ForkJoinPool.commonPool()) {
                    return;
                }
                boolean zIsTerminated = executorService.isTerminated();
                if (!zIsTerminated) {
                    executorService.shutdown();
                    boolean z5 = false;
                    loop0: while (true) {
                        while (true) {
                            if (zIsTerminated) {
                                break loop0;
                            }
                            try {
                                zIsTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
                            } catch (InterruptedException unused) {
                                if (!z5) {
                                    executorService.shutdownNow();
                                    z5 = true;
                                }
                            }
                        }
                    }
                    if (z5) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
    }

    public static final u b(Context p10, h6.c p11) {
        h5.x xVarA;
        n6.g gVar;
        Intrinsics.checkNotNullParameter(p10, "context");
        Intrinsics.checkNotNullParameter(p11, "configuration");
        lo.h0 p12 = new lo.h0(p11.f22061c);
        Context context = p10.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(context, "getApplicationContext(...)");
        n0 executor = (n0) p12.f27938d;
        Intrinsics.checkNotNullExpressionValue(executor, "getSerialTaskExecutor(...)");
        h6.z clock = p11.f22062d;
        boolean z5 = p10.getResources().getBoolean(R.bool.workmanager_test_configuration);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(executor, "queryExecutor");
        Intrinsics.checkNotNullParameter(clock, "clock");
        if (z5) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(WorkDatabase.class, "klass");
            xVarA = new h5.x(context, WorkDatabase.class, null);
            xVarA.f21986i = true;
        } else {
            xVarA = o9.a(context, WorkDatabase.class, "androidx.work.workdb");
            xVarA.f21985h = new o(context);
        }
        Intrinsics.checkNotNullParameter(executor, "executor");
        xVarA.f21983f = executor;
        h5.w callback = new h5.w(clock);
        Intrinsics.checkNotNullParameter(callback, "callback");
        xVarA.f21981d.add(callback);
        xVarA.a(b.f23058h);
        xVarA.a(new d(context, 2, 3));
        xVarA.a(b.f23059i);
        xVarA.a(b.f23060j);
        xVarA.a(new d(context, 5, 6));
        xVarA.a(b.k);
        xVarA.a(b.f23061l);
        xVarA.a(b.f23062m);
        xVarA.a(new d(context));
        xVarA.a(new d(context, 10, 11));
        xVarA.a(b.f23054d);
        xVarA.a(b.f23055e);
        xVarA.a(b.f23056f);
        xVarA.a(b.f23057g);
        xVarA.a(new d(context, 21, 22));
        xVarA.f21992p = false;
        xVarA.f21993q = true;
        xVarA.f21994r = true;
        WorkDatabase p13 = (WorkDatabase) xVarA.b();
        Context context2 = p10.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getApplicationContext(...)");
        Context context3 = context2.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getApplicationContext(...)");
        Intrinsics.checkNotNullParameter(context3, "context");
        Intrinsics.checkNotNullParameter(p12, "taskExecutor");
        n6.a batteryChargingTracker = new n6.a(context3, p12, 0);
        Context context4 = context2.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getApplicationContext(...)");
        Intrinsics.checkNotNullParameter(context4, "context");
        Intrinsics.checkNotNullParameter(p12, "taskExecutor");
        n6.a batteryNotLowTracker = new n6.a(context4, p12, 1);
        if (Build.VERSION.SDK_INT < 28) {
            Context context5 = context2.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getApplicationContext(...)");
            int i11 = n6.f.f29907a;
            Intrinsics.checkNotNullParameter(context5, "context");
            Intrinsics.checkNotNullParameter(p12, "taskExecutor");
            gVar = new n6.g(context5, p12);
        } else {
            gVar = null;
        }
        Context context6 = context2.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getApplicationContext(...)");
        Intrinsics.checkNotNullParameter(context6, "context");
        Intrinsics.checkNotNullParameter(p12, "taskExecutor");
        n6.a storageNotLowTracker = new n6.a(context6, p12, 2);
        Intrinsics.checkNotNullParameter(context2, "context");
        Intrinsics.checkNotNullParameter(p12, "taskExecutor");
        Intrinsics.checkNotNullParameter(batteryChargingTracker, "batteryChargingTracker");
        Intrinsics.checkNotNullParameter(batteryNotLowTracker, "batteryNotLowTracker");
        Intrinsics.checkNotNullParameter(storageNotLowTracker, "storageNotLowTracker");
        lo.o p14 = new lo.o();
        p14.f27996b = context2;
        p14.f27998d = batteryChargingTracker;
        p14.f27999e = batteryNotLowTracker;
        p14.f28000f = gVar;
        p14.f27997c = storageNotLowTracker;
        c p15 = new c(p10.getApplicationContext(), p11, p12, p13);
        v schedulersCreator = v.f23142b;
        Intrinsics.checkNotNullParameter(p10, "context");
        Intrinsics.checkNotNullParameter(p11, "configuration");
        Intrinsics.checkNotNullParameter(p12, "workTaskExecutor");
        Intrinsics.checkNotNullParameter(p13, "workDatabase");
        Intrinsics.checkNotNullParameter(p14, "trackers");
        Intrinsics.checkNotNullParameter(p15, "processor");
        Intrinsics.checkNotNullParameter(schedulersCreator, "schedulersCreator");
        schedulersCreator.getClass();
        Intrinsics.checkNotNullParameter(p10, "p0");
        Intrinsics.checkNotNullParameter(p11, "p1");
        Intrinsics.checkNotNullParameter(p12, "p2");
        Intrinsics.checkNotNullParameter(p13, "p3");
        Intrinsics.checkNotNullParameter(p14, "p4");
        Intrinsics.checkNotNullParameter(p15, "p5");
        int i12 = g.f23088a;
        k6.c cVar = new k6.c(p10, p13, p11);
        q6.h.a(p10, SystemJobService.class, true);
        h6.z.a().getClass();
        Intrinsics.checkNotNullExpressionValue(cVar, "createBestAvailableBackgroundScheduler(...)");
        return new u(p10.getApplicationContext(), p11, p12, p13, p40.m.g(cVar, new j6.c(p10, p11, p14, p15, new ko.q(p15, p12), p12)), p15, p14);
    }
}
