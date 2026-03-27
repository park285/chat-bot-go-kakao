package ls;

import cq.ChatMeta;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: compiled from: ChatWarehouseMeta.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u0000 \n2\u00020\u0001:\u0001\u001eB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\b¢\u0006\u0004\b\u0003\u0010\tJ\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u001d\u001a\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, d2 = {"Lls/E;", "Lls/v;", "meta", "<init>", "(Lls/E;)V", "Lorg/json/JSONObject;", "json", "(Lorg/json/JSONObject;)V", "Lcq/e;", "(Lcq/e;)V", "j", "(Lorg/json/JSONObject;)Lorg/json/JSONObject;", "", "g", "Z", "k", "()Z", "warehouse", "", "h", "Ljava/lang/String;", "getHostId", "()Ljava/lang/String;", "hostId", "", "i", "I", "l", "()I", "warhouseMetaRevision", "a", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class E extends v {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final boolean warehouse;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final String hostId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int warhouseMetaRevision;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(E e) {
        super(e.getMetaType(), e.getRevision(), e.getContent(), 0L, 8, null);
        Intrinsics.j(e, "meta");
        this.warehouse = e.warehouse;
        this.hostId = e.hostId;
        this.warhouseMetaRevision = e.warhouseMetaRevision;
    }

    @Override // ls.v
    public JSONObject j(JSONObject json) {
        Intrinsics.j(json, "json");
        return json;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final boolean getWarehouse() {
        return this.warehouse;
    }

    /* JADX INFO: renamed from: l, reason: from getter */
    public final int getWarhouseMetaRevision() {
        return this.warhouseMetaRevision;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(JSONObject jSONObject) {
        super(jSONObject);
        Intrinsics.j(jSONObject, "json");
        JSONObject jSONObject2 = new JSONObject(jSONObject.getString("content"));
        this.warehouse = jSONObject2.getBoolean("warehouse");
        this.hostId = jSONObject2.getString("hostId");
        this.warhouseMetaRevision = jSONObject2.getInt("revision");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(ChatMeta chatMeta) {
        super(chatMeta);
        Intrinsics.j(chatMeta, "meta");
        JSONObject jSONObject = new JSONObject(chatMeta.getContent());
        this.warehouse = jSONObject.getBoolean("warehouse");
        this.hostId = jSONObject.getString("hostId");
        this.warhouseMetaRevision = jSONObject.getInt("revision");
    }
}
