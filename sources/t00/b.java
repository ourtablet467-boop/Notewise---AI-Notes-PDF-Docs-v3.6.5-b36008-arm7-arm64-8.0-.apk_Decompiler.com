package t00;

import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes5.dex */
public final class b extends u00.f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f39483d;

    public /* synthetic */ b(int i11) {
        this.f39483d = i11;
    }

    @Override // u00.f
    public final Rect d(u00.b bVar) {
        Rect rect;
        switch (this.f39483d) {
            case 0:
                Rect bounds = bVar.f40625e.getBounds();
                int i11 = bVar.f40627g;
                int iWidth = bounds.width();
                if (iWidth < i11) {
                    rect = new Rect(0, 0, i11, bounds.height());
                } else {
                    if (iWidth <= i11) {
                        return bounds;
                    }
                    rect = new Rect(0, 0, i11, (int) ((i11 / (iWidth / bounds.height())) + 0.5f));
                }
                return rect;
            case 1:
                Rect bounds2 = bVar.f40625e.getBounds();
                int i12 = bVar.f40627g;
                int iWidth2 = bounds2.width();
                if (iWidth2 <= i12) {
                    return bounds2;
                }
                return new Rect(0, 0, i12, (int) ((i12 / (iWidth2 / bounds2.height())) + 0.5f));
            default:
                Rect bounds3 = bVar.f40625e.getBounds();
                int i13 = bVar.f40627g;
                int iWidth3 = bounds3.width();
                if (iWidth3 <= i13) {
                    return bounds3;
                }
                return new Rect(0, 0, i13, (int) ((bounds3.height() / (iWidth3 / i13)) + 0.5f));
        }
    }
}
