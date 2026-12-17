package u40;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import na.sc;
import t40.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends v40.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f40986b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d50.b f40987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t40.c f40988d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(t40.c cVar, i iVar, d50.b bVar, t40.c cVar2) {
        super(cVar, iVar);
        this.f40987c = bVar;
        this.f40988d = cVar2;
        Intrinsics.checkNotNull(cVar, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
    }

    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        int i11 = this.f40986b;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f40986b = 2;
            sc.b(obj);
            return obj;
        }
        this.f40986b = 1;
        sc.b(obj);
        d50.b bVar = this.f40987c;
        Intrinsics.checkNotNull(bVar, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
        return ((d50.b) TypeIntrinsics.beforeCheckcastToFunctionOfArity(bVar, 2)).invoke(this.f40988d, this);
    }
}
