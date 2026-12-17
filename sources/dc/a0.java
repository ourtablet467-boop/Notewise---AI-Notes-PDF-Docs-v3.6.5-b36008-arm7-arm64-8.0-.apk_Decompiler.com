package dc;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import com.yygg.note.app.R;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public d f16722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[][] f16723c = new int[10][];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d[] f16724d = new d[10];

    public static a0 b(d dVar) {
        a0 a0Var = new a0();
        a0Var.a(StateSet.WILD_CARD, dVar);
        return a0Var;
    }

    public final void a(int[] iArr, d dVar) {
        int i11 = this.f16721a;
        if (i11 == 0 || iArr.length == 0) {
            this.f16722b = dVar;
        }
        int[][] iArr2 = this.f16723c;
        if (i11 >= iArr2.length) {
            int i12 = i11 + 10;
            int[][] iArr3 = new int[i12][];
            System.arraycopy(iArr2, 0, iArr3, 0, i11);
            this.f16723c = iArr3;
            d[] dVarArr = new d[i12];
            System.arraycopy(this.f16724d, 0, dVarArr, 0, i11);
            this.f16724d = dVarArr;
        }
        int[][] iArr4 = this.f16723c;
        int i13 = this.f16721a;
        iArr4[i13] = iArr;
        this.f16724d[i13] = dVar;
        this.f16721a = i13 + 1;
    }

    public final d c(int[] iArr) {
        int i11;
        int[][] iArr2 = this.f16723c;
        int i12 = 0;
        while (true) {
            i11 = -1;
            if (i12 >= this.f16721a) {
                i12 = -1;
                break;
            }
            if (StateSet.stateSetMatches(iArr2[i12], iArr)) {
                break;
            }
            i12++;
        }
        if (i12 < 0) {
            int[] iArr3 = StateSet.WILD_CARD;
            int[][] iArr4 = this.f16723c;
            for (int i13 = 0; i13 < this.f16721a; i13++) {
                if (StateSet.stateSetMatches(iArr4[i13], iArr3)) {
                    i11 = i13;
                    break;
                }
            }
            i12 = i11;
        }
        return i12 < 0 ? this.f16722b : this.f16724d[i12];
    }

    public final void d(Context context, XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlResourceParser.getDepth() + 1;
        while (true) {
            int next = xmlResourceParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlResourceParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlResourceParser.getName().equals("item")) {
                Resources resources = context.getResources();
                int[] iArr = ab.a.Q;
                TypedArray typedArrayObtainAttributes = theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
                d dVarE = o.e(typedArrayObtainAttributes, 5, new a(0.0f));
                typedArrayObtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i11 = 0;
                for (int i12 = 0; i12 < attributeCount; i12++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i12);
                    if (attributeNameResource != R.attr.cornerSize) {
                        int i13 = i11 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i12, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i11] = attributeNameResource;
                        i11 = i13;
                    }
                }
                a(StateSet.trimStateSet(iArr2, i11), dVarE);
            }
        }
    }
}
