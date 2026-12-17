package es;

import android.util.Pair;
import android.util.SizeF;
import java.util.function.Predicate;
import na.jd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f implements Predicate {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f18263b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f18264c;

    public /* synthetic */ f(int i11, float f10) {
        this.f18263b = i11;
        this.f18264c = f10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        switch (this.f18263b) {
            case 0:
                return ((Float) ((Pair) obj).second).floatValue() == this.f18264c;
            case 1:
                return jd.s(((Float) obj).floatValue(), this.f18264c);
            case 2:
                return jd.s(((Float) obj).floatValue(), this.f18264c);
            default:
                SizeF sizeF = (SizeF) obj;
                float width = sizeF.getWidth();
                float f10 = this.f18264c;
                return iz.d.g(Math.round(width * f10), Math.round(sizeF.getHeight() * f10));
        }
    }
}
