package qb;

import android.content.Context;
import android.graphics.Color;
import com.yygg.note.app.R;
import na.nc;
import oa.kd;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f36686f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f36687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f36689c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36690d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f36691e;

    public a(Context context) {
        boolean zB = kd.b(context, R.attr.elevationOverlayEnabled, false);
        int iB = nc.b(context, R.attr.elevationOverlayColor, 0);
        int iB2 = nc.b(context, R.attr.elevationOverlayAccentColor, 0);
        int iB3 = nc.b(context, R.attr.colorSurface, 0);
        float f10 = context.getResources().getDisplayMetrics().density;
        this.f36687a = zB;
        this.f36688b = iB;
        this.f36689c = iB2;
        this.f36690d = iB3;
        this.f36691e = f10;
    }

    public final int a(int i11, float f10) {
        int i12;
        if (this.f36687a && m0.a.h(i11, 255) == this.f36690d) {
            float f11 = this.f36691e;
            float fMin = (f11 <= 0.0f || f10 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f10 / f11)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
            int iAlpha = Color.alpha(i11);
            int iF = nc.f(m0.a.h(i11, 255), fMin, this.f36688b);
            if (fMin > 0.0f && (i12 = this.f36689c) != 0) {
                iF = m0.a.e(m0.a.h(i12, f36686f), iF);
            }
            i11 = m0.a.h(iF, iAlpha);
        }
        return i11;
    }
}
