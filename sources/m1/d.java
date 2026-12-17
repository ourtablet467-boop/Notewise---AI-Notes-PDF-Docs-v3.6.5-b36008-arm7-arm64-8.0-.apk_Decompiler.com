package m1;

import android.view.View;
import na.za;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d extends za {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f28230a;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // na.za
    public final float a(Object obj) {
        switch (this.f28230a) {
            case 0:
                return ((View) obj).getAlpha();
            case 1:
                return ((View) obj).getScaleX();
            case 2:
                return ((View) obj).getScaleY();
            case 3:
                return ((View) obj).getRotation();
            case 4:
                return ((View) obj).getRotationX();
            default:
                return ((View) obj).getRotationY();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // na.za
    public final void b(Object obj, float f10) {
        switch (this.f28230a) {
            case 0:
                ((View) obj).setAlpha(f10);
                break;
            case 1:
                ((View) obj).setScaleX(f10);
                break;
            case 2:
                ((View) obj).setScaleY(f10);
                break;
            case 3:
                ((View) obj).setRotation(f10);
                break;
            case 4:
                ((View) obj).setRotationX(f10);
                break;
            default:
                ((View) obj).setRotationY(f10);
                break;
        }
    }
}
