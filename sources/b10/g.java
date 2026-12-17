package b10;

import java.util.function.IntFunction;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class g implements IntFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2080a;

    @Override // java.util.function.IntFunction
    public final Object apply(int i11) {
        switch (this.f2080a) {
            case 0:
                return new f[i11];
            case 1:
                return new String[i11];
            case 2:
                return new String[i11];
            case 3:
                return new String[i11];
            case 4:
                return "•";
            case 5:
                return new String[i11];
            case 6:
                return new Integer[i11];
            default:
                return new String[i11];
        }
    }
}
