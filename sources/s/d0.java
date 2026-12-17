package s;

import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.i0;
import androidx.lifecycle.i1;
import androidx.lifecycle.l1;
import com.revenuecat.purchases.common.responses.ProductResponseJsonKeys;
import kotlin.jvm.internal.Intrinsics;
import la.q8;
import na.ug;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes.dex */
public class d0 extends s1.u {
    public final Handler O0 = new Handler(Looper.getMainLooper());
    public final jc.x P0 = new jc.x(this, 8);
    public v Q0;
    public int R0;
    public int S0;
    public ImageView T0;
    public TextView U0;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @Override // s1.u, s1.c0
    public final void K(Bundle bundle) {
        super.K(bundle);
        s1.f0 f0VarQ = q();
        if (f0VarQ != null) {
            l1 l1VarD = n2.q.d(f0VarQ, "owner", f0VarQ, "owner");
            i1 factory = f0VarQ.getDefaultViewModelProviderFactory();
            f2.c defaultCreationExtras = n2.q.e(f0VarQ, "owner", l1VarD, ProductResponseJsonKeys.STORE);
            Intrinsics.checkNotNullParameter(factory, "factory");
            Intrinsics.checkNotNullParameter(defaultCreationExtras, "defaultCreationExtras");
            ko.b0 b0VarR = n2.q.r(l1VarD, factory, defaultCreationExtras, v.class, "modelClass");
            i50.c cVarN = f.n(v.class, "<this>", v.class, "modelClass", "modelClass");
            String strA = q8.a(cVarN);
            if (strA == null) {
                throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
            }
            v vVar = (v) b0VarR.n(cVarN, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(strA));
            this.Q0 = vVar;
            if (vVar.f38484w == null) {
                vVar.f38484w = new i0();
            }
            vVar.f38484w.e(this, new a0(this, 0));
            v vVar2 = this.Q0;
            if (vVar2.f38485x == null) {
                vVar2.f38485x = new i0();
            }
            vVar2.f38485x.e(this, new a0(this, 1));
        }
        this.R0 = v0(c0.a());
        this.S0 = v0(R.attr.textColorSecondary);
    }

    @Override // s1.c0
    public final void R() {
        this.G = true;
        this.O0.removeCallbacksAndMessages(null);
    }

    @Override // s1.c0
    public final void S() {
        this.G = true;
        v vVar = this.Q0;
        vVar.f38483v = 0;
        vVar.K(1);
        this.Q0.J(x(com.yygg.note.app.R.string.fingerprint_dialog_touch_sensor));
    }

    @Override // s1.u, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        v vVar = this.Q0;
        if (vVar.f38482u == null) {
            vVar.f38482u = new i0();
        }
        v.M(vVar.f38482u, Boolean.TRUE);
    }

    @Override // s1.u
    public final Dialog q0(Bundle bundle) {
        j.e eVar = new j.e(c0());
        p00.e eVar2 = this.Q0.f38465c;
        String strX = null;
        eVar.setTitle(eVar2 != null ? (CharSequence) eVar2.f34063c : null);
        View viewInflate = LayoutInflater.from(eVar.getContext()).inflate(com.yygg.note.app.R.layout.fingerprint_dialog_layout, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(com.yygg.note.app.R.id.fingerprint_subtitle);
        if (textView != null) {
            p00.e eVar3 = this.Q0.f38465c;
            CharSequence charSequence = eVar3 != null ? (CharSequence) eVar3.f34064d : null;
            if (TextUtils.isEmpty(charSequence)) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
                textView.setText(charSequence);
            }
        }
        TextView textView2 = (TextView) viewInflate.findViewById(com.yygg.note.app.R.id.fingerprint_description);
        if (textView2 != null) {
            this.Q0.getClass();
            if (TextUtils.isEmpty(null)) {
                textView2.setVisibility(8);
            } else {
                textView2.setVisibility(0);
                textView2.setText((CharSequence) null);
            }
        }
        this.T0 = (ImageView) viewInflate.findViewById(com.yygg.note.app.R.id.fingerprint_icon);
        this.U0 = (TextView) viewInflate.findViewById(com.yygg.note.app.R.id.fingerprint_error);
        if (ug.a(this.Q0.H())) {
            strX = x(com.yygg.note.app.R.string.confirm_device_credential_password);
        } else {
            v vVar = this.Q0;
            String str = vVar.f38470h;
            if (str != null) {
                strX = str;
            } else if (vVar.f38465c != null) {
                strX = "";
            }
        }
        u uVar = new u(this);
        j.b bVar = eVar.f24262a;
        bVar.f24217i = strX;
        bVar.f24218j = uVar;
        eVar.setView(viewInflate);
        j.f fVarCreate = eVar.create();
        fVarCreate.setCanceledOnTouchOutside(false);
        return fVarCreate;
    }

    public final int v0(int i11) {
        Context contextS = s();
        s1.f0 f0VarQ = q();
        if (contextS == null || f0VarQ == null) {
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        contextS.getTheme().resolveAttribute(i11, typedValue, true);
        TypedArray typedArrayObtainStyledAttributes = f0VarQ.obtainStyledAttributes(typedValue.data, new int[]{i11});
        int color = typedArrayObtainStyledAttributes.getColor(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        return color;
    }
}
