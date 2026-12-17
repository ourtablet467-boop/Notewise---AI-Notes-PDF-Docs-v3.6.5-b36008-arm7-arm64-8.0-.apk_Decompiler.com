package jc;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class f extends dc.h {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RectF f24994s;

    public f(dc.o oVar, RectF rectF) {
        super(oVar);
        this.f24994s = rectF;
    }

    @Override // dc.h, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        g gVar = new g(this);
        gVar.I = this;
        gVar.invalidateSelf();
        return gVar;
    }

    public f(f fVar) {
        super(fVar);
        this.f24994s = fVar.f24994s;
    }
}
