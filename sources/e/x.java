package e;

import java.util.ArrayList;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f17364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f17365b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f17366c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f17367d;

    public x(Executor executor, f reportFullyDrawn) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(reportFullyDrawn, "reportFullyDrawn");
        this.f17364a = executor;
        this.f17365b = new Object();
        this.f17367d = new ArrayList();
    }
}
