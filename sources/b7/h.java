package b7;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class h extends Paint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2522a;

    private final void a(LocaleList localeList) {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i11) {
        switch (this.f2522a) {
            case 2:
                if (Build.VERSION.SDK_INT >= 30) {
                    super.setAlpha(f7.g.c(i11));
                } else {
                    setColor((f7.g.c(i11) << 24) | (getColor() & 16777215));
                }
                break;
            default:
                super.setAlpha(i11);
                break;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.graphics.Paint
    public void setTextLocales(LocaleList localeList) {
        switch (this.f2522a) {
            case 2:
                break;
            default:
                super.setTextLocales(localeList);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i11, int i12) {
        super(i11);
        this.f2522a = i12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(PorterDuff.Mode mode) {
        super(1);
        this.f2522a = 2;
        setXfermode(new PorterDuffXfermode(mode));
    }
}
