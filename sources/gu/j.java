package gu;

import android.graphics.RectF;
import cy.g9;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public interface j {
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    static j l(g9 g9Var, float f10, float f11, float f12, float f13) {
        int iOrdinal = g9Var.ordinal();
        if (iOrdinal != 0 && iOrdinal != 1) {
            if (iOrdinal == 2) {
                return new i(f10, f11, f12, f13);
            }
            if (iOrdinal != 3) {
                throw new IncompatibleClassChangeError();
            }
        }
        return new h(f10, f11, f12, f13);
    }

    float H();

    RectF i();

    float k();

    g9 type();

    float x();

    float y();
}
