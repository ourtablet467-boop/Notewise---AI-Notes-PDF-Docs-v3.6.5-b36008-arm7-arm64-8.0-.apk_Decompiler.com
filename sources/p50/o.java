package p50;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.IntCompanionObject;
import na.le;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Function0 f34332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f34333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f34334d;

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        this.f34333c = obj;
        this.f34334d |= IntCompanionObject.MIN_VALUE;
        return le.a(null, null, this);
    }
}
