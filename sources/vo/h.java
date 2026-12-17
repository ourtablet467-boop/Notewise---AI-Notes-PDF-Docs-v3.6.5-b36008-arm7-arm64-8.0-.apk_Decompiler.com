package vo;

import android.net.Uri;
import java.util.concurrent.Callable;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class h implements Function {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f43496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f43497c;

    public /* synthetic */ h(i iVar, int i11) {
        this.f43496b = i11;
        this.f43497c = iVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        switch (this.f43496b) {
            case 0:
                return this.f43497c.x((Uri) obj);
            case 1:
                return Long.valueOf(this.f43497c.y((Uri) obj));
            case 2:
                i iVar = this.f43497c;
                return iVar.f43499a.i((Callable) new e(iVar, (Uri) obj, 0));
            default:
                i iVar2 = this.f43497c;
                return iVar2.f43499a.i((Callable) new e(iVar2, (Uri) obj, 2));
        }
    }
}
