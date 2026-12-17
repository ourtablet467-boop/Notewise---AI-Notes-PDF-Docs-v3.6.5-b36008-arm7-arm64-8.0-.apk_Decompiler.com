package oa;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public abstract class tb {
    public static final long a(float[] vertices) {
        Intrinsics.checkNotNullParameter(vertices, "vertices");
        float f10 = 0.0f;
        int i11 = 0;
        float f11 = 0.0f;
        while (i11 < vertices.length) {
            int i12 = i11 + 1;
            f10 += vertices[i11];
            i11 += 2;
            f11 += vertices[i12];
        }
        return w.g.a(f10 / (vertices.length / 2), f11 / (vertices.length / 2));
    }
}
