package l60;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f27153a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f27154b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f27155c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ReentrantLock f27156d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Condition f27157e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final b0 f27158f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final e f27159g;

    public c0() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.f27156d = reentrantLock;
        Condition conditionNewCondition = reentrantLock.newCondition();
        Intrinsics.checkNotNullExpressionValue(conditionNewCondition, "newCondition(...)");
        this.f27157e = conditionNewCondition;
        this.f27158f = new b0(this);
        this.f27159g = new e(this);
    }
}
