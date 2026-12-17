package g60;

import com.tonyodev.fetch2.database.xo.vkdmqDzoxZk;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import la.p9;
import tg.l2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i extends FunctionReferenceImpl implements d50.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f20312b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i() {
        super(2, we.r.f44234a, we.r.class, "compare", "compare(Lcom/google/firestore/v1/Value;Lcom/google/firestore/v1/Value;)I", 0);
        this.f20312b = 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i11, Object obj, Class cls, String str, String str2, int i12, int i13) {
        super(i11, obj, cls, str, str2, i12);
        this.f20312b = i13;
    }

    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f20312b) {
            case 0:
                c60.f fVar = (c60.f) obj;
                int iIntValue = ((Number) obj2).intValue();
                Intrinsics.checkNotNullParameter(fVar, vkdmqDzoxZk.gDMWCGhLK);
                j jVar = (j) this.receiver;
                jVar.getClass();
                boolean z5 = !fVar.j(iIntValue) && fVar.i(iIntValue).c();
                jVar.f20314b = z5;
                return Boolean.valueOf(z5);
            case 1:
                return p9.a((h5.a0) this.receiver, (d50.a) obj, (t40.c) obj2);
            case 2:
                return p9.a((h5.a0) this.receiver, (d50.a) obj, (t40.c) obj2);
            default:
                return Integer.valueOf(we.r.c((l2) obj, (l2) obj2));
        }
    }
}
