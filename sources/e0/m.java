package e0;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final SparseIntArray f17515n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f17516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f17517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f17518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f17519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f17520e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f17521f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f17522g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f17523h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f17524i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f17525j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f17526l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f17527m;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f17515n = sparseIntArray;
        sparseIntArray.append(6, 1);
        sparseIntArray.append(7, 2);
        sparseIntArray.append(8, 3);
        sparseIntArray.append(4, 4);
        sparseIntArray.append(5, 5);
        sparseIntArray.append(0, 6);
        sparseIntArray.append(1, 7);
        sparseIntArray.append(2, 8);
        sparseIntArray.append(3, 9);
        sparseIntArray.append(9, 10);
        sparseIntArray.append(10, 11);
        sparseIntArray.append(11, 12);
    }

    public final void a(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f17542i);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i11 = 0; i11 < indexCount; i11++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i11);
            switch (f17515n.get(index)) {
                case 1:
                    this.f17516a = typedArrayObtainStyledAttributes.getFloat(index, this.f17516a);
                    break;
                case 2:
                    this.f17517b = typedArrayObtainStyledAttributes.getFloat(index, this.f17517b);
                    break;
                case 3:
                    this.f17518c = typedArrayObtainStyledAttributes.getFloat(index, this.f17518c);
                    break;
                case 4:
                    this.f17519d = typedArrayObtainStyledAttributes.getFloat(index, this.f17519d);
                    break;
                case 5:
                    this.f17520e = typedArrayObtainStyledAttributes.getFloat(index, this.f17520e);
                    break;
                case 6:
                    this.f17521f = typedArrayObtainStyledAttributes.getDimension(index, this.f17521f);
                    break;
                case 7:
                    this.f17522g = typedArrayObtainStyledAttributes.getDimension(index, this.f17522g);
                    break;
                case 8:
                    this.f17524i = typedArrayObtainStyledAttributes.getDimension(index, this.f17524i);
                    break;
                case 9:
                    this.f17525j = typedArrayObtainStyledAttributes.getDimension(index, this.f17525j);
                    break;
                case 10:
                    this.k = typedArrayObtainStyledAttributes.getDimension(index, this.k);
                    break;
                case 11:
                    this.f17526l = true;
                    this.f17527m = typedArrayObtainStyledAttributes.getDimension(index, this.f17527m);
                    break;
                case 12:
                    this.f17523h = n.g(typedArrayObtainStyledAttributes, index, this.f17523h);
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }
}
