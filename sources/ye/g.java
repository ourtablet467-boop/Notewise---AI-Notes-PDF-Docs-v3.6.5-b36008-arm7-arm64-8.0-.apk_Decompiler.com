package ye;

import kotlin.jvm.internal.AdaptedFunctionReference;
import o40.w;
import tg.i0;
import tg.l2;
import tg.x;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g extends AdaptedFunctionReference implements d50.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f46309b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i11, Object obj, Class cls, String str, String str2, int i12, int i13) {
        super(i11, obj, cls, str, str2, i12);
        this.f46309b = i13;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // d50.b
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f46309b) {
            case 0:
                ((x) this.receiver).l((String) obj, (l2) obj2);
                break;
            default:
                ((i0) this.receiver).l((String) obj, (l2) obj2);
                break;
        }
        return w.f31517a;
    }
}
