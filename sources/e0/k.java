package e0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import io.ably.lib.util.AgentHeaderCreator;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final SparseIntArray f17501j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f17502a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f17503b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f17504c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f17505d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f17506e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f17507f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f17508g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f17509h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f17510i;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f17501j = sparseIntArray;
        sparseIntArray.append(3, 1);
        sparseIntArray.append(5, 2);
        sparseIntArray.append(9, 3);
        sparseIntArray.append(2, 4);
        sparseIntArray.append(1, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(4, 7);
        sparseIntArray.append(8, 8);
        sparseIntArray.append(7, 9);
        sparseIntArray.append(6, 10);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f17539f);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            switch (f17501j.get(index)) {
                case 1:
                    this.f17506e = typedArrayObtainStyledAttributes.getFloat(index, this.f17506e);
                    break;
                case 2:
                    this.f17504c = typedArrayObtainStyledAttributes.getInt(index, this.f17504c);
                    continue;
                    break;
                case 3:
                    if (typedArrayObtainStyledAttributes.peekValue(index).type == 3) {
                        typedArrayObtainStyledAttributes.getString(index);
                        continue;
                    } else {
                        String str = a0.a.f18a[typedArrayObtainStyledAttributes.getInteger(index, 0)];
                    }
                    break;
                case 4:
                    typedArrayObtainStyledAttributes.getInt(index, 0);
                    continue;
                    break;
                case 5:
                    this.f17502a = n.g(typedArrayObtainStyledAttributes, index, this.f17502a);
                    continue;
                    break;
                case 6:
                    this.f17503b = typedArrayObtainStyledAttributes.getInteger(index, this.f17503b);
                    continue;
                    break;
                case 7:
                    this.f17505d = typedArrayObtainStyledAttributes.getFloat(index, this.f17505d);
                    continue;
                    break;
                case 8:
                    this.f17508g = typedArrayObtainStyledAttributes.getInteger(index, this.f17508g);
                    continue;
                    break;
                case 9:
                    this.f17507f = typedArrayObtainStyledAttributes.getFloat(index, this.f17507f);
                    continue;
                    break;
                case 10:
                    int i12 = typedArrayObtainStyledAttributes.peekValue(index).type;
                    if (i12 == 1) {
                        this.f17510i = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                    } else if (i12 == 3) {
                        String string = typedArrayObtainStyledAttributes.getString(index);
                        this.f17509h = string;
                        if (string.indexOf(AgentHeaderCreator.AGENT_DIVIDER) > 0) {
                            this.f17510i = typedArrayObtainStyledAttributes.getResourceId(index, -1);
                        }
                    } else {
                        typedArrayObtainStyledAttributes.getInteger(index, this.f17510i);
                    }
                    break;
                default:
                    continue;
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
