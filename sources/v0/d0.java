package v0;

import android.text.TextUtils;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d0 extends o1.c {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f41806f;

    public d0(int i11, Class cls, int i12, int i13, int i14) {
        this.f41806f = i14;
        this.f31332b = i11;
        this.f31335e = cls;
        this.f31334d = i12;
        this.f31333c = i13;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // o1.c
    public final Object d(View view) {
        switch (this.f41806f) {
            case 0:
                return Boolean.valueOf(l0.c(view));
            case 1:
                return l0.a(view);
            case 2:
                return n0.a(view);
            default:
                return Boolean.valueOf(l0.b(view));
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // o1.c
    public final void e(View view, Object obj) {
        switch (this.f41806f) {
            case 0:
                l0.f(view, ((Boolean) obj).booleanValue());
                break;
            case 1:
                l0.e(view, (CharSequence) obj);
                break;
            case 2:
                n0.c(view, (CharSequence) obj);
                break;
            default:
                l0.d(view, ((Boolean) obj).booleanValue());
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // o1.c
    public final boolean h(Object obj, Object obj2) {
        boolean zEquals;
        switch (this.f41806f) {
            case 0:
                Boolean bool = (Boolean) obj;
                Boolean bool2 = (Boolean) obj2;
                boolean z5 = false;
                if ((bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue())) {
                    z5 = true;
                }
                return !z5;
            case 1:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            case 2:
                zEquals = TextUtils.equals((CharSequence) obj, (CharSequence) obj2);
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                Boolean bool4 = (Boolean) obj2;
                boolean z11 = false;
                if ((bool3 != null && bool3.booleanValue()) == (bool4 != null && bool4.booleanValue())) {
                    z11 = true;
                }
                return !z11;
        }
        return !zEquals;
    }
}
