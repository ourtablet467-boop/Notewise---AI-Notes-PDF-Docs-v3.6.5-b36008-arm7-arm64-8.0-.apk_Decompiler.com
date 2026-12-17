package na;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import java.io.File;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class xa {
    public xa() {
        new ConcurrentHashMap();
    }

    public abstract Typeface a(Context context, l0.e eVar, Resources resources, int i11);

    public abstract Typeface b(Context context, s0.h[] hVarArr, int i11);

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Typeface c(Context context, List list, int i11) {
        throw new IllegalStateException("createFromFontInfoWithFallback must only be called on API 29+");
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Typeface d(Context context, Resources resources, int i11, String str, int i12) {
        File fileC = ya.c(context);
        if (fileC == null) {
            return null;
        }
        try {
            if (ya.b(fileC, resources, i11)) {
                return Typeface.createFromFile(fileC.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileC.delete();
        }
    }

    public s0.h e(s0.h[] hVarArr, int i11) {
        int i12 = (i11 & 1) == 0 ? 400 : 700;
        boolean z5 = (i11 & 2) != 0;
        s0.h hVar = null;
        int i13 = Integer.MAX_VALUE;
        for (s0.h hVar2 : hVarArr) {
            int iAbs = (Math.abs(hVar2.f38511c - i12) * 2) + (hVar2.f38512d == z5 ? 0 : 1);
            if (hVar == null || i13 > iAbs) {
                hVar = hVar2;
                i13 = iAbs;
            }
        }
        return hVar;
    }
}
