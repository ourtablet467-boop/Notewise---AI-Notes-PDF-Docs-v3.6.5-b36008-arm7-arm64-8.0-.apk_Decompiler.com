package x7;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.r;
import o00.k;
import o7.v;
import o7.y;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e implements y, v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f45102b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f45103c;

    public e(Drawable drawable, int i11) {
        this.f45103c = i11;
        i8.f.c(drawable, "Argument must not be null");
        this.f45102b = drawable;
    }

    private final void d() {
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // o7.v
    public void a() {
        switch (this.f45103c) {
            case 1:
                ((z7.f) ((z7.b) this.f45102b).f47766b.f39174b).f47790l.prepareToDraw();
                break;
            default:
                Drawable drawable = this.f45102b;
                if (drawable instanceof BitmapDrawable) {
                    ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
                } else if (drawable instanceof z7.b) {
                    ((z7.f) ((z7.b) drawable).f47766b.f39174b).f47790l.prepareToDraw();
                }
                break;
        }
    }

    @Override // o7.y
    public final void b() {
        p7.f fVar;
        p7.f fVar2;
        p7.f fVar3;
        switch (this.f45103c) {
            case 0:
                break;
            default:
                z7.b bVar = (z7.b) this.f45102b;
                bVar.stop();
                bVar.f47769e = true;
                z7.f fVar4 = (z7.f) bVar.f47766b.f39174b;
                r rVar = fVar4.f47783d;
                fVar4.f47782c.clear();
                Bitmap bitmap = fVar4.f47790l;
                if (bitmap != null) {
                    fVar4.f47784e.j(bitmap);
                    fVar4.f47790l = null;
                }
                fVar4.f47785f = false;
                z7.d dVar = fVar4.f47788i;
                if (dVar != null) {
                    rVar.l(dVar);
                    fVar4.f47788i = null;
                }
                z7.d dVar2 = fVar4.k;
                if (dVar2 != null) {
                    rVar.l(dVar2);
                    fVar4.k = null;
                }
                z7.d dVar3 = fVar4.f47791m;
                if (dVar3 != null) {
                    rVar.l(dVar3);
                    fVar4.f47791m = null;
                }
                k7.d dVar4 = fVar4.f47780a;
                k kVar = dVar4.f25886c;
                dVar4.f25894l = null;
                byte[] bArr = dVar4.f25892i;
                if (bArr != null && (fVar3 = (p7.f) kVar.f31278d) != null) {
                    fVar3.h(bArr);
                }
                int[] iArr = dVar4.f25893j;
                if (iArr != null && (fVar2 = (p7.f) kVar.f31278d) != null) {
                    fVar2.h(iArr);
                }
                Bitmap bitmap2 = dVar4.f25895m;
                if (bitmap2 != null) {
                    ((p7.a) kVar.f31277c).j(bitmap2);
                }
                dVar4.f25895m = null;
                dVar4.f25887d = null;
                dVar4.f25901s = null;
                byte[] bArr2 = dVar4.f25888e;
                if (bArr2 != null && (fVar = (p7.f) kVar.f31278d) != null) {
                    fVar.h(bArr2);
                }
                fVar4.f47789j = true;
                break;
        }
    }

    @Override // o7.y
    public final int c() {
        switch (this.f45103c) {
            case 0:
                Drawable drawable = this.f45102b;
                return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
            default:
                z7.f fVar = (z7.f) ((z7.b) this.f45102b).f47766b.f39174b;
                k7.d dVar = fVar.f47780a;
                return (dVar.f25893j.length * 4) + dVar.f25887d.limit() + dVar.f25892i.length + fVar.f47792n;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // o7.y
    public final Class e() {
        switch (this.f45103c) {
            case 0:
                return this.f45102b.getClass();
            default:
                return z7.b.class;
        }
    }

    @Override // o7.y
    public final Object get() {
        Drawable drawable = this.f45102b;
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable : constantState.newDrawable();
    }
}
