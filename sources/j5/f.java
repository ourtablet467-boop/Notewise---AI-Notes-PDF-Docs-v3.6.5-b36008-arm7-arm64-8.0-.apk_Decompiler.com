package j5;

import kotlin.jvm.internal.Ref;
import na.sc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends v40.i implements d50.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f24742b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d50.b f24743c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f24744d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(d50.b bVar, Ref.ObjectRef objectRef, t40.c cVar) {
        super(2, cVar);
        this.f24743c = bVar;
        this.f24744d = objectRef;
    }

    @Override // v40.a
    public final t40.c create(Object obj, t40.c cVar) {
        return new f(this.f24743c, this.f24744d, cVar);
    }

    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) {
        return ((f) create((n50.c0) obj, (t40.c) obj2)).invokeSuspend(o40.w.f31517a);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        u40.a aVar = u40.a.f40975b;
        int i11 = this.f24742b;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sc.b(obj);
            return obj;
        }
        sc.b(obj);
        Object obj2 = this.f24744d.element;
        this.f24742b = 1;
        Object objInvoke = this.f24743c.invoke(obj2, this);
        return objInvoke == aVar ? aVar : objInvoke;
    }
}
