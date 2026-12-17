package fp;

import android.graphics.Bitmap;
import com.google.common.util.concurrent.a0;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f19338b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.bumptech.glide.load.data.c f19339c;

    public /* synthetic */ a(com.bumptech.glide.load.data.c cVar, int i11) {
        this.f19338b = i11;
        this.f19339c = cVar;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.common.util.concurrent.a0
    public final void onSuccess(Object obj) {
        switch (this.f19338b) {
            case 0:
                this.f19339c.f((Bitmap) obj);
                break;
            default:
                this.f19339c.f((Bitmap) obj);
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // com.google.common.util.concurrent.a0
    public final void y(Throwable th2) {
        switch (this.f19338b) {
            case 0:
                this.f19339c.c(th2 instanceof Exception ? (Exception) th2 : new Exception(th2));
                break;
            default:
                this.f19339c.c(th2 instanceof Exception ? (Exception) th2 : new Exception(th2));
                break;
        }
    }
}
