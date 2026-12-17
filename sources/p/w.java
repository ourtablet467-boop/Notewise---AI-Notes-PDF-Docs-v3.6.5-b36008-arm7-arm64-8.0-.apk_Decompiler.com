package p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class w extends ImageView {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g5.b f33990b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b3.i1 f33991c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33992d;

    public w(Context context) {
        this(context, null, 0);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        g5.b bVar = this.f33990b;
        if (bVar != null) {
            bVar.m();
        }
        b3.i1 i1Var = this.f33991c;
        if (i1Var != null) {
            i1Var.c();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        g5.b bVar = this.f33990b;
        if (bVar != null) {
            return bVar.v();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        g5.b bVar = this.f33990b;
        if (bVar != null) {
            return bVar.w();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        j00.b bVar;
        ColorStateList colorStateList = null;
        b3.i1 i1Var = this.f33991c;
        if (i1Var != null && (bVar = (j00.b) i1Var.f2198e) != null) {
            colorStateList = (ColorStateList) bVar.f24402c;
        }
        return colorStateList;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        j00.b bVar;
        PorterDuff.Mode mode = null;
        b3.i1 i1Var = this.f33991c;
        if (i1Var != null && (bVar = (j00.b) i1Var.f2198e) != null) {
            mode = (PorterDuff.Mode) bVar.f24403d;
        }
        return mode;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f33991c.f2197d).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        g5.b bVar = this.f33990b;
        if (bVar != null) {
            bVar.A();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        g5.b bVar = this.f33990b;
        if (bVar != null) {
            bVar.B(i11);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        b3.i1 i1Var = this.f33991c;
        if (i1Var != null) {
            i1Var.c();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        b3.i1 i1Var = this.f33991c;
        if (i1Var != null && drawable != null && !this.f33992d) {
            i1Var.f2196c = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (i1Var != null) {
            i1Var.c();
            if (!this.f33992d) {
                ImageView imageView = (ImageView) i1Var.f2197d;
                if (imageView.getDrawable() != null) {
                    imageView.getDrawable().setLevel(i1Var.f2196c);
                }
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i11) {
        super.setImageLevel(i11);
        this.f33992d = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i11) {
        b3.i1 i1Var = this.f33991c;
        if (i1Var != null) {
            i1Var.m(i11);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        b3.i1 i1Var = this.f33991c;
        if (i1Var != null) {
            i1Var.c();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        g5.b bVar = this.f33990b;
        if (bVar != null) {
            bVar.J(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        g5.b bVar = this.f33990b;
        if (bVar != null) {
            bVar.K(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        b3.i1 i1Var = this.f33991c;
        if (i1Var != null) {
            if (((j00.b) i1Var.f2198e) == null) {
                i1Var.f2198e = new j00.b();
            }
            j00.b bVar = (j00.b) i1Var.f2198e;
            bVar.f24402c = colorStateList;
            bVar.f24401b = true;
            i1Var.c();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        b3.i1 i1Var = this.f33991c;
        if (i1Var != null) {
            if (((j00.b) i1Var.f2198e) == null) {
                i1Var.f2198e = new j00.b();
            }
            j00.b bVar = (j00.b) i1Var.f2198e;
            bVar.f24403d = mode;
            bVar.f24400a = true;
            i1Var.c();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        p2.a(context);
        this.f33992d = false;
        o2.a(getContext(), this);
        g5.b bVar = new g5.b(this);
        this.f33990b = bVar;
        bVar.y(attributeSet, i11);
        b3.i1 i1Var = new b3.i1(this);
        this.f33991c = i1Var;
        i1Var.k(attributeSet, i11);
    }
}
