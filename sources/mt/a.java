package mt;

import h6.i;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29378a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i f29379b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f29380c;

    public /* synthetic */ a(i iVar, String str, int i11) {
        this.f29378a = i11;
        this.f29379b = iVar;
        this.f29380c = str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f29378a) {
            case 0:
                this.f29379b.d(this.f29380c, (String) obj);
                break;
            case 1:
                this.f29379b.d(this.f29380c, (String) obj);
                break;
            case 2:
                this.f29379b.d(this.f29380c, (String) obj);
                break;
            default:
                this.f29379b.d(this.f29380c, (String) obj);
                break;
        }
    }
}
