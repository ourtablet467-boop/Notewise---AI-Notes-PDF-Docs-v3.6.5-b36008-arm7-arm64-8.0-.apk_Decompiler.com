package i60;

import java.util.function.BiConsumer;
import uc.c1;
import uc.c2;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements BiConsumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23156a;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f23156a) {
            case 0:
                ((c1) obj).d(obj2);
                break;
            default:
                ((c2) obj).a(obj2);
                break;
        }
    }
}
