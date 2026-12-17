package n50;

import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c2 extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ref.ObjectRef f29788b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f29789c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f29790d;

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f29789c = obj;
        this.f29790d |= IntCompanionObject.MIN_VALUE;
        return d2.c(0L, null, this);
    }
}
