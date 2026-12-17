package vo;

import android.graphics.Bitmap;
import android.net.Uri;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Callable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f43486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ i f43487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Uri f43488d;

    public /* synthetic */ e(i iVar, Uri uri, int i11) {
        this.f43486b = i11;
        this.f43487c = iVar;
        this.f43488d = uri;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f43486b) {
            case 0:
                i iVar = this.f43487c;
                Uri uri = this.f43488d;
                if (iVar.B(uri) == null) {
                    return Boolean.FALSE;
                }
                if (!rz.a.f38443c.contains(iVar.w(uri))) {
                    return Boolean.FALSE;
                }
                long jY = iVar.y(uri);
                return Boolean.valueOf(jY > 0 && jY <= 10000000);
            case 1:
                return this.f43487c.x(this.f43488d);
            default:
                i iVar2 = this.f43487c;
                Uri uri2 = this.f43488d;
                String strW = iVar2.w(uri2);
                if (strW == null || !strW.startsWith("video/")) {
                    return Boolean.FALSE;
                }
                if (iVar2.L(uri2) <= 0) {
                    return Boolean.FALSE;
                }
                Bitmap bitmapM = iVar2.M(uri2);
                if (bitmapM == null || bitmapM.getWidth() <= 0 || bitmapM.getHeight() <= 0) {
                    return Boolean.FALSE;
                }
                return Boolean.valueOf(iVar2.y(uri2) > 0 && iVar2.y(uri2) <= 1000000000);
        }
    }
}
