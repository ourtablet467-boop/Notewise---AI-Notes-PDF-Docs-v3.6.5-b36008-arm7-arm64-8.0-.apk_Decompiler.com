package k1;

import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import na.sc;
import o40.w;
import p40.a0;
import v40.i;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends i implements d50.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f25434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f25435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f25436e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public b(d50.b bVar, t40.c cVar, int i11) {
        super(2, cVar);
        this.f25433b = i11;
        switch (i11) {
            case 1:
                this.f25436e = (i) bVar;
                super(2, cVar);
                break;
            default:
                this.f25436e = (i) bVar;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [d50.b, v40.i] */
    /* JADX WARN: Type inference failed for: r1v1, types: [d50.b, v40.i] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // v40.a
    public final t40.c create(Object obj, t40.c cVar) {
        switch (this.f25433b) {
            case 0:
                b bVar = new b(this.f25436e, cVar, 0);
                bVar.f25435d = obj;
                return bVar;
            default:
                b bVar2 = new b(this.f25436e, cVar, 1);
                bVar2.f25435d = obj;
                return bVar2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) {
        a aVar = (a) obj;
        t40.c cVar = (t40.c) obj2;
        switch (this.f25433b) {
            case 0:
                break;
        }
        return ((b) create(aVar, cVar)).invokeSuspend(w.f31517a);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [d50.b, v40.i] */
    /* JADX WARN: Type inference failed for: r9v14, types: [d50.b, v40.i] */
    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    @Override // v40.a
    public final Object invokeSuspend(Object obj) {
        switch (this.f25433b) {
            case 0:
                u40.a aVar = u40.a.f40975b;
                int i11 = this.f25434c;
                if (i11 == 0) {
                    sc.b(obj);
                    a aVar2 = (a) this.f25435d;
                    this.f25434c = 1;
                    obj = this.f25436e.invoke(aVar2, this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    sc.b(obj);
                }
                a aVar3 = (a) obj;
                Intrinsics.checkNotNull(aVar3, "null cannot be cast to non-null type androidx.datastore.preferences.core.MutablePreferences");
                ((AtomicBoolean) aVar3.f25432b.f24323c).set(true);
                return aVar3;
            default:
                u40.a aVar4 = u40.a.f40975b;
                int i12 = this.f25434c;
                if (i12 != 0) {
                    if (i12 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    a aVar5 = (a) this.f25435d;
                    sc.b(obj);
                    return aVar5;
                }
                sc.b(obj);
                a aVar6 = new a(a0.o(((a) this.f25435d).a()), false);
                this.f25435d = aVar6;
                this.f25434c = 1;
                return this.f25436e.invoke(aVar6, this) == aVar4 ? aVar4 : aVar6;
        }
    }
}
