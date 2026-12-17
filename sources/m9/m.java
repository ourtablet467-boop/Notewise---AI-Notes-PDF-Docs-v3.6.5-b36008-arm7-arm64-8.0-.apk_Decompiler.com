package m9;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import android.util.SparseIntArray;
import com.google.android.gms.internal.measurement.be;
import com.google.android.gms.internal.measurement.ec;
import com.google.android.gms.internal.measurement.m0;
import com.google.android.gms.internal.measurement.zg;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.c0;
import com.google.common.util.concurrent.t;
import com.revenuecat.purchases.subscriberattributes.SubscriberAttributeKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.function.Consumer;
import java.util.function.Supplier;
import kotlin.jvm.internal.Intrinsics;
import na.ac;
import na.ag;
import na.bc;
import p40.a0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m implements com.google.common.util.concurrent.m {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static m f28665g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static HandlerThread f28666h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Handler f28667i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f28668b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f28669c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f28670d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f28671e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f28672f;

    public /* synthetic */ m(be beVar, m0 m0Var, int i11, ArrayList arrayList) {
        this.f28668b = 1;
        this.f28670d = beVar;
        this.f28671e = m0Var;
        this.f28669c = i11;
        this.f28672f = arrayList;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static synchronized m b(Context context) {
        try {
            if (f28665g == null) {
                f28665g = new m(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new x9.a("MessengerIpcClient"))));
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f28665g;
    }

    public Object a() {
        int i11 = this.f28669c;
        ArrayList arrayList = (ArrayList) this.f28670d;
        if (i11 < arrayList.size()) {
            int i12 = this.f28669c;
            this.f28669c = i12 + 1;
            return arrayList.get(i12);
        }
        Object obj = ((Supplier) this.f28671e).get();
        arrayList.add(obj);
        this.f28669c++;
        return obj;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public synchronized Task c(l lVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Queueing ".concat(lVar.toString());
            }
            if (!((k) this.f28672f).d(lVar)) {
                k kVar = new k(this);
                this.f28672f = kVar;
                kVar.d(lVar);
            }
        } finally {
        }
        return lVar.f28661b.getTask();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.common.util.concurrent.m
    public /* synthetic */ ListenableFuture call() {
        be beVar = (be) this.f28670d;
        m0 m0Var = (m0) this.f28671e;
        int i11 = this.f28669c;
        ArrayList arrayList = (ArrayList) this.f28672f;
        ListenableFuture listenableFutureH = c0.h(m0Var);
        for (int i12 = 0; i12 < i11; i12++) {
            if (((Boolean) c0.d((Future) arrayList.get(i12))).booleanValue()) {
                if (((List) beVar.f5957b).get(i12) != null) {
                    throw new ClassCastException();
                }
                listenableFutureH = c0.k(listenableFutureH, zg.b(new ec(1)), t.f9482b);
            }
        }
        return listenableFutureH;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public String toString() {
        switch (this.f28668b) {
            case 4:
                StringBuilder sb2 = new StringBuilder("{");
                for (int i11 = 0; i11 < this.f28669c; i11++) {
                    if (i11 != 0) {
                        sb2.append(", ");
                    }
                    sb2.append(((int[]) this.f28671e)[i11]);
                }
                sb2.append('}');
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public m(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.f28668b = 0;
        this.f28672f = new k(this);
        this.f28669c = 1;
        this.f28671e = scheduledExecutorService;
        this.f28670d = context.getApplicationContext();
    }

    public m(z6.a aVar, z6.a aVar2, z6.a aVar3, int i11) {
        this.f28668b = 6;
        this.f28670d = aVar;
        this.f28671e = aVar2;
        this.f28672f = aVar3;
        this.f28669c = i11;
    }

    public m(u4.j entry, int i11) {
        this.f28668b = 5;
        Intrinsics.checkNotNullParameter(entry, "entry");
        this.f28670d = entry.f40881g;
        this.f28669c = i11;
        x4.c cVar = entry.f40883i;
        this.f28671e = cVar.a();
        a0.a();
        Bundle outBundle = ag.a((o40.h[]) Arrays.copyOf(new o40.h[0], 0));
        Intrinsics.checkNotNullParameter(outBundle, "source");
        this.f28672f = outBundle;
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        cVar.f44964h.c(outBundle);
    }

    public m(int i11) {
        this.f28668b = 4;
        this.f28672f = new int[i11];
        this.f28671e = new int[i11];
        this.f28670d = new rh.d[i11];
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public m(Bundle source) {
        this.f28668b = 5;
        Intrinsics.checkNotNullParameter(source, "state");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter("nav-entry-state:id", SubscriberAttributeKt.JSON_NAME_KEY);
        String string = source.getString("nav-entry-state:id");
        if (string == null) {
            bc.a("nav-entry-state:id");
            throw null;
        }
        this.f28670d = string;
        Intrinsics.checkNotNullParameter(source, "source");
        this.f28669c = ac.b(source, "nav-entry-state:destination-id");
        Intrinsics.checkNotNullParameter(source, "source");
        this.f28671e = ac.c(source, "nav-entry-state:args");
        Intrinsics.checkNotNullParameter(source, "source");
        this.f28672f = ac.c(source, "nav-entry-state:saved-state");
    }

    public m(Supplier supplier, Consumer consumer) {
        this.f28668b = 3;
        this.f28670d = new ArrayList();
        this.f28671e = supplier;
        this.f28672f = consumer;
    }

    public m() {
        this.f28668b = 2;
        this.f28670d = new SparseIntArray[9];
        this.f28671e = new ArrayList();
        this.f28672f = new i0.i(this);
        this.f28669c = 1;
    }
}
