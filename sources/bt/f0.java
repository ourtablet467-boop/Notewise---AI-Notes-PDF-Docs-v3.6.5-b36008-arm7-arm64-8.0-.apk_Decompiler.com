package bt;

import android.graphics.ColorMatrix;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.LruCache;
import cy.w6;
import java.time.Duration;
import java.time.Instant;
import java.time.temporal.TemporalAmount;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.IdentityHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;
import java.util.logging.Level;
import kotlin.jvm.internal.Intrinsics;
import uc.a2;
import uc.b2;
import uc.f1;
import uc.h2;
import uc.j1;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f0 implements Supplier {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f3526b;

    public /* synthetic */ f0(int i11) {
        this.f3526b = i11;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // java.util.function.Supplier
    public final Object get() {
        switch (this.f3526b) {
            case 0:
                return com.google.common.util.concurrent.f0.f9436c;
            case 1:
                x20.b bVar = new x20.b(32000);
                Intrinsics.checkNotNullExpressionValue(bVar, "build(...)");
                return bVar;
            case 2:
                return Boolean.FALSE;
            case 3:
                Paint paint = pu.d.f35687a;
                Paint paint2 = new Paint(1);
                paint2.setFilterBitmap(true);
                return paint2;
            case 4:
                return new Matrix();
            case 5:
                return new ColorMatrix();
            case 6:
                return Date.from(Instant.now().minus((TemporalAmount) Duration.ofDays(14L)));
            case 7:
                return ut.b.m0();
            case 8:
                return new LruCache(256);
            case 9:
                return Collections.EMPTY_MAP;
            case 10:
                a10.d dVarA = a10.c.f32c;
                if (dVarA == null) {
                    synchronized (a10.c.f31b) {
                        try {
                            dVarA = a10.c.f32c;
                            if (dVarA == null) {
                                dVarA = a10.c.a();
                                if (dVarA == null) {
                                    dVarA = a10.a.f28b;
                                    a10.c.b(dVarA);
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    break;
                }
                return dVarA.s();
            case 11:
                return new IdentityHashMap();
            case 12:
                return new j20.j();
            case 13:
                return new j20.j();
            case 14:
                return new j20.o();
            case 15:
                return new j20.o();
            case 16:
                return new j20.n();
            case 17:
                return m30.a.f28354a;
            case 18:
                return Double.valueOf(ThreadLocalRandom.current().nextDouble(0.8d, 1.2d));
            case 19:
                return new ArrayList();
            case 20:
                return new RectF();
            case 21:
                return f1.k();
            case 22:
                b2 b2Var = b2.f41131c;
                return new a2();
            case 23:
                return new j1(4);
            case 24:
                return h2.h();
            case 25:
                xm.c.d(Level.INFO, "TF shape recognize none");
                return vq.a.Unrecognized;
            case 26:
                return new LinkedHashSet();
            case 27:
                Paint paintL = pu.b0.l(1.0f, w6.HIGHLIGHTER_LINE_CAP_TYPE_ROUND, -16777216);
                paintL.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.LIGHTEN));
                return paintL;
            case 28:
                Paint paintL2 = pu.b0.l(1.0f, w6.HIGHLIGHTER_LINE_CAP_TYPE_ROUND, -16777216);
                paintL2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DARKEN));
                return paintL2;
            default:
                return pu.b0.m(-16777216);
        }
    }
}
