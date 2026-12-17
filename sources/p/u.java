package p;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import android.widget.TextView;
import com.yygg.note.app.R;
import na.ae;
import oa.qc;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class u extends EditText implements v0.v {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g5.b f33978b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s0 f33979c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f33980d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final y0.j f33981e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z f33982f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public t f33983g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, R.attr.editTextStyle);
        p2.a(context);
        o2.a(getContext(), this);
        g5.b bVar = new g5.b(this);
        this.f33978b = bVar;
        bVar.y(attributeSet, R.attr.editTextStyle);
        s0 s0Var = new s0(this);
        this.f33979c = s0Var;
        s0Var.f(attributeSet, R.attr.editTextStyle);
        s0Var.b();
        z zVar = new z();
        zVar.f34028b = this;
        this.f33980d = zVar;
        this.f33981e = new y0.j();
        z zVar2 = new z(this);
        this.f33982f = zVar2;
        zVar2.b(attributeSet, R.attr.editTextStyle);
        KeyListener keyListener = getKeyListener();
        if (!(keyListener instanceof NumberKeyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerA = zVar2.a(keyListener);
            if (keyListenerA == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerA);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
    }

    private t getSuperCaller() {
        if (this.f33983g == null) {
            this.f33983g = new t(this);
        }
        return this.f33983g;
    }

    @Override // v0.v
    public final v0.g a(v0.g gVar) {
        this.f33981e.getClass();
        return y0.j.a(this, gVar);
    }

    @Override // android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        g5.b bVar = this.f33978b;
        if (bVar != null) {
            bVar.m();
        }
        s0 s0Var = this.f33979c;
        if (s0Var != null) {
            s0Var.b();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return qc.e(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        g5.b bVar = this.f33978b;
        if (bVar != null) {
            return bVar.v();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        g5.b bVar = this.f33978b;
        if (bVar != null) {
            return bVar.w();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.f33979c.d();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.f33979c.e();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        z zVar;
        if (Build.VERSION.SDK_INT >= 28 || (zVar = this.f33980d) == null) {
            return super.getTextClassifier();
        }
        TextClassifier textClassifier = (TextClassifier) zVar.f34029c;
        return textClassifier == null ? n0.a((TextView) zVar.f34028b) : textClassifier;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArrF;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.f33979c.getClass();
        s0.h(editorInfo, inputConnectionOnCreateInputConnection, this);
        ae.a(editorInfo, inputConnectionOnCreateInputConnection, this);
        if (inputConnectionOnCreateInputConnection != null && Build.VERSION.SDK_INT <= 30 && (strArrF = v0.q0.f(this)) != null) {
            editorInfo.contentMimeTypes = strArrF;
            inputConnectionOnCreateInputConnection = new x0.a(inputConnectionOnCreateInputConnection, new s2.c(this, 15));
        }
        return this.f33982f.c(inputConnectionOnCreateInputConnection, editorInfo);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 30 && i11 < 33) {
            ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onDragEvent(DragEvent dragEvent) {
        Activity activity;
        boolean zA = false;
        if (Build.VERSION.SDK_INT < 31 && dragEvent.getLocalState() == null && v0.q0.f(this) != null) {
            Context context = getContext();
            while (true) {
                if (!(context instanceof ContextWrapper)) {
                    activity = null;
                    break;
                }
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                context = ((ContextWrapper) context).getBaseContext();
            }
            if (activity == null) {
                toString();
            } else if (dragEvent.getAction() != 1 && dragEvent.getAction() == 3) {
                zA = c0.a(dragEvent, this, activity);
            }
        }
        if (zA) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i11) {
        v0.e eVar;
        v0.d dVar;
        int i12;
        oz.v vVar;
        int i13 = Build.VERSION.SDK_INT;
        if (i13 < 31 && v0.q0.f(this) != null) {
            if (i11 == 16908322 || i11 == 16908337) {
                ClipboardManager clipboardManager = (ClipboardManager) getContext().getSystemService("clipboard");
                ClipData primaryClip = clipboardManager == null ? null : clipboardManager.getPrimaryClip();
                if (primaryClip != null && primaryClip.getItemCount() > 0) {
                    if (i13 >= 31) {
                        vVar = new oz.v(primaryClip, 1);
                    } else {
                        eVar = new v0.e();
                        eVar.f41809c = primaryClip;
                        eVar.f41810d = 1;
                    }
                    if (i11 == 16908322) {
                        dVar = eVar;
                        dVar = vVar;
                        i12 = 0;
                    } else {
                        dVar = eVar;
                        dVar = vVar;
                        i12 = 1;
                    }
                    dVar.d(i12);
                    v0.q0.i(this, dVar.build());
                }
                return true;
            }
        }
        return super.onTextContextMenuItem(i11);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        g5.b bVar = this.f33978b;
        if (bVar != null) {
            bVar.A();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i11) {
        super.setBackgroundResource(i11);
        g5.b bVar = this.f33978b;
        if (bVar != null) {
            bVar.B(i11);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        s0 s0Var = this.f33979c;
        if (s0Var != null) {
            s0Var.b();
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        s0 s0Var = this.f33979c;
        if (s0Var != null) {
            s0Var.b();
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(qc.f(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z5) {
        this.f33982f.d(z5);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.f33982f.a(keyListener));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        g5.b bVar = this.f33978b;
        if (bVar != null) {
            bVar.J(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        g5.b bVar = this.f33978b;
        if (bVar != null) {
            bVar.K(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        s0 s0Var = this.f33979c;
        s0Var.l(colorStateList);
        s0Var.b();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        s0 s0Var = this.f33979c;
        s0Var.m(mode);
        s0Var.b();
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i11) {
        super.setTextAppearance(context, i11);
        s0 s0Var = this.f33979c;
        if (s0Var != null) {
            s0Var.g(context, i11);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        z zVar;
        if (Build.VERSION.SDK_INT >= 28 || (zVar = this.f33980d) == null) {
            super.setTextClassifier(textClassifier);
        } else {
            zVar.f34029c = textClassifier;
        }
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }
}
