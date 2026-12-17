package bp;

import android.graphics.Bitmap;
import com.google.common.util.concurrent.a0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3340b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.bumptech.glide.load.data.c f3341c;

    public /* synthetic */ a(com.bumptech.glide.load.data.c cVar, int i11) {
        this.f3340b = i11;
        this.f3341c = cVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.common.util.concurrent.a0
    public final void onSuccess(Object obj) {
        switch (this.f3340b) {
            case 0:
                this.f3341c.f((Bitmap) obj);
                break;
            case 1:
                this.f3341c.f((Bitmap) obj);
                break;
            default:
                this.f3341c.f((Bitmap) obj);
                break;
        }
    }

    @Override // com.google.common.util.concurrent.a0
    public final void y(Throwable th2) {
        switch (this.f3340b) {
            case 0:
                this.f3341c.c(th2 instanceof Exception ? (Exception) th2 : new Exception(th2));
                break;
            case 1:
                this.f3341c.c(th2 instanceof Exception ? (Exception) th2 : new Exception(th2));
                break;
            default:
                this.f3341c.c(th2 instanceof Exception ? (Exception) th2 : new Exception(th2));
                break;
        }
    }
}
