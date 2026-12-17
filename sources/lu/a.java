package lu;

import android.graphics.Canvas;
import android.graphics.Paint;
import cy.i7;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Paint f28138d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Paint f28139e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i7 f28140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f28141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f28142c;

    static {
        Paint paintC = a2.b.c(true, true);
        paintC.setStyle(Paint.Style.FILL);
        paintC.setColor(-1);
        f28138d = paintC;
        Paint paintC2 = a2.b.c(true, true);
        paintC2.setStyle(Paint.Style.STROKE);
        paintC2.setColor(-7829368);
        paintC2.setStrokeWidth(2.0f);
        f28139e = paintC2;
    }

    public a(i7 i7Var, float f10, float f11) {
        this.f28140a = i7Var;
        this.f28141b = f10;
        this.f28142c = f11;
    }

    @Override // lu.c
    public final void a(Canvas canvas) {
        float f10 = this.f28141b;
        float f11 = this.f28142c;
        i7 i7Var = this.f28140a;
        canvas.drawCircle(f10, f11, i7Var.w(), f28138d);
        canvas.drawCircle(this.f28141b, this.f28142c, i7Var.w(), f28139e);
    }

    @Override // lu.c
    public final void b(float f10, float f11) {
        this.f28141b = f10;
        this.f28142c = f11;
    }

    @Override // lu.c
    public final c copy() {
        return new a(this);
    }

    public a(a aVar) {
        this.f28140a = aVar.f28140a;
        this.f28141b = aVar.f28141b;
        this.f28142c = aVar.f28142c;
    }
}
