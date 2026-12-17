package ap;

import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.GlideException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements e8.f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f1377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ImageView f1378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f1379d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f1380e;

    public /* synthetic */ g(ImageView imageView, ImageView imageView2, View view, int i11) {
        this.f1377b = i11;
        this.f1378c = imageView;
        this.f1379d = imageView2;
        this.f1380e = view;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.f
    public final boolean a(GlideException glideException) {
        switch (this.f1377b) {
            case 0:
                this.f1379d.setVisibility(8);
                this.f1378c.setVisibility(0);
                break;
            default:
                this.f1379d.setVisibility(8);
                this.f1378c.setVisibility(0);
                break;
        }
        return false;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // e8.f
    public final boolean f(Object obj, f8.f fVar) {
        switch (this.f1377b) {
            case 0:
                Bitmap bitmap = (Bitmap) obj;
                if (bitmap.getHeight() <= 0 || bitmap.getWidth() <= 0) {
                    this.f1379d.setVisibility(8);
                    this.f1378c.setVisibility(0);
                    return true;
                }
                View view = this.f1380e;
                e0.d dVar = (e0.d) view.getLayoutParams();
                dVar.G = bitmap.getWidth() + ":" + bitmap.getHeight();
                view.setLayoutParams(dVar);
                return false;
            default:
                Bitmap bitmap2 = (Bitmap) obj;
                if (bitmap2.getHeight() <= 0 || bitmap2.getWidth() <= 0) {
                    this.f1379d.setVisibility(8);
                    this.f1378c.setVisibility(0);
                    return true;
                }
                View view2 = this.f1380e;
                e0.d dVar2 = (e0.d) view2.getLayoutParams();
                dVar2.G = bitmap2.getWidth() + ":" + bitmap2.getHeight();
                view2.setLayoutParams(dVar2);
                return false;
        }
    }
}
