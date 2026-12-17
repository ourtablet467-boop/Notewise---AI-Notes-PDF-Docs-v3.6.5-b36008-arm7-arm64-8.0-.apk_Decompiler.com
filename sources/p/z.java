package p;

import android.R;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f34026d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34027a = 2;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public View f34028b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f34029c;

    public /* synthetic */ z() {
    }

    public KeyListener a(KeyListener keyListener) {
        if (keyListener instanceof NumberKeyListener) {
            return keyListener;
        }
        ((oc.d) ((i0.j) this.f34029c).f22690c).getClass();
        if (keyListener instanceof p1.e) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new p1.e(keyListener);
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public void b(AttributeSet attributeSet, int i11) {
        switch (this.f34027a) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.f34028b;
                ko.t tVarP = ko.t.p(absSeekBar.getContext(), attributeSet, f34026d, i11);
                Drawable drawableH = tVarP.h(0);
                if (drawableH != null) {
                    if (drawableH instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableH;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i12 = 0; i12 < numberOfFrames; i12++) {
                            Drawable drawableE = e(animationDrawable.getFrame(i12), true);
                            drawableE.setLevel(10000);
                            animationDrawable2.addFrame(drawableE, animationDrawable.getDuration(i12));
                        }
                        animationDrawable2.setLevel(10000);
                        drawableH = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableH);
                }
                Drawable drawableH2 = tVarP.h(1);
                if (drawableH2 != null) {
                    absSeekBar.setProgressDrawable(e(drawableH2, false));
                }
                tVarP.r();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) this.f34028b).getContext().obtainStyledAttributes(attributeSet, i.a.f22649i, i11, 0);
                try {
                    boolean z5 = true;
                    if (typedArrayObtainStyledAttributes.hasValue(14)) {
                        z5 = typedArrayObtainStyledAttributes.getBoolean(14, true);
                        break;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    d(z5);
                    return;
                } finally {
                    typedArrayObtainStyledAttributes.recycle();
                }
        }
    }

    public p1.b c(InputConnection inputConnection, EditorInfo editorInfo) {
        i0.j jVar = (i0.j) this.f34029c;
        if (inputConnection == null) {
            jVar.getClass();
            inputConnection = null;
        } else {
            oc.d dVar = (oc.d) jVar.f22690c;
            dVar.getClass();
            if (!(inputConnection instanceof p1.b)) {
                inputConnection = new p1.b((EditText) dVar.f32523c, inputConnection, editorInfo);
            }
        }
        return (p1.b) inputConnection;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void d(boolean z5) {
        p1.h hVar = (p1.h) ((oc.d) ((i0.j) this.f34029c).f22690c).f32524d;
        if (hVar.f34090d != z5) {
            if (hVar.f34089c != null) {
                n1.j jVarA = n1.j.a();
                m2 m2Var = hVar.f34089c;
                jVarA.getClass();
                oa.n0.c(m2Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = jVarA.f29586a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    jVarA.f29587b.remove(m2Var);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th2) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th2;
                }
            }
            hVar.f34090d = z5;
            if (z5) {
                p1.h.a(hVar.f34088b, n1.j.a().b());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public Drawable e(Drawable drawable, boolean z5) {
        if (drawable instanceof n0.a) {
            ((n0.b) ((n0.a) drawable)).getClass();
        } else {
            if (drawable instanceof LayerDrawable) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                int numberOfLayers = layerDrawable.getNumberOfLayers();
                Drawable[] drawableArr = new Drawable[numberOfLayers];
                for (int i11 = 0; i11 < numberOfLayers; i11++) {
                    int id2 = layerDrawable.getId(i11);
                    drawableArr[i11] = e(layerDrawable.getDrawable(i11), id2 == 16908301 || id2 == 16908303);
                }
                LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
                for (int i12 = 0; i12 < numberOfLayers; i12++) {
                    layerDrawable2.setId(i12, layerDrawable.getId(i12));
                    layerDrawable2.setLayerGravity(i12, layerDrawable.getLayerGravity(i12));
                    layerDrawable2.setLayerWidth(i12, layerDrawable.getLayerWidth(i12));
                    layerDrawable2.setLayerHeight(i12, layerDrawable.getLayerHeight(i12));
                    layerDrawable2.setLayerInsetLeft(i12, layerDrawable.getLayerInsetLeft(i12));
                    layerDrawable2.setLayerInsetRight(i12, layerDrawable.getLayerInsetRight(i12));
                    layerDrawable2.setLayerInsetTop(i12, layerDrawable.getLayerInsetTop(i12));
                    layerDrawable2.setLayerInsetBottom(i12, layerDrawable.getLayerInsetBottom(i12));
                    layerDrawable2.setLayerInsetStart(i12, layerDrawable.getLayerInsetStart(i12));
                    layerDrawable2.setLayerInsetEnd(i12, layerDrawable.getLayerInsetEnd(i12));
                }
                return layerDrawable2;
            }
            if (drawable instanceof BitmapDrawable) {
                BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
                Bitmap bitmap = bitmapDrawable.getBitmap();
                if (((Bitmap) this.f34029c) == null) {
                    this.f34029c = bitmap;
                }
                ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
                shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
                shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
                return z5 ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
            }
        }
        return drawable;
    }

    public z(AbsSeekBar absSeekBar) {
        this.f34028b = absSeekBar;
    }

    public z(EditText editText) {
        this.f34028b = editText;
        this.f34029c = new i0.j(editText);
    }
}
