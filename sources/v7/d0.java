package v7;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d0 implements m7.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f42319a;

    @Override // m7.k
    public final o7.y a(Object obj, int i11, int i12, m7.i iVar) {
        switch (this.f42319a) {
            case 0:
                return new c0((Bitmap) obj);
            case 1:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new x7.e(drawable, 0);
                }
                return null;
            default:
                return new c0((File) obj);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // m7.k
    public final /* bridge */ /* synthetic */ boolean b(Object obj, m7.i iVar) {
        switch (this.f42319a) {
            case 0:
                break;
            case 1:
                break;
            default:
                break;
        }
        return true;
    }
}
