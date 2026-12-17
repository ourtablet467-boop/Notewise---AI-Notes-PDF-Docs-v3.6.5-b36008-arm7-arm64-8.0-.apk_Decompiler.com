package x5;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import na.vb;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public final class e extends f implements Animatable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f45025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public am.m f45026e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f45027f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f45028g = new c(this);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final d f45024c = new d();

    public e(Context context, int i11) {
        this.f45025d = context;
    }

    @Override // x5.f, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        d dVar = this.f45024c;
        dVar.f45020a.draw(canvas);
        if (dVar.f45021b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f45029b;
        return drawable != null ? drawable.getAlpha() : this.f45024c.f45020a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f45024c.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f45029b;
        return drawable != null ? drawable.getColorFilter() : this.f45024c.f45020a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f45029b != null) {
            return new sb.b(this.f45029b.getConstantState(), 1);
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f45029b;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f45024c.f45020a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f45029b;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f45024c.f45020a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f45029b;
        return drawable != null ? drawable.getOpacity() : this.f45024c.f45020a.getOpacity();
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        d dVar;
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            dVar = this.f45024c;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayF = l0.b.f(resources, theme, attributeSet, a.f45016e);
                    int resourceId = typedArrayF.getResourceId(0, 0);
                    if (resourceId != 0) {
                        o oVar = new o();
                        ThreadLocal threadLocal = l0.k.f26881a;
                        oVar.f45029b = resources.getDrawable(resourceId, theme);
                        new n(oVar.f45029b.getConstantState());
                        oVar.f45084g = false;
                        oVar.setCallback(this.f45028g);
                        o oVar2 = dVar.f45020a;
                        if (oVar2 != null) {
                            oVar2.setCallback(null);
                        }
                        dVar.f45020a = oVar;
                    }
                    typedArrayF.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, a.f45017f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f45025d;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                        animatorLoadAnimator.setTarget(dVar.f45020a.f45080c.f45069b.f45067o.get(string));
                        if (dVar.f45022c == null) {
                            dVar.f45022c = new ArrayList();
                            dVar.f45023d = new w.e(0);
                        }
                        dVar.f45022c.add(animatorLoadAnimator);
                        dVar.f45023d.put(animatorLoadAnimator, string);
                    }
                    typedArrayObtainAttributes.recycle();
                }
            }
            eventType = xmlPullParser.next();
        }
        if (dVar.f45021b == null) {
            dVar.f45021b = new AnimatorSet();
        }
        dVar.f45021b.playTogether(dVar.f45022c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f45029b;
        return drawable != null ? drawable.isAutoMirrored() : this.f45024c.f45020a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f45029b;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f45024c.f45021b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f45029b;
        return drawable != null ? drawable.isStateful() : this.f45024c.f45020a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f45024c.f45020a.setBounds(rect);
        }
    }

    @Override // x5.f, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i11) {
        Drawable drawable = this.f45029b;
        return drawable != null ? drawable.setLevel(i11) : this.f45024c.f45020a.setLevel(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f45029b;
        return drawable != null ? drawable.setState(iArr) : this.f45024c.f45020a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i11) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.setAlpha(i11);
        } else {
            this.f45024c.f45020a.setAlpha(i11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z5) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.setAutoMirrored(z5);
        } else {
            this.f45024c.f45020a.setAutoMirrored(z5);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f45024c.f45020a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i11) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            vb.a(drawable, i11);
        } else {
            this.f45024c.f45020a.setTint(i11);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        } else {
            this.f45024c.f45020a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            drawable.setTintMode(mode);
        } else {
            this.f45024c.f45020a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z5, boolean z11) {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            return drawable.setVisible(z5, z11);
        }
        this.f45024c.f45020a.setVisible(z5, z11);
        return super.setVisible(z5, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        d dVar = this.f45024c;
        if (dVar.f45021b.isStarted()) {
            return;
        }
        dVar.f45021b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f45029b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f45024c.f45021b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
