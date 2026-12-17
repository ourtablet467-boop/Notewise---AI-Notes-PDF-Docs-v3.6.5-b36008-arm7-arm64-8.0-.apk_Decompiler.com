package v1;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import o40.w;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class i extends Lambda implements Function0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f41994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f41995d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f41996b;

    static {
        int i11 = 0;
        f41994c = new i(i11, 0);
        f41995d = new i(i11, 1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i11, int i12) {
        super(i11);
        this.f41996b = i12;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f41996b) {
            case 0:
                return w1.d.f43746a;
            default:
                return w.f31517a;
        }
    }
}
