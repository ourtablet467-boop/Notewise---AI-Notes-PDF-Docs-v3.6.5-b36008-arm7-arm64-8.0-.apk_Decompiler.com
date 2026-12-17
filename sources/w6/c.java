package w6;

import android.graphics.Typeface;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f43995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f43996c;

    public c(Typeface typeface, int i11, float f10) {
        int i12 = 0;
        if (((typeface.isBold() ? 1 : 0) | (typeface.isItalic() ? 2 : 0)) != i11) {
            typeface = Typeface.create(typeface, ((i11 & 1) != 0 ? 1 : 0) | ((i11 & 2) != 0 ? 2 : i12));
        }
        this.f43996c = typeface;
        this.f43995b = f10;
    }

    @Override // w6.b
    public boolean b(float f10) {
        if (this.f43995b == f10) {
            return true;
        }
        this.f43995b = f10;
        return false;
    }

    @Override // w6.b
    public g7.a c() {
        return (g7.a) this.f43996c;
    }

    @Override // w6.b
    public boolean d(float f10) {
        return !((g7.a) this.f43996c).c();
    }

    @Override // w6.b
    public float h() {
        return ((g7.a) this.f43996c).a();
    }

    @Override // w6.b
    public float i() {
        return ((g7.a) this.f43996c).b();
    }

    @Override // w6.b
    public boolean isEmpty() {
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public c(String str) {
        Typeface typefaceCreate = Typeface.create(str.toLowerCase(Locale.US), 0);
        this(typefaceCreate == null ? Typeface.DEFAULT : typefaceCreate, 0, 10);
    }

    public c(List list) {
        this.f43995b = -1.0f;
        this.f43996c = (g7.a) list.get(0);
    }
}
