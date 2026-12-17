package ao;

import com.google.protobuf.InvalidProtocolBufferException;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class f {
    public static final String COLLECTION_NAME = "libraryItem";
    private Date creationTimestamp;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @re.h
    private String f1336id;
    private re.d itemData;
    private Date lastUpdatedTimestamp;
    private double order;
    private String ownerId;
    private String tagId;

    public Date getCreationTimestamp() {
        return this.creationTimestamp;
    }

    public String getId() {
        return this.f1336id;
    }

    public re.d getItemData() {
        return this.itemData;
    }

    public Date getLastUpdatedTimestamp() {
        Date date = this.lastUpdatedTimestamp;
        if (date == null) {
            date = this.creationTimestamp;
        }
        return date;
    }

    public double getOrder() {
        double d11 = this.order;
        return d11 == 0.0d ? this.creationTimestamp.getTime() : d11;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public String getTagId() {
        return this.tagId;
    }

    public void setCreationTimestamp(Date date) {
        this.creationTimestamp = date;
    }

    public void setId(String str) {
        this.f1336id = str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void setItemData(re.d dVar) {
        try {
            tc.b.e(bo.h.s(dVar.f38091b.u()) != null);
            this.itemData = dVar;
        } catch (InvalidProtocolBufferException e10) {
            throw new RuntimeException(e10);
        }
    }

    public void setLastUpdatedTimestamp(Date date) {
        this.lastUpdatedTimestamp = date;
    }

    public void setOrder(double d11) {
        this.order = d11;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    public void setTagId(String str) {
        this.tagId = str;
    }
}
