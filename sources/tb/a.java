package tb;

import android.graphics.Outline;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.google.android.material.imageview.ShapeableImageView;
import dc.j;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a extends ViewOutlineProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rect f40187a = new Rect();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShapeableImageView f40188b;

    public a(ShapeableImageView shapeableImageView) {
        this.f40188b = shapeableImageView;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        ShapeableImageView shapeableImageView = this.f40188b;
        if (shapeableImageView.f9025m == null) {
            return;
        }
        if (shapeableImageView.f9024l == null) {
            shapeableImageView.f9024l = new j(shapeableImageView.f9025m);
        }
        RectF rectF = shapeableImageView.f9019f;
        Rect rect = this.f40187a;
        rectF.round(rect);
        shapeableImageView.f9024l.setBounds(rect);
        shapeableImageView.f9024l.getOutline(outline);
    }
}
