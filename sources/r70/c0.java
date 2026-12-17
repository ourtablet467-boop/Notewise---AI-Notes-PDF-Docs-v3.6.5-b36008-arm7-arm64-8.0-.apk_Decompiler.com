package r70;

import java.lang.reflect.Array;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c0 extends c1 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f37827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f37828e;

    public /* synthetic */ c0(c1 c1Var, int i11) {
        this.f37827d = i11;
        this.f37828e = c1Var;
    }

    @Override // r70.c1
    public final void a(p0 p0Var, Object obj) {
        switch (this.f37827d) {
            case 0:
                Iterable iterable = (Iterable) obj;
                if (iterable != null) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        this.f37828e.a(p0Var, it.next());
                    }
                    break;
                }
                break;
            default:
                if (obj != null) {
                    int length = Array.getLength(obj);
                    for (int i11 = 0; i11 < length; i11++) {
                        this.f37828e.a(p0Var, Array.get(obj, i11));
                    }
                    break;
                }
                break;
        }
    }
}
