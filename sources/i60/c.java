package i60;

import java.util.function.Function;
import uc.c1;
import uc.c2;
import va.k3;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class c implements Function {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ c f23158c = new c(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f23159b;

    public /* synthetic */ c(int i11) {
        this.f23159b = i11;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f23159b) {
            case 0:
                return ((c1) obj).g();
            case 1:
                return ((c2) obj).f();
            default:
                return Long.valueOf(((k3) obj).f42677c);
        }
    }
}
