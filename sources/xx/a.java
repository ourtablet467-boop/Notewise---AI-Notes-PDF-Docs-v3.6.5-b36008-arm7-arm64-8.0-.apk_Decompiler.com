package xx;

import java.util.function.Consumer;
import ww.b;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f45725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f45726b;

    public /* synthetic */ a(int i11, StringBuilder sb2) {
        this.f45725a = i11;
        this.f45726b = sb2;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        b bVar = (b) obj;
        switch (this.f45725a) {
            case 0:
                this.f45726b.append(bVar.f44726a);
                break;
            default:
                this.f45726b.append(bVar.f44726a);
                break;
        }
    }
}
