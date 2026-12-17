package e0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f17513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f17514d;

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f17540g);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            if (index == 1) {
                this.f17513c = typedArrayObtainStyledAttributes.getFloat(index, this.f17513c);
            } else if (index == 0) {
                int i12 = typedArrayObtainStyledAttributes.getInt(index, this.f17511a);
                this.f17511a = i12;
                this.f17511a = n.f17528d[i12];
            } else if (index == 4) {
                this.f17512b = typedArrayObtainStyledAttributes.getInt(index, this.f17512b);
            } else if (index == 3) {
                this.f17514d = typedArrayObtainStyledAttributes.getFloat(index, this.f17514d);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
