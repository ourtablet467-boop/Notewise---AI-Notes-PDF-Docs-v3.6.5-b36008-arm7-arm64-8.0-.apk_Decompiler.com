package bt;

import android.graphics.Canvas;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Canvas f3507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f3508c;

    public /* synthetic */ c(Canvas canvas, float f10, int i11) {
        this.f3506a = i11;
        this.f3507b = canvas;
        this.f3508c = f10;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        wt.b bVar = (wt.b) obj;
        switch (this.f3506a) {
            case 0:
                bVar.c(this.f3507b, this.f3508c, 1, 3);
                break;
            case 1:
                bVar.c(this.f3507b, this.f3508c, 1, 3);
                break;
            case 2:
                bVar.c(this.f3507b, this.f3508c, 3, 2);
                break;
            default:
                bVar.c(this.f3507b, this.f3508c, 3, 2);
                break;
        }
    }
}
