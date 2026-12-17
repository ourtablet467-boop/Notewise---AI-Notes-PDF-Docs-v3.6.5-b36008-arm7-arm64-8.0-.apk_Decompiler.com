package x5;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import com.huawei.hms.feature.dynamic.ModuleCopy;
import java.io.IOException;
import java.util.ArrayDeque;
import na.vb;
import na.wa;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class o extends f {
    public static final PorterDuff.Mode k = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public m f45080c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuffColorFilter f45081d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorFilter f45082e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f45083f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f45084g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f45085h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Matrix f45086i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Rect f45087j;

    public o() {
        this.f45084g = true;
        this.f45085h = new float[9];
        this.f45086i = new Matrix();
        this.f45087j = new Rect();
        m mVar = new m();
        mVar.f45070c = null;
        mVar.f45071d = k;
        mVar.f45069b = new l();
        this.f45080c = mVar;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.f45087j;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f45082e;
        if (colorFilter == null) {
            colorFilter = this.f45081d;
        }
        Matrix matrix = this.f45086i;
        canvas.getMatrix(matrix);
        float[] fArr = this.f45085h;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != 0.0f || fAbs4 != 0.0f) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(ModuleCopy.f10510b, iWidth);
        int iMin2 = Math.min(ModuleCopy.f10510b, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        m mVar = this.f45080c;
        Bitmap bitmap = mVar.f45073f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != mVar.f45073f.getHeight()) {
            mVar.f45073f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            mVar.k = true;
        }
        if (this.f45084g) {
            m mVar2 = this.f45080c;
            if (mVar2.k || mVar2.f45074g != mVar2.f45070c || mVar2.f45075h != mVar2.f45071d || mVar2.f45077j != mVar2.f45072e || mVar2.f45076i != mVar2.f45069b.getRootAlpha()) {
                m mVar3 = this.f45080c;
                mVar3.f45073f.eraseColor(0);
                Canvas canvas2 = new Canvas(mVar3.f45073f);
                l lVar = mVar3.f45069b;
                lVar.a(lVar.f45060g, l.f45053p, canvas2, iMin, iMin2);
                m mVar4 = this.f45080c;
                mVar4.f45074g = mVar4.f45070c;
                mVar4.f45075h = mVar4.f45071d;
                mVar4.f45076i = mVar4.f45069b.getRootAlpha();
                mVar4.f45077j = mVar4.f45072e;
                mVar4.k = false;
            }
        } else {
            m mVar5 = this.f45080c;
            mVar5.f45073f.eraseColor(0);
            Canvas canvas3 = new Canvas(mVar5.f45073f);
            l lVar2 = mVar5.f45069b;
            lVar2.a(lVar2.f45060g, l.f45053p, canvas3, iMin, iMin2);
        }
        m mVar6 = this.f45080c;
        if (mVar6.f45069b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (mVar6.f45078l == null) {
                Paint paint2 = new Paint();
                mVar6.f45078l = paint2;
                paint2.setFilterBitmap(true);
            }
            mVar6.f45078l.setAlpha(mVar6.f45069b.getRootAlpha());
            mVar6.f45078l.setColorFilter(colorFilter);
            paint = mVar6.f45078l;
        }
        canvas.drawBitmap(mVar6.f45073f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f45029b;
        return drawable != null ? drawable.getAlpha() : this.f45080c.f45069b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f45029b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.f45080c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f45029b;
        return drawable != null ? drawable.getColorFilter() : this.f45082e;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f45029b != null) {
            return new n(this.f45029b.getConstantState());
        }
        this.f45080c.f45068a = getChangingConfigurations();
        return this.f45080c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f45029b;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.f45080c.f45069b.f45062i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f45029b;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.f45080c.f45069b.f45061h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f45029b;
        return drawable != null ? drawable.isAutoMirrored() : this.f45080c.f45072e;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0057  */
    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (!super.isStateful()) {
            m mVar = this.f45080c;
            if (mVar != null) {
                l lVar = mVar.f45069b;
                if (lVar.f45066n == null) {
                    lVar.f45066n = Boolean.valueOf(lVar.f45060g.a());
                }
                if (!lVar.f45066n.booleanValue()) {
                    ColorStateList colorStateList = this.f45080c.f45070c;
                    if (colorStateList != null && colorStateList.isStateful()) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f45083f && super.mutate() == this) {
            m mVar = this.f45080c;
            m mVar2 = new m();
            mVar2.f45070c = null;
            mVar2.f45071d = k;
            if (mVar != null) {
                mVar2.f45068a = mVar.f45068a;
                l lVar = new l(mVar.f45069b);
                mVar2.f45069b = lVar;
                if (mVar.f45069b.f45058e != null) {
                    lVar.f45058e = new Paint(mVar.f45069b.f45058e);
                }
                if (mVar.f45069b.f45057d != null) {
                    mVar2.f45069b.f45057d = new Paint(mVar.f45069b.f45057d);
                }
                mVar2.f45070c = mVar.f45070c;
                mVar2.f45071d = mVar.f45071d;
                mVar2.f45072e = mVar.f45072e;
            }
            this.f45080c = mVar2;
            this.f45083f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z5;
        PorterDuff.Mode mode;
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        m mVar = this.f45080c;
        ColorStateList colorStateList = mVar.f45070c;
        if (colorStateList == null || (mode = mVar.f45071d) == null) {
            z5 = false;
        } else {
            this.f45081d = a(colorStateList, mode);
            invalidateSelf();
            z5 = true;
        }
        l lVar = mVar.f45069b;
        if (lVar.f45066n == null) {
            lVar.f45066n = Boolean.valueOf(lVar.f45060g.a());
        }
        if (lVar.f45066n.booleanValue()) {
            boolean zB = mVar.f45069b.f45060g.b(iArr);
            mVar.k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z5;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j11) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j11);
        } else {
            super.scheduleSelf(runnable, j11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.setAlpha(i11);
            return;
        }
        if (this.f45080c.f45069b.getRootAlpha() != i11) {
            this.f45080c.f45069b.setRootAlpha(i11);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z5) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.setAutoMirrored(z5);
        } else {
            this.f45080c.f45072e = z5;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f45082e = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i11) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            vb.a(drawable, i11);
        } else {
            setTintList(ColorStateList.valueOf(i11));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        m mVar = this.f45080c;
        if (mVar.f45070c != colorStateList) {
            mVar.f45070c = colorStateList;
            this.f45081d = a(colorStateList, mVar.f45071d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        m mVar = this.f45080c;
        if (mVar.f45071d != mode) {
            mVar.f45071d = mode;
            this.f45081d = a(mVar.f45070c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z11) {
        Drawable drawable = this.f45029b;
        return drawable != null ? drawable.setVisible(z5, z11) : super.setVisible(z5, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i11;
        char c8;
        int i12;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        m mVar = this.f45080c;
        mVar.f45069b = new l();
        TypedArray typedArrayF = l0.b.f(resources, theme, attributeSet, a.f45012a);
        m mVar2 = this.f45080c;
        l lVar = mVar2.f45069b;
        int i13 = !l0.b.c(xmlPullParser, "tintMode") ? -1 : typedArrayF.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i13 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i13 != 5) {
            if (i13 != 9) {
                switch (i13) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        mVar2.f45071d = mode;
        ColorStateList colorStateListA = null;
        int i14 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            typedArrayF.getValue(1, typedValue);
            int i15 = typedValue.type;
            if (i15 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i15 >= 28 && i15 <= 31) {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            } else {
                Resources resources2 = typedArrayF.getResources();
                int resourceId = typedArrayF.getResourceId(1, 0);
                ThreadLocal threadLocal = l0.c.f26863a;
                try {
                    colorStateListA = l0.c.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception unused) {
                }
            }
        }
        ColorStateList colorStateList = colorStateListA;
        if (colorStateList != null) {
            mVar2.f45070c = colorStateList;
        }
        boolean z5 = mVar2.f45072e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z5 = typedArrayF.getBoolean(5, z5);
        }
        mVar2.f45072e = z5;
        float f10 = lVar.f45063j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f10 = typedArrayF.getFloat(7, f10);
        }
        lVar.f45063j = f10;
        float f11 = lVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f11 = typedArrayF.getFloat(8, f11);
        }
        lVar.k = f11;
        if (lVar.f45063j <= 0.0f) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f11 > 0.0f) {
            lVar.f45061h = typedArrayF.getDimension(3, lVar.f45061h);
            float dimension = typedArrayF.getDimension(2, lVar.f45062i);
            lVar.f45062i = dimension;
            if (lVar.f45061h <= 0.0f) {
                throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > 0.0f) {
                float alpha = lVar.getAlpha();
                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                    alpha = typedArrayF.getFloat(4, alpha);
                }
                lVar.setAlpha(alpha);
                String string = typedArrayF.getString(0);
                if (string != null) {
                    lVar.f45065m = string;
                    lVar.f45067o.put(string, lVar);
                }
                typedArrayF.recycle();
                mVar.f45068a = getChangingConfigurations();
                mVar.k = true;
                m mVar3 = this.f45080c;
                l lVar2 = mVar3.f45069b;
                ArrayDeque arrayDeque = new ArrayDeque();
                i iVar = lVar2.f45060g;
                w.e eVar = lVar2.f45067o;
                arrayDeque.push(iVar);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z11 = true;
                while (eventType != i14 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        i iVar2 = (i) arrayDeque.peek();
                        i11 = depth;
                        if ("path".equals(name)) {
                            h hVar = new h();
                            hVar.f45031e = 0.0f;
                            hVar.f45033g = 1.0f;
                            hVar.f45034h = 1.0f;
                            hVar.f45035i = 0.0f;
                            hVar.f45036j = 1.0f;
                            hVar.k = 0.0f;
                            Paint.Cap cap2 = Paint.Cap.BUTT;
                            hVar.f45037l = cap2;
                            Paint.Join join2 = Paint.Join.MITER;
                            hVar.f45038m = join2;
                            hVar.f45039n = 4.0f;
                            TypedArray typedArrayF2 = l0.b.f(resources, theme, attributeSet, a.f45014c);
                            if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                String string2 = typedArrayF2.getString(0);
                                if (string2 != null) {
                                    hVar.f45051b = string2;
                                }
                                String string3 = typedArrayF2.getString(2);
                                if (string3 != null) {
                                    hVar.f45050a = wa.b(string3);
                                }
                                hVar.f45032f = l0.b.b(typedArrayF2, xmlPullParser, theme, "fillColor", 1);
                                float f12 = hVar.f45034h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                    f12 = typedArrayF2.getFloat(12, f12);
                                }
                                hVar.f45034h = f12;
                                int i16 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayF2.getInt(8, -1) : -1;
                                Paint.Cap cap3 = hVar.f45037l;
                                if (i16 == 0) {
                                    cap = cap2;
                                } else if (i16 != 1) {
                                    cap = i16 != 2 ? cap3 : Paint.Cap.SQUARE;
                                } else {
                                    cap = Paint.Cap.ROUND;
                                }
                                hVar.f45037l = cap;
                                int i17 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayF2.getInt(9, -1) : -1;
                                Paint.Join join3 = hVar.f45038m;
                                if (i17 == 0) {
                                    join = join2;
                                } else if (i17 != 1) {
                                    join = i17 != 2 ? join3 : Paint.Join.BEVEL;
                                } else {
                                    join = Paint.Join.ROUND;
                                }
                                hVar.f45038m = join;
                                float f13 = hVar.f45039n;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                    f13 = typedArrayF2.getFloat(10, f13);
                                }
                                hVar.f45039n = f13;
                                hVar.f45030d = l0.b.b(typedArrayF2, xmlPullParser, theme, "strokeColor", 3);
                                float f14 = hVar.f45033g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                    f14 = typedArrayF2.getFloat(11, f14);
                                }
                                hVar.f45033g = f14;
                                float f15 = hVar.f45031e;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                    f15 = typedArrayF2.getFloat(4, f15);
                                }
                                hVar.f45031e = f15;
                                float f16 = hVar.f45036j;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                    f16 = typedArrayF2.getFloat(6, f16);
                                }
                                hVar.f45036j = f16;
                                float f17 = hVar.k;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                    f17 = typedArrayF2.getFloat(7, f17);
                                }
                                hVar.k = f17;
                                float f18 = hVar.f45035i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                    f18 = typedArrayF2.getFloat(5, f18);
                                }
                                hVar.f45035i = f18;
                                int i18 = hVar.f45052c;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                    i18 = typedArrayF2.getInt(13, i18);
                                }
                                hVar.f45052c = i18;
                            }
                            typedArrayF2.recycle();
                            iVar2.f45041b.add(hVar);
                            if (hVar.getPathName() != null) {
                                eVar.put(hVar.getPathName(), hVar);
                            }
                            mVar3.f45068a = mVar3.f45068a;
                            z11 = false;
                            c8 = '\b';
                        } else {
                            c8 = '\b';
                            if ("clip-path".equals(name)) {
                                g gVar = new g();
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                    TypedArray typedArrayF3 = l0.b.f(resources, theme, attributeSet, a.f45015d);
                                    String string4 = typedArrayF3.getString(0);
                                    if (string4 != null) {
                                        gVar.f45051b = string4;
                                    }
                                    String string5 = typedArrayF3.getString(1);
                                    if (string5 != null) {
                                        gVar.f45050a = wa.b(string5);
                                    }
                                    gVar.f45052c = !l0.b.c(xmlPullParser, "fillType") ? 0 : typedArrayF3.getInt(2, 0);
                                    typedArrayF3.recycle();
                                }
                                iVar2.f45041b.add(gVar);
                                if (gVar.getPathName() != null) {
                                    eVar.put(gVar.getPathName(), gVar);
                                }
                                mVar3.f45068a = mVar3.f45068a;
                            } else if ("group".equals(name)) {
                                i iVar3 = new i();
                                TypedArray typedArrayF4 = l0.b.f(resources, theme, attributeSet, a.f45013b);
                                float f19 = iVar3.f45042c;
                                if (l0.b.c(xmlPullParser, "rotation")) {
                                    f19 = typedArrayF4.getFloat(5, f19);
                                }
                                iVar3.f45042c = f19;
                                iVar3.f45043d = typedArrayF4.getFloat(1, iVar3.f45043d);
                                iVar3.f45044e = typedArrayF4.getFloat(2, iVar3.f45044e);
                                float f21 = iVar3.f45045f;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                                    f21 = typedArrayF4.getFloat(3, f21);
                                }
                                iVar3.f45045f = f21;
                                float f22 = iVar3.f45046g;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                                    f22 = typedArrayF4.getFloat(4, f22);
                                }
                                iVar3.f45046g = f22;
                                float f23 = iVar3.f45047h;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                                    f23 = typedArrayF4.getFloat(6, f23);
                                }
                                iVar3.f45047h = f23;
                                float f24 = iVar3.f45048i;
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                                    f24 = typedArrayF4.getFloat(7, f24);
                                }
                                iVar3.f45048i = f24;
                                String string6 = typedArrayF4.getString(0);
                                if (string6 != null) {
                                    iVar3.k = string6;
                                }
                                iVar3.c();
                                typedArrayF4.recycle();
                                iVar2.f45041b.add(iVar3);
                                arrayDeque.push(iVar3);
                                if (iVar3.getGroupName() != null) {
                                    eVar.put(iVar3.getGroupName(), iVar3);
                                }
                                mVar3.f45068a = mVar3.f45068a;
                            }
                        }
                        i12 = 1;
                    } else {
                        i11 = depth;
                        c8 = '\b';
                        i12 = 1;
                        if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    i14 = i12;
                    depth = i11;
                }
                if (!z11) {
                    this.f45081d = a(mVar.f45070c, mVar.f45071d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    public o(m mVar) {
        this.f45084g = true;
        this.f45085h = new float[9];
        this.f45086i = new Matrix();
        this.f45087j = new Rect();
        this.f45080c = mVar;
        this.f45081d = a(mVar.f45070c, mVar.f45071d);
    }
}
