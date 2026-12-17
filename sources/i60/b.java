package i60;

import java.util.function.BinaryOperator;
import uc.c1;
import uc.c2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b implements BinaryOperator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23157a;

    @Override // java.util.function.BiFunction
    public final Object apply(Object obj, Object obj2) {
        switch (this.f23157a) {
            case 0:
                c1 c1Var = (c1) obj;
                c1Var.f(((c1) obj2).g());
                return c1Var;
            default:
                return ((c2) obj).e(((c2) obj2).f());
        }
    }
}
