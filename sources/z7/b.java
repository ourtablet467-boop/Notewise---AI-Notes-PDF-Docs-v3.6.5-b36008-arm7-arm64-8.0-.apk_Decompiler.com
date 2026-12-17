package z7;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable implements e, Animatable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final sb.b f47766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f47767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f47768d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f47769e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f47771g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f47773i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Paint f47774j;
    public Rect k;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f47770f = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f47772h = -1;

    public b(sb.b bVar) {
        this.f47766b = bVar;
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final void a() {
        i8.f.a("You cannot start a recycled Drawable. Ensure thatyou clear any references to the Drawable when clearing the corresponding request.", !this.f47769e);
        f fVar = (f) this.f47766b.f39174b;
        if (fVar.f47780a.f25894l.f25872c == 1) {
            invalidateSelf();
            return;
        }
        if (this.f47767c) {
            return;
        }
        this.f47767c = true;
        ArrayList arrayList = fVar.f47782c;
        if (fVar.f47789j) {
            throw new IllegalStateException("Cannot subscribe to a cleared frame loader");
        }
        if (arrayList.contains(this)) {
            throw new IllegalStateException("Cannot subscribe twice in a row");
        }
        boolean zIsEmpty = arrayList.isEmpty();
        arrayList.add(this);
        if (zIsEmpty && !fVar.f47785f) {
            fVar.f47785f = true;
            fVar.f47789j = false;
            fVar.a();
        }
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.f47769e) {
            return;
        }
        if (this.f47773i) {
            int intrinsicWidth = getIntrinsicWidth();
            int intrinsicHeight = getIntrinsicHeight();
            Rect bounds = getBounds();
            if (this.k == null) {
                this.k = new Rect();
            }
            Gravity.apply(119, intrinsicWidth, intrinsicHeight, bounds, this.k);
            this.f47773i = false;
        }
        f fVar = (f) this.f47766b.f39174b;
        d dVar = fVar.f47788i;
        Bitmap bitmap = dVar != null ? dVar.f47779h : fVar.f47790l;
        if (this.k == null) {
            this.k = new Rect();
        }
        Rect rect = this.k;
        if (this.f47774j == null) {
            this.f47774j = new Paint(2);
        }
        canvas.drawBitmap(bitmap, (Rect) null, rect, this.f47774j);
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f47766b;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((f) this.f47766b.f39174b).f47794p;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return ((f) this.f47766b.f39174b).f47793o;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return this.f47767c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.f47773i = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        if (this.f47774j == null) {
            this.f47774j = new Paint(2);
        }
        this.f47774j.setAlpha(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.f47774j == null) {
            this.f47774j = new Paint(2);
        }
        this.f47774j.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z11) {
        i8.f.a("Cannot change the visibility of a recycled resource. Ensure that you unset the Drawable from your View before changing the View's visibility.", !this.f47769e);
        this.f47770f = z5;
        if (!z5) {
            this.f47767c = false;
            f fVar = (f) this.f47766b.f39174b;
            ArrayList arrayList = fVar.f47782c;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                fVar.f47785f = false;
            }
            return super.setVisible(z5, z11);
        }
        if (this.f47768d) {
            a();
        }
        return super.setVisible(z5, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        this.f47768d = true;
        this.f47771g = 0;
        if (this.f47770f) {
            a();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        this.f47768d = false;
        this.f47767c = false;
        f fVar = (f) this.f47766b.f39174b;
        ArrayList arrayList = fVar.f47782c;
        arrayList.remove(this);
        if (arrayList.isEmpty()) {
            fVar.f47785f = false;
        }
    }
}
