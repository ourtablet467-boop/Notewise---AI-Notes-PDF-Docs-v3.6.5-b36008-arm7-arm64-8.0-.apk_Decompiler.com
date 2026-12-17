package p;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.TypedValue;
import android.widget.TextView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class b1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final RectF f33756l = new RectF();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final ConcurrentHashMap f33757m = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f33758a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f33759b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f33760c = -1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f33761d = -1.0f;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f33762e = -1.0f;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int[] f33763f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f33764g = false;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public TextPaint f33765h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f33766i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Context f33767j;
    public final y0 k;

    public b1(TextView textView) {
        this.f33766i = textView;
        this.f33767j = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.k = new z0();
        } else {
            this.k = new y0();
        }
    }

    public static int[] b(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i11 : iArr) {
                if (i11 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i11)) < 0) {
                    arrayList.add(Integer.valueOf(i11));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i12 = 0; i12 < size; i12++) {
                    iArr2[i12] = ((Integer) arrayList.get(i12)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    public static Method d(String str) {
        try {
            ConcurrentHashMap concurrentHashMap = f33757m;
            Method declaredMethod = (Method) concurrentHashMap.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                concurrentHashMap.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void a() {
        if (e()) {
            if (this.f33759b) {
                if (this.f33766i.getMeasuredHeight() > 0) {
                    if (this.f33766i.getMeasuredWidth() <= 0) {
                        return;
                    }
                    int measuredWidth = this.k.b(this.f33766i) ? 1048576 : (this.f33766i.getMeasuredWidth() - this.f33766i.getTotalPaddingLeft()) - this.f33766i.getTotalPaddingRight();
                    int height = (this.f33766i.getHeight() - this.f33766i.getCompoundPaddingBottom()) - this.f33766i.getCompoundPaddingTop();
                    if (measuredWidth > 0) {
                        if (height <= 0) {
                            return;
                        }
                        RectF rectF = f33756l;
                        synchronized (rectF) {
                            try {
                                rectF.setEmpty();
                                rectF.right = measuredWidth;
                                rectF.bottom = height;
                                float fC = c(rectF);
                                if (fC != this.f33766i.getTextSize()) {
                                    f(0, fC);
                                }
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    }
                }
                return;
            }
            this.f33759b = true;
        }
    }

    public final int c(RectF rectF) {
        CharSequence transformation;
        int length = this.f33763f.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i11 = length - 1;
        int i12 = 0;
        int i13 = 1;
        while (i13 <= i11) {
            int i14 = (i13 + i11) / 2;
            int i15 = this.f33763f[i14];
            TextView textView = this.f33766i;
            CharSequence text = textView.getText();
            TransformationMethod transformationMethod = textView.getTransformationMethod();
            CharSequence charSequence = (transformationMethod == null || (transformation = transformationMethod.getTransformation(text, textView)) == null) ? text : transformation;
            int maxLines = textView.getMaxLines();
            TextPaint textPaint = this.f33765h;
            if (textPaint == null) {
                this.f33765h = new TextPaint();
            } else {
                textPaint.reset();
            }
            this.f33765h.set(textView.getPaint());
            this.f33765h.setTextSize(i15);
            Object objInvoke = Layout.Alignment.ALIGN_NORMAL;
            try {
                objInvoke = d("getLayoutAlignment").invoke(textView, null);
            } catch (Exception unused) {
            }
            StaticLayout staticLayoutA = x0.a(charSequence, (Layout.Alignment) objInvoke, Math.round(rectF.right), maxLines, this.f33766i, this.f33765h, this.k);
            if ((maxLines == -1 || (staticLayoutA.getLineCount() <= maxLines && staticLayoutA.getLineEnd(staticLayoutA.getLineCount() - 1) == charSequence.length())) && staticLayoutA.getHeight() <= rectF.bottom) {
                int i16 = i14 + 1;
                i12 = i13;
                i13 = i16;
            } else {
                i12 = i14 - 1;
                i11 = i12;
            }
        }
        return this.f33763f[i12];
    }

    public final boolean e() {
        return i() && this.f33758a != 0;
    }

    public final void f(int i11, float f10) {
        Context context = this.f33767j;
        float fApplyDimension = TypedValue.applyDimension(i11, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics());
        TextView textView = this.f33766i;
        if (fApplyDimension != textView.getPaint().getTextSize()) {
            textView.getPaint().setTextSize(fApplyDimension);
            boolean zIsInLayout = textView.isInLayout();
            if (textView.getLayout() != null) {
                this.f33759b = false;
                try {
                    Method methodD = d("nullLayouts");
                    if (methodD != null) {
                        methodD.invoke(textView, null);
                    }
                } catch (Exception unused) {
                }
                if (zIsInLayout) {
                    textView.forceLayout();
                } else {
                    textView.requestLayout();
                }
                textView.invalidate();
            }
        }
    }

    public final boolean g() {
        if (i() && this.f33758a == 1) {
            if (!this.f33764g || this.f33763f.length == 0) {
                int iFloor = ((int) Math.floor((this.f33762e - this.f33761d) / this.f33760c)) + 1;
                int[] iArr = new int[iFloor];
                for (int i11 = 0; i11 < iFloor; i11++) {
                    iArr[i11] = Math.round((i11 * this.f33760c) + this.f33761d);
                }
                this.f33763f = b(iArr);
            }
            this.f33759b = true;
        } else {
            this.f33759b = false;
        }
        return this.f33759b;
    }

    public final boolean h() {
        int[] iArr = this.f33763f;
        int length = iArr.length;
        boolean z5 = length > 0;
        this.f33764g = z5;
        if (z5) {
            this.f33758a = 1;
            this.f33761d = iArr[0];
            this.f33762e = iArr[length - 1];
            this.f33760c = -1.0f;
        }
        return z5;
    }

    public final boolean i() {
        return !(this.f33766i instanceof u);
    }

    /* JADX WARN: Unreachable blocks removed: 3, instructions: 3 */
    public final void j(float f10, float f11, float f12) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f10 + "px) is less or equal to (0px)");
        }
        if (f11 <= f10) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        }
        if (f12 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f12 + "px) is less or equal to (0px)");
        }
        this.f33758a = 1;
        this.f33761d = f10;
        this.f33762e = f11;
        this.f33760c = f12;
        this.f33764g = false;
    }
}
