package f8;

import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import com.yygg.note.app.R;
import e8.h;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a implements f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImageView f19102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f19103c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Animatable f19104d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f19105e;

    public a(ImageView imageView, int i11) {
        this.f19105e = i11;
        i8.f.c(imageView, "Argument must not be null");
        this.f19102b = imageView;
        this.f19103c = new g(imageView);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a(Object obj) {
        switch (this.f19105e) {
            case 0:
                this.f19102b.setImageBitmap((Bitmap) obj);
                break;
            default:
                this.f19102b.setImageDrawable((Drawable) obj);
                break;
        }
    }

    @Override // f8.f
    public final void b(h hVar) {
        this.f19103c.f19117b.remove(hVar);
    }

    @Override // f8.f
    public final void c(e8.c cVar) {
        this.f19102b.setTag(R.id.glide_custom_view_target_tag, cVar);
    }

    @Override // f8.f
    public final void e(h hVar) {
        g gVar = this.f19103c;
        ArrayList arrayList = gVar.f19117b;
        View view = gVar.f19116a;
        int paddingRight = view.getPaddingRight() + view.getPaddingLeft();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i11 = 0;
        int iA = gVar.a(view.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingRight);
        int paddingBottom = view.getPaddingBottom() + view.getPaddingTop();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (layoutParams2 != null) {
            i11 = layoutParams2.height;
        }
        int iA2 = gVar.a(view.getHeight(), i11, paddingBottom);
        if (iA > 0 || iA == Integer.MIN_VALUE) {
            if (iA2 > 0 || iA2 == Integer.MIN_VALUE) {
                hVar.l(iA, iA2);
                return;
            }
        }
        if (!arrayList.contains(hVar)) {
            arrayList.add(hVar);
        }
        if (gVar.f19118c == null) {
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            c cVar = new c(gVar);
            gVar.f19118c = cVar;
            viewTreeObserver.addOnPreDrawListener(cVar);
        }
    }

    @Override // f8.f
    public final void g(Drawable drawable) {
        a(null);
        this.f19104d = null;
        this.f19102b.setImageDrawable(drawable);
    }

    @Override // f8.f
    public final void h(Object obj, g8.c cVar) {
        if (cVar != null && cVar.a(obj, this)) {
            if (!(obj instanceof Animatable)) {
                this.f19104d = null;
                return;
            }
            Animatable animatable = (Animatable) obj;
            this.f19104d = animatable;
            animatable.start();
            return;
        }
        a(obj);
        if (!(obj instanceof Animatable)) {
            this.f19104d = null;
            return;
        }
        Animatable animatable2 = (Animatable) obj;
        this.f19104d = animatable2;
        animatable2.start();
    }

    @Override // f8.f
    public final void i(Drawable drawable) {
        a(null);
        this.f19104d = null;
        this.f19102b.setImageDrawable(drawable);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // f8.f
    public final e8.c j() {
        Object tag = this.f19102b.getTag(R.id.glide_custom_view_target_tag);
        if (tag == null) {
            return null;
        }
        if (tag instanceof e8.c) {
            return (e8.c) tag;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // f8.f
    public final void k(Drawable drawable) {
        g gVar = this.f19103c;
        ViewTreeObserver viewTreeObserver = gVar.f19116a.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(gVar.f19118c);
        }
        gVar.f19118c = null;
        gVar.f19117b.clear();
        Animatable animatable = this.f19104d;
        if (animatable != null) {
            animatable.stop();
        }
        a(null);
        this.f19104d = null;
        this.f19102b.setImageDrawable(drawable);
    }

    @Override // b8.i
    public final void onDestroy() {
    }

    @Override // b8.i
    public final void onStart() {
        Animatable animatable = this.f19104d;
        if (animatable != null) {
            animatable.start();
        }
    }

    @Override // b8.i
    public final void onStop() {
        Animatable animatable = this.f19104d;
        if (animatable != null) {
            animatable.stop();
        }
    }

    public final String toString() {
        return "Target for: " + this.f19102b;
    }
}
