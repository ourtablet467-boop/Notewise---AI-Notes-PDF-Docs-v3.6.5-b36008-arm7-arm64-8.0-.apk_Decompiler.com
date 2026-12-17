package oa;

import android.graphics.Matrix;
import android.graphics.Path;
import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class ec {
    public static boolean a(ww.a aVar, Path path, cy.u uVar, Matrix matrix, int i11, cy.y6 y6Var) {
        Pair pairD = na.rd.d(path, 0.5f);
        float f10 = i11;
        return aVar.e((float[]) pairD.first, (float[]) pairD.second, uVar, f10, la.x6.b(f10, y6Var), 2, 1, matrix);
    }

    public static boolean b(ww.a aVar, Path path, cy.u uVar, Matrix matrix) {
        Pair pairD = na.rd.d(path, 0.5f);
        return aVar.d((float[]) pairD.first, (float[]) pairD.second, uVar, uVar, 0.0f, null, true, matrix);
    }
}
