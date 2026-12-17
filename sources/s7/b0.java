package s7;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b0 implements r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b0 f39004b = new b0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39005a;

    public /* synthetic */ b0(int i11) {
        this.f39005a = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // s7.r
    public final boolean a(Object obj) {
        switch (this.f39005a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // s7.r
    public final q b(Object obj, int i11, int i12, m7.i iVar) {
        switch (this.f39005a) {
            case 0:
                return new q(new h8.d(obj), new fp.b(obj, 2));
            case 1:
                File file = (File) obj;
                return new q(new h8.d(file), new fp.b(file, 1));
            default:
                return null;
        }
    }
}
