package v7;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements o7.y, o7.v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f42314b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f42315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f42316d;

    public c(Bitmap bitmap, p7.a aVar) {
        i8.f.c(bitmap, "Bitmap must not be null");
        this.f42315c = bitmap;
        i8.f.c(aVar, "BitmapPool must not be null");
        this.f42316d = aVar;
    }

    public static c d(Bitmap bitmap, p7.a aVar) {
        if (bitmap == null) {
            return null;
        }
        return new c(bitmap, aVar);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // o7.v
    public final void a() {
        switch (this.f42314b) {
            case 0:
                ((Bitmap) this.f42315c).prepareToDraw();
                break;
            default:
                o7.y yVar = (o7.y) this.f42316d;
                if (yVar instanceof o7.v) {
                    ((o7.v) yVar).a();
                }
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // o7.y
    public final void b() {
        switch (this.f42314b) {
            case 0:
                ((p7.a) this.f42316d).j((Bitmap) this.f42315c);
                break;
            default:
                ((o7.y) this.f42316d).b();
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // o7.y
    public final int c() {
        switch (this.f42314b) {
            case 0:
                return i8.l.c((Bitmap) this.f42315c);
            default:
                return ((o7.y) this.f42316d).c();
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // o7.y
    public final Class e() {
        switch (this.f42314b) {
            case 0:
                return Bitmap.class;
            default:
                return BitmapDrawable.class;
        }
    }

    @Override // o7.y
    public final Object get() {
        switch (this.f42314b) {
            case 0:
                return (Bitmap) this.f42315c;
            default:
                return new BitmapDrawable((Resources) this.f42315c, (Bitmap) ((o7.y) this.f42316d).get());
        }
    }

    public c(Resources resources, o7.y yVar) {
        i8.f.c(resources, "Argument must not be null");
        this.f42315c = resources;
        i8.f.c(yVar, "Argument must not be null");
        this.f42316d = yVar;
    }
}
