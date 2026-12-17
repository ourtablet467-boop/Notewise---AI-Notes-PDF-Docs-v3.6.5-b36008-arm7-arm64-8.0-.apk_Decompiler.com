package sb;

import android.animation.FloatEvaluator;
import android.animation.TypeEvaluator;
import android.graphics.Rect;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k implements TypeEvaluator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f39210b;

    public k(Rect rect) {
        this.f39209a = 1;
        this.f39210b = rect;
    }

    @Override // android.animation.TypeEvaluator
    public final Object evaluate(float f10, Object obj, Object obj2) {
        switch (this.f39209a) {
            case 0:
                float fFloatValue = ((FloatEvaluator) this.f39210b).evaluate(f10, (Number) obj, (Number) obj2).floatValue();
                if (fFloatValue < 0.1f) {
                    fFloatValue = 0.0f;
                }
                return Float.valueOf(fFloatValue);
            default:
                Rect rect = (Rect) obj;
                Rect rect2 = (Rect) obj2;
                int i11 = rect.left;
                int i12 = i11 + ((int) ((rect2.left - i11) * f10));
                int i13 = rect.top;
                int i14 = i13 + ((int) ((rect2.top - i13) * f10));
                int i15 = rect.right;
                int i16 = i15 + ((int) ((rect2.right - i15) * f10));
                int i17 = rect.bottom;
                int i18 = i17 + ((int) ((rect2.bottom - i17) * f10));
                Rect rect3 = (Rect) this.f39210b;
                rect3.set(i12, i14, i16, i18);
                return rect3;
        }
    }

    public k() {
        this.f39209a = 0;
        this.f39210b = new FloatEvaluator();
    }
}
