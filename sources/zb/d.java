package zb;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.util.TypedValue;
import android.util.Xml;
import l0.k;
import oa.ld;
import oa.md;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ColorStateList f47851a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47852b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f47853c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f47854d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f47855e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final float f47856f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f47857g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f47858h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f47859i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f47860j;
    public ColorStateList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f47861l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f47862m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f47863n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f47864o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Typeface f47865p;

    public d(Context context, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i11, i.a.f22663x);
        this.f47861l = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        int i12 = 3;
        this.k = ld.a(context, typedArrayObtainStyledAttributes, 3);
        ld.a(context, typedArrayObtainStyledAttributes, 4);
        ld.a(context, typedArrayObtainStyledAttributes, 5);
        this.f47854d = typedArrayObtainStyledAttributes.getInt(2, 0);
        this.f47855e = typedArrayObtainStyledAttributes.getInt(1, 1);
        int i13 = 12;
        if (!typedArrayObtainStyledAttributes.hasValue(12)) {
            i13 = 10;
        }
        this.f47862m = typedArrayObtainStyledAttributes.getResourceId(i13, 0);
        this.f47852b = typedArrayObtainStyledAttributes.getString(i13);
        typedArrayObtainStyledAttributes.getBoolean(14, false);
        this.f47851a = ld.a(context, typedArrayObtainStyledAttributes, 6);
        this.f47856f = typedArrayObtainStyledAttributes.getFloat(7, 0.0f);
        this.f47857g = typedArrayObtainStyledAttributes.getFloat(8, 0.0f);
        this.f47858h = typedArrayObtainStyledAttributes.getFloat(9, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(i11, ab.a.H);
        this.f47859i = typedArrayObtainStyledAttributes2.hasValue(0);
        this.f47860j = typedArrayObtainStyledAttributes2.getFloat(0, 0.0f);
        if (!typedArrayObtainStyledAttributes2.hasValue(3)) {
            i12 = 1;
        }
        this.f47853c = typedArrayObtainStyledAttributes2.getString(i12);
        typedArrayObtainStyledAttributes2.recycle();
    }

    public final void a() {
        String str;
        Typeface typeface = this.f47865p;
        int i11 = this.f47854d;
        if (typeface == null && (str = this.f47852b) != null) {
            this.f47865p = Typeface.create(str, i11);
        }
        if (this.f47865p == null) {
            int i12 = this.f47855e;
            if (i12 == 1) {
                this.f47865p = Typeface.SANS_SERIF;
            } else if (i12 == 2) {
                this.f47865p = Typeface.SERIF;
            } else if (i12 != 3) {
                this.f47865p = Typeface.DEFAULT;
            } else {
                this.f47865p = Typeface.MONOSPACE;
            }
            this.f47865p = Typeface.create(this.f47865p, i11);
        }
    }

    public final void b(Context context, md mdVar) {
        if (!c(context)) {
            a();
        }
        int i11 = this.f47862m;
        if (i11 == 0) {
            this.f47863n = true;
        }
        if (this.f47863n) {
            mdVar.b(this.f47865p, true);
            return;
        }
        try {
            b bVar = new b(this, mdVar);
            ThreadLocal threadLocal = k.f26881a;
            if (context.isRestricted()) {
                bVar.a(-4);
            } else {
                k.a(context, i11, new TypedValue(), 0, bVar, false, false);
            }
        } catch (Resources.NotFoundException unused) {
            this.f47863n = true;
            mdVar.a(1);
        } catch (Exception unused2) {
            this.f47863n = true;
            mdVar.a(-3);
        }
    }

    public final boolean c(Context context) {
        Context context2;
        Typeface typefaceA;
        String string;
        Typeface typefaceCreate;
        if (this.f47863n) {
            return true;
        }
        int i11 = this.f47862m;
        if (i11 != 0) {
            ThreadLocal threadLocal = k.f26881a;
            Typeface typefaceCreate2 = null;
            if (context.isRestricted()) {
                context2 = context;
                typefaceA = null;
            } else {
                context2 = context;
                typefaceA = k.a(context2, i11, new TypedValue(), 0, null, false, true);
            }
            if (typefaceA != null) {
                this.f47865p = typefaceA;
                this.f47863n = true;
                return true;
            }
            if (!this.f47864o) {
                this.f47864o = true;
                Resources resources = context2.getResources();
                int i12 = this.f47862m;
                if (i12 == 0 || !resources.getResourceTypeName(i12).equals("font")) {
                    string = null;
                } else {
                    try {
                        XmlResourceParser xml = resources.getXml(i12);
                        while (true) {
                            if (xml.getEventType() != 1) {
                                if (xml.getEventType() == 2 && xml.getName().equals("font-family")) {
                                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xml), h0.a.f20903b);
                                    string = typedArrayObtainAttributes.getString(7);
                                    typedArrayObtainAttributes.recycle();
                                } else {
                                    xml.next();
                                }
                                string = null;
                            } else {
                                string = null;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (string != null && (typefaceCreate = Typeface.create(string, 0)) != Typeface.DEFAULT) {
                    typefaceCreate2 = Typeface.create(typefaceCreate, this.f47854d);
                }
            }
            if (typefaceCreate2 != null) {
                this.f47865p = typefaceCreate2;
                this.f47863n = true;
                return true;
            }
        }
        return false;
    }

    public final void d(Context context, TextPaint textPaint, md mdVar) {
        e(context, textPaint, mdVar);
        ColorStateList colorStateList = this.k;
        textPaint.setColor(colorStateList != null ? colorStateList.getColorForState(textPaint.drawableState, colorStateList.getDefaultColor()) : -16777216);
        ColorStateList colorStateList2 = this.f47851a;
        textPaint.setShadowLayer(this.f47858h, this.f47856f, this.f47857g, colorStateList2 != null ? colorStateList2.getColorForState(textPaint.drawableState, colorStateList2.getDefaultColor()) : 0);
    }

    public final void e(Context context, TextPaint textPaint, md mdVar) {
        Typeface typeface;
        if (c(context) && this.f47863n && (typeface = this.f47865p) != null) {
            f(context, textPaint, typeface);
            return;
        }
        a();
        f(context, textPaint, this.f47865p);
        b(context, new c(this, context, textPaint, mdVar));
    }

    public final void f(Context context, TextPaint textPaint, Typeface typeface) {
        Typeface typefaceJ = k6.d.j(context.getResources().getConfiguration(), typeface);
        if (typefaceJ != null) {
            typeface = typefaceJ;
        }
        textPaint.setTypeface(typeface);
        int i11 = (~typeface.getStyle()) & this.f47854d;
        textPaint.setFakeBoldText((i11 & 1) != 0);
        textPaint.setTextSkewX((i11 & 2) != 0 ? -0.25f : 0.0f);
        textPaint.setTextSize(this.f47861l);
        textPaint.setFontVariationSettings(this.f47853c);
        if (this.f47859i) {
            textPaint.setLetterSpacing(this.f47860j);
        }
    }
}
