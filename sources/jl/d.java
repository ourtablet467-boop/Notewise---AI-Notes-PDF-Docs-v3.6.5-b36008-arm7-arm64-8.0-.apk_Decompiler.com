package jl;

import com.revenuecat.purchases.strings.TTnD.CqsJUZKtUNme;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public final class d extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f dataRepository, ij.a timeProvider) {
        super(dataRepository, timeProvider);
        Intrinsics.checkNotNullParameter(dataRepository, "dataRepository");
        Intrinsics.checkNotNullParameter(timeProvider, "timeProvider");
    }

    @Override // jl.a, jl.b
    public void cacheState() {
        il.d influenceType = getInfluenceType();
        if (influenceType == null) {
            influenceType = il.d.UNATTRIBUTED;
        }
        f dataRepository = getDataRepository();
        if (influenceType == il.d.DIRECT) {
            influenceType = il.d.INDIRECT;
        }
        dataRepository.cacheIAMInfluenceType(influenceType);
    }

    @Override // jl.a
    public int getChannelLimit() {
        return getDataRepository().getIamLimit();
    }

    @Override // jl.a, jl.b
    public il.c getChannelType() {
        return il.c.IAM;
    }

    @Override // jl.a, jl.b
    public String getIdTag() {
        return e.IAM_ID_TAG;
    }

    @Override // jl.a
    public int getIndirectAttributionWindow() {
        return getDataRepository().getIamIndirectAttributionWindow();
    }

    @Override // jl.a
    public JSONArray getLastChannelObjects() throws JSONException {
        return getDataRepository().getLastIAMsReceivedData();
    }

    @Override // jl.a
    public JSONArray getLastChannelObjectsReceivedByNewId(String str) {
        try {
            JSONArray lastChannelObjects = getLastChannelObjects();
            try {
                JSONArray jSONArray = new JSONArray();
                int length = lastChannelObjects.length();
                for (int i11 = 0; i11 < length; i11++) {
                    if (!Intrinsics.areEqual(str, lastChannelObjects.getJSONObject(i11).getString(getIdTag()))) {
                        jSONArray.put(lastChannelObjects.getJSONObject(i11));
                    }
                }
                return jSONArray;
            } catch (JSONException e10) {
                com.onesignal.debug.internal.logging.b.error("Generating tracker lastChannelObjectReceived get JSONObject ", e10);
                return lastChannelObjects;
            }
        } catch (JSONException e11) {
            com.onesignal.debug.internal.logging.b.error("Generating IAM tracker getLastChannelObjects JSONObject ", e11);
            return new JSONArray();
        }
    }

    @Override // jl.a
    public void initInfluencedTypeFromCache() {
        il.d iamCachedInfluenceType = getDataRepository().getIamCachedInfluenceType();
        if (iamCachedInfluenceType.isIndirect()) {
            setIndirectIds(getLastReceivedIds());
        }
        setInfluenceType(iamCachedInfluenceType);
        com.onesignal.debug.internal.logging.b.debug$default("InAppMessageTracker.initInfluencedTypeFromCache: " + this, null, 2, null);
    }

    @Override // jl.a
    public void saveChannelObjects(JSONArray jSONArray) {
        Intrinsics.checkNotNullParameter(jSONArray, CqsJUZKtUNme.tgZFbIdNeFt);
        getDataRepository().saveIAMs(jSONArray);
    }
}
