package ao;

import bo.h0;
import com.google.protobuf.InvalidProtocolBufferException;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-a61a4a8e15b40302172935a5ec4e635089b40ab0861898f89738a00f70061d9f */
/* JADX INFO: loaded from: classes4.dex */
public class q {
    public static final String COLLECTION_NAME = "tag";
    private Date creationTimestamp;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    @re.h
    private String f1345id;
    private Date lastUpdatedTimestamp;
    private String name;
    private double order;
    private String ownerId;
    private re.d tagData;

    public Date getCreationTimestamp() {
        return this.creationTimestamp;
    }

    public String getId() {
        return this.f1345id;
    }

    public Date getLastUpdatedTimestamp() {
        return this.lastUpdatedTimestamp;
    }

    public String getName() {
        return this.name;
    }

    public double getOrder() {
        return this.order;
    }

    public String getOwnerId() {
        return this.ownerId;
    }

    public re.d getTagData() {
        return this.tagData;
    }

    public void setCreationTimestamp(Date date) {
        this.creationTimestamp = date;
    }

    public void setId(String str) {
        this.f1345id = str;
    }

    public void setLastUpdatedTimestamp(Date date) {
        this.lastUpdatedTimestamp = date;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setOrder(double d11) {
        this.order = d11;
    }

    public void setOwnerId(String str) {
        this.ownerId = str;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public void setTagData(re.d dVar) {
        try {
            tc.b.e(h0.o(dVar.f38091b.u()) != null);
            this.tagData = dVar;
        } catch (InvalidProtocolBufferException e10) {
            throw new RuntimeException(e10);
        }
    }
}
