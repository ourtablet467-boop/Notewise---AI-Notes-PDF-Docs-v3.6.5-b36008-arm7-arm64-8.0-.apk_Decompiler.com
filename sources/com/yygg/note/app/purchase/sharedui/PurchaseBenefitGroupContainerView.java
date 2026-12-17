package com.yygg.note.app.purchase.sharedui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.yygg.note.app.R;
import dx.k0;
import dx.m;
import ix.c;
import lo.a;
import z.d;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class PurchaseBenefitGroupContainerView extends ScrollView {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f15417b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public k0 f15418c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f15419d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f15420e;

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public PurchaseBenefitGroupContainerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f15420e = Boolean.FALSE;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.view_purchase_benefit_group_container, (ViewGroup) this, false);
        addView(viewInflate);
        if (viewInflate == null) {
            throw new NullPointerException("rootView");
        }
        this.f15417b = new a((LinearLayout) viewInflate);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setClipToPadding(false);
    }

    public final void a(k0 k0Var, m mVar, Boolean bool) {
        if (k0Var == this.f15418c && mVar == this.f15419d && this.f15420e == bool) {
            return;
        }
        this.f15418c = k0Var;
        this.f15419d = mVar;
        this.f15420e = bool;
        a aVar = this.f15417b;
        aVar.f27809a.removeAllViews();
        int[] iArrF = d.f(4);
        if (Boolean.TRUE.equals(bool)) {
            iArrF = new int[]{3, 4};
        }
        for (int i11 = 0; i11 < iArrF.length; i11++) {
            c cVar = new c(getContext(), iArrF[i11], k0Var, mVar);
            aVar.f27809a.addView(cVar);
            if (i11 < iArrF.length - 1) {
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) cVar.getLayoutParams();
                layoutParams.setMargins(0, 0, 0, (int) (getResources().getDisplayMetrics().density * 16.0f));
                cVar.setLayoutParams(layoutParams);
            }
        }
    }

    public void setPlanCardType(k0 k0Var) {
        a(k0Var, null, null);
    }
}
