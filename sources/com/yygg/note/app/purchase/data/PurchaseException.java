package com.yygg.note.app.purchase.data;

import com.revenuecat.purchases.PurchasesError;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class PurchaseException extends Exception {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PurchasesError f15403b;

    public PurchaseException(PurchasesError purchasesError) {
        super(purchasesError.toString());
        this.f15403b = purchasesError;
    }
}
