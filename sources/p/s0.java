package p;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import oa.pb;
import oa.qc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f33961a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j00.b f33962b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j00.b f33963c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public j00.b f33964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public j00.b f33965e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public j00.b f33966f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j00.b f33967g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j00.b f33968h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final b1 f33969i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f33970j = 0;
    public int k = -1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Typeface f33971l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f33972m;

    public s0(TextView textView) {
        this.f33961a = textView;
        this.f33969i = new b1(textView);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static j00.b c(Context context, s sVar, int i11) {
        ColorStateList colorStateListF;
        synchronized (sVar) {
            try {
                colorStateListF = sVar.f33960a.f(context, i11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (colorStateListF == null) {
            return null;
        }
        j00.b bVar = new j00.b();
        bVar.f24401b = true;
        bVar.f24402c = colorStateListF;
        return bVar;
    }

    public static void h(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 30 && inputConnection != null) {
            CharSequence text = textView.getText();
            if (i11 >= 30) {
                h.e.i(editorInfo, text);
                return;
            }
            text.getClass();
            if (i11 >= 30) {
                h.e.i(editorInfo, text);
                return;
            }
            int i12 = editorInfo.initialSelStart;
            int i13 = editorInfo.initialSelEnd;
            int i14 = i12 > i13 ? i13 : i12;
            if (i12 <= i13) {
                i12 = i13;
            }
            int length = text.length();
            if (i14 >= 0 && i12 <= length) {
                int i15 = editorInfo.inputType & 4095;
                if (i15 == 129 || i15 == 225 || i15 == 18) {
                    pb.a(editorInfo, null, 0, 0);
                    return;
                }
                if (length <= 2048) {
                    pb.a(editorInfo, text, i14, i12);
                    return;
                }
                int i16 = i12 - i14;
                int i17 = i16 > 1024 ? 0 : i16;
                int i18 = 2048 - i17;
                int iMin = Math.min(text.length() - i12, i18 - Math.min(i14, (int) (((double) i18) * 0.8d)));
                int iMin2 = Math.min(i14, i18 - iMin);
                int i19 = i14 - iMin2;
                if (Character.isLowSurrogate(text.charAt(i19))) {
                    i19++;
                    iMin2--;
                }
                if (Character.isHighSurrogate(text.charAt((i12 + iMin) - 1))) {
                    iMin--;
                }
                int i21 = iMin2 + i17;
                pb.a(editorInfo, i17 != i16 ? TextUtils.concat(text.subSequence(i19, i19 + iMin2), text.subSequence(i12, iMin + i12)) : text.subSequence(i19, i21 + iMin + i19), iMin2, i21);
                return;
            }
            pb.a(editorInfo, null, 0, 0);
        }
    }

    public final void a(Drawable drawable, j00.b bVar) {
        if (drawable != null && bVar != null) {
            s.e(drawable, bVar, this.f33961a.getDrawableState());
        }
    }

    public final void b() {
        j00.b bVar = this.f33962b;
        TextView textView = this.f33961a;
        if (bVar != null || this.f33963c != null || this.f33964d != null || this.f33965e != null) {
            Drawable[] compoundDrawables = textView.getCompoundDrawables();
            a(compoundDrawables[0], this.f33962b);
            a(compoundDrawables[1], this.f33963c);
            a(compoundDrawables[2], this.f33964d);
            a(compoundDrawables[3], this.f33965e);
        }
        if (this.f33966f == null && this.f33967g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
        a(compoundDrawablesRelative[0], this.f33966f);
        a(compoundDrawablesRelative[2], this.f33967g);
    }

    public final ColorStateList d() {
        j00.b bVar = this.f33968h;
        if (bVar != null) {
            return (ColorStateList) bVar.f24402c;
        }
        return null;
    }

    public final PorterDuff.Mode e() {
        j00.b bVar = this.f33968h;
        if (bVar != null) {
            return (PorterDuff.Mode) bVar.f24403d;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:226:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:228:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:231:0x03f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:232:0x03fa  */
    /* JADX WARN: Code duplicated, block: B:234:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:236:0x0407  */
    /* JADX WARN: Code duplicated, block: B:238:0x040b  */
    /* JADX WARN: Code duplicated, block: B:241:? A[RETURN, SYNTHETIC] */
    public final void f(AttributeSet attributeSet, int i11) {
        boolean z5;
        boolean z11;
        String string;
        String string2;
        float dimensionPixelSize;
        int i12;
        ColorStateList colorStateList;
        int resourceId;
        int i13;
        int resourceId2;
        TextView textView = this.f33961a;
        Context context = textView.getContext();
        s sVarA = s.a();
        int[] iArr = i.a.f22648h;
        ko.t tVarP = ko.t.p(context, attributeSet, iArr, i11);
        v0.q0.l(textView, textView.getContext(), iArr, attributeSet, (TypedArray) tVarP.f26628d, i11);
        TypedArray typedArray = (TypedArray) tVarP.f26628d;
        int resourceId3 = typedArray.getResourceId(0, -1);
        if (typedArray.hasValue(3)) {
            this.f33962b = c(context, sVarA, typedArray.getResourceId(3, 0));
        }
        if (typedArray.hasValue(1)) {
            this.f33963c = c(context, sVarA, typedArray.getResourceId(1, 0));
        }
        if (typedArray.hasValue(4)) {
            this.f33964d = c(context, sVarA, typedArray.getResourceId(4, 0));
        }
        if (typedArray.hasValue(2)) {
            this.f33965e = c(context, sVarA, typedArray.getResourceId(2, 0));
        }
        if (typedArray.hasValue(5)) {
            this.f33966f = c(context, sVarA, typedArray.getResourceId(5, 0));
        }
        if (typedArray.hasValue(6)) {
            this.f33967g = c(context, sVarA, typedArray.getResourceId(6, 0));
        }
        tVarP.r();
        boolean z12 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = i.a.f22663x;
        if (resourceId3 != -1) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId3, iArr2);
            ko.t tVar = new ko.t(context, typedArrayObtainStyledAttributes);
            if (z12 || !typedArrayObtainStyledAttributes.hasValue(14)) {
                z5 = false;
                z11 = false;
            } else {
                z11 = typedArrayObtainStyledAttributes.getBoolean(14, false);
                z5 = true;
            }
            n(context, tVar);
            string2 = typedArrayObtainStyledAttributes.hasValue(15) ? typedArrayObtainStyledAttributes.getString(15) : null;
            string = typedArrayObtainStyledAttributes.hasValue(13) ? typedArrayObtainStyledAttributes.getString(13) : null;
            tVar.r();
        } else {
            z5 = false;
            z11 = false;
            string = null;
            string2 = null;
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr2, i11, 0);
        ko.t tVar2 = new ko.t(context, typedArrayObtainStyledAttributes2);
        if (!z12 && typedArrayObtainStyledAttributes2.hasValue(14)) {
            z11 = typedArrayObtainStyledAttributes2.getBoolean(14, false);
            z5 = true;
        }
        boolean z13 = z11;
        int i14 = Build.VERSION.SDK_INT;
        if (typedArrayObtainStyledAttributes2.hasValue(15)) {
            string2 = typedArrayObtainStyledAttributes2.getString(15);
        }
        if (typedArrayObtainStyledAttributes2.hasValue(13)) {
            string = typedArrayObtainStyledAttributes2.getString(13);
        }
        if (i14 >= 28 && typedArrayObtainStyledAttributes2.hasValue(0) && typedArrayObtainStyledAttributes2.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, tVar2);
        tVar2.r();
        if (!z12 && z5) {
            textView.setAllCaps(z13);
        }
        Typeface typeface = this.f33971l;
        if (typeface != null) {
            if (this.k == -1) {
                textView.setTypeface(typeface, this.f33970j);
            } else {
                textView.setTypeface(typeface);
            }
        }
        if (string != null) {
            q0.d(textView, string);
        }
        if (string2 != null) {
            p0.b(textView, p0.a(string2));
        }
        b1 b1Var = this.f33969i;
        Context context2 = b1Var.f33767j;
        int[] iArr3 = i.a.f22649i;
        TypedArray typedArrayObtainStyledAttributes3 = context2.obtainStyledAttributes(attributeSet, iArr3, i11, 0);
        TextView textView2 = b1Var.f33766i;
        v0.q0.l(textView2, textView2.getContext(), iArr3, attributeSet, typedArrayObtainStyledAttributes3, i11);
        if (typedArrayObtainStyledAttributes3.hasValue(5)) {
            b1Var.f33758a = typedArrayObtainStyledAttributes3.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes3.hasValue(4) ? typedArrayObtainStyledAttributes3.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes3.hasValue(2) ? typedArrayObtainStyledAttributes3.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes3.hasValue(1) ? typedArrayObtainStyledAttributes3.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes3.hasValue(3) && (resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes3.getResources().obtainTypedArray(resourceId2);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr4 = new int[length];
            if (length > 0) {
                for (int i15 = 0; i15 < length; i15++) {
                    iArr4[i15] = typedArrayObtainTypedArray.getDimensionPixelSize(i15, -1);
                }
                b1Var.f33763f = b1.b(iArr4);
                b1Var.h();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes3.recycle();
        if (!b1Var.i()) {
            b1Var.f33758a = 0;
        } else if (b1Var.f33758a == 1) {
            if (!b1Var.f33764g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i13 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i13 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i13, 112.0f, displayMetrics);
                }
                float f10 = dimension3;
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                b1Var.j(dimension2, f10, dimension);
            }
            b1Var.g();
        }
        if (d3.f33783c && b1Var.f33758a != 0) {
            int[] iArr5 = b1Var.f33763f;
            if (iArr5.length > 0) {
                if (q0.a(textView) != -1.0f) {
                    q0.b(textView, Math.round(b1Var.f33761d), Math.round(b1Var.f33762e), Math.round(b1Var.f33760c), 0);
                } else {
                    q0.c(textView, iArr5, 0);
                }
            }
        }
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(attributeSet, iArr3);
        int resourceId4 = typedArrayObtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawableB = resourceId4 != -1 ? sVarA.b(context, resourceId4) : null;
        int resourceId5 = typedArrayObtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawableB2 = resourceId5 != -1 ? sVarA.b(context, resourceId5) : null;
        int resourceId6 = typedArrayObtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawableB3 = resourceId6 != -1 ? sVarA.b(context, resourceId6) : null;
        int resourceId7 = typedArrayObtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawableB4 = resourceId7 != -1 ? sVarA.b(context, resourceId7) : null;
        int resourceId8 = typedArrayObtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawableB5 = resourceId8 != -1 ? sVarA.b(context, resourceId8) : null;
        int resourceId9 = typedArrayObtainStyledAttributes4.getResourceId(7, -1);
        Drawable drawableB6 = resourceId9 != -1 ? sVarA.b(context, resourceId9) : null;
        if (drawableB5 != null || drawableB6 != null) {
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            if (drawableB5 == null) {
                drawableB5 = compoundDrawablesRelative[0];
            }
            if (drawableB2 == null) {
                drawableB2 = compoundDrawablesRelative[1];
            }
            if (drawableB6 == null) {
                drawableB6 = compoundDrawablesRelative[2];
            }
            if (drawableB4 == null) {
                drawableB4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableB5, drawableB2, drawableB6, drawableB4);
        } else if (drawableB != null || drawableB2 != null || drawableB3 != null || drawableB4 != null) {
            Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
            Drawable drawable = compoundDrawablesRelative2[0];
            if (drawable == null && compoundDrawablesRelative2[2] == null) {
                Drawable[] compoundDrawables = textView.getCompoundDrawables();
                if (drawableB == null) {
                    drawableB = compoundDrawables[0];
                }
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawables[1];
                }
                if (drawableB3 == null) {
                    drawableB3 = compoundDrawables[2];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawables[3];
                }
                textView.setCompoundDrawablesWithIntrinsicBounds(drawableB, drawableB2, drawableB3, drawableB4);
            } else {
                if (drawableB2 == null) {
                    drawableB2 = compoundDrawablesRelative2[1];
                }
                if (drawableB4 == null) {
                    drawableB4 = compoundDrawablesRelative2[3];
                }
                textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableB2, compoundDrawablesRelative2[2], drawableB4);
            }
        }
        if (typedArrayObtainStyledAttributes4.hasValue(11)) {
            if (!typedArrayObtainStyledAttributes4.hasValue(11) || (resourceId = typedArrayObtainStyledAttributes4.getResourceId(11, 0)) == 0 || (colorStateList = j0.b.c(context, resourceId)) == null) {
                colorStateList = typedArrayObtainStyledAttributes4.getColorStateList(11);
            }
            textView.setCompoundDrawableTintList(colorStateList);
        }
        if (typedArrayObtainStyledAttributes4.hasValue(12)) {
            textView.setCompoundDrawableTintMode(i1.c(typedArrayObtainStyledAttributes4.getInt(12, -1), null));
        }
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes4.getDimensionPixelSize(18, -1);
        if (typedArrayObtainStyledAttributes4.hasValue(19)) {
            TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes4.peekValue(19);
            if (typedValuePeekValue == null || typedValuePeekValue.type != 5) {
                dimensionPixelSize = typedArrayObtainStyledAttributes4.getDimensionPixelSize(19, -1);
            } else {
                int i16 = typedValuePeekValue.data;
                i12 = i16 & 15;
                dimensionPixelSize = TypedValue.complexToFloat(i16);
            }
            typedArrayObtainStyledAttributes4.recycle();
            if (dimensionPixelSize2 != -1) {
                qc.b(textView, dimensionPixelSize2);
            }
            if (dimensionPixelSize3 != -1) {
                qc.c(textView, dimensionPixelSize3);
            }
            if (dimensionPixelSize != -1.0f) {
                if (i12 == -1) {
                    qc.d(textView, (int) dimensionPixelSize);
                } else if (Build.VERSION.SDK_INT >= 34) {
                    e.a.j(textView, i12, dimensionPixelSize);
                } else {
                    qc.d(textView, Math.round(TypedValue.applyDimension(i12, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
                }
            }
        }
        dimensionPixelSize = -1.0f;
        i12 = -1;
        typedArrayObtainStyledAttributes4.recycle();
        if (dimensionPixelSize2 != -1) {
            qc.b(textView, dimensionPixelSize2);
        }
        if (dimensionPixelSize3 != -1) {
            qc.c(textView, dimensionPixelSize3);
        }
        if (dimensionPixelSize != -1.0f) {
            if (i12 == -1) {
                qc.d(textView, (int) dimensionPixelSize);
            } else if (Build.VERSION.SDK_INT >= 34) {
                e.a.j(textView, i12, dimensionPixelSize);
            } else {
                qc.d(textView, Math.round(TypedValue.applyDimension(i12, dimensionPixelSize, textView.getResources().getDisplayMetrics())));
            }
        }
    }

    public final void g(Context context, int i11) {
        String string;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i11, i.a.f22663x);
        ko.t tVar = new ko.t(context, typedArrayObtainStyledAttributes);
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(14);
        TextView textView = this.f33961a;
        if (zHasValue) {
            textView.setAllCaps(typedArrayObtainStyledAttributes.getBoolean(14, false));
        }
        if (typedArrayObtainStyledAttributes.hasValue(0) && typedArrayObtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        n(context, tVar);
        if (typedArrayObtainStyledAttributes.hasValue(13) && (string = typedArrayObtainStyledAttributes.getString(13)) != null) {
            q0.d(textView, string);
        }
        tVar.r();
        Typeface typeface = this.f33971l;
        if (typeface != null) {
            textView.setTypeface(typeface, this.f33970j);
        }
    }

    public final void i(int i11, int i12, int i13, int i14) {
        b1 b1Var = this.f33969i;
        if (b1Var.i()) {
            DisplayMetrics displayMetrics = b1Var.f33767j.getResources().getDisplayMetrics();
            b1Var.j(TypedValue.applyDimension(i14, i11, displayMetrics), TypedValue.applyDimension(i14, i12, displayMetrics), TypedValue.applyDimension(i14, i13, displayMetrics));
            if (b1Var.g()) {
                b1Var.a();
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void j(int[] iArr, int i11) {
        b1 b1Var = this.f33969i;
        if (b1Var.i()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i11 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = b1Var.f33767j.getResources().getDisplayMetrics();
                    for (int i12 = 0; i12 < length; i12++) {
                        iArrCopyOf[i12] = Math.round(TypedValue.applyDimension(i11, iArr[i12], displayMetrics));
                    }
                }
                b1Var.f33763f = b1.b(iArrCopyOf);
                if (!b1Var.h()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                b1Var.f33764g = false;
            }
            if (b1Var.g()) {
                b1Var.a();
            }
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final void k(int i11) {
        b1 b1Var = this.f33969i;
        if (b1Var.i()) {
            if (i11 == 0) {
                b1Var.f33758a = 0;
                b1Var.f33761d = -1.0f;
                b1Var.f33762e = -1.0f;
                b1Var.f33760c = -1.0f;
                b1Var.f33763f = new int[0];
                b1Var.f33759b = false;
            } else {
                if (i11 != 1) {
                    throw new IllegalArgumentException(n2.q.g(i11, "Unknown auto-size text type: "));
                }
                DisplayMetrics displayMetrics = b1Var.f33767j.getResources().getDisplayMetrics();
                b1Var.j(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
                if (b1Var.g()) {
                    b1Var.a();
                }
            }
        }
    }

    public final void l(ColorStateList colorStateList) {
        if (this.f33968h == null) {
            this.f33968h = new j00.b();
        }
        j00.b bVar = this.f33968h;
        bVar.f24402c = colorStateList;
        bVar.f24401b = colorStateList != null;
        this.f33962b = bVar;
        this.f33963c = bVar;
        this.f33964d = bVar;
        this.f33965e = bVar;
        this.f33966f = bVar;
        this.f33967g = bVar;
    }

    public final void m(PorterDuff.Mode mode) {
        if (this.f33968h == null) {
            this.f33968h = new j00.b();
        }
        j00.b bVar = this.f33968h;
        bVar.f24403d = mode;
        bVar.f24400a = mode != null;
        this.f33962b = bVar;
        this.f33963c = bVar;
        this.f33964d = bVar;
        this.f33965e = bVar;
        this.f33966f = bVar;
        this.f33967g = bVar;
    }

    public final void n(Context context, ko.t tVar) {
        String string;
        int i11 = this.f33970j;
        TypedArray typedArray = (TypedArray) tVar.f26628d;
        this.f33970j = typedArray.getInt(2, i11);
        int i12 = Build.VERSION.SDK_INT;
        if (i12 >= 28) {
            int i13 = typedArray.getInt(11, -1);
            this.k = i13;
            if (i13 != -1) {
                this.f33970j &= 2;
            }
        }
        int i14 = 10;
        boolean z5 = false;
        if (typedArray.hasValue(10) || typedArray.hasValue(12)) {
            this.f33971l = null;
            if (typedArray.hasValue(12)) {
                i14 = 12;
            }
            int i15 = this.k;
            int i16 = this.f33970j;
            if (!context.isRestricted()) {
                try {
                    Typeface typefaceI = tVar.i(i14, this.f33970j, new o0(this, i15, i16, new WeakReference(this.f33961a)));
                    if (typefaceI != null) {
                        if (i12 < 28 || this.k == -1) {
                            this.f33971l = typefaceI;
                        } else {
                            this.f33971l = r0.a(Typeface.create(typefaceI, 0), this.k, (this.f33970j & 2) != 0);
                        }
                    }
                    this.f33972m = this.f33971l == null;
                } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
                }
            }
            if (this.f33971l == null && (string = typedArray.getString(i14)) != null) {
                if (Build.VERSION.SDK_INT >= 28 && this.k != -1) {
                    Typeface typefaceCreate = Typeface.create(string, 0);
                    int i17 = this.k;
                    if ((this.f33970j & 2) != 0) {
                        z5 = true;
                    }
                    this.f33971l = r0.a(typefaceCreate, i17, z5);
                    return;
                }
                this.f33971l = Typeface.create(string, this.f33970j);
            }
        } else if (typedArray.hasValue(1)) {
            this.f33972m = false;
            int i18 = typedArray.getInt(1, 1);
            if (i18 == 1) {
                this.f33971l = Typeface.SANS_SERIF;
            } else if (i18 == 2) {
                this.f33971l = Typeface.SERIF;
            } else {
                if (i18 != 3) {
                    return;
                }
                this.f33971l = Typeface.MONOSPACE;
            }
        }
    }
}
